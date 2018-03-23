package jcolortextpane;

import java.awt.Component;
import java.util.ArrayList;
import javax.swing.JTextPane;
import javax.swing.SwingUtilities;
import javax.swing.event.*;
import javax.swing.plaf.ComponentUI;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.Element;
import javax.swing.text.StyledDocument;

/**
 *
 * @author marchand, 28 févr. 2013, 13:42:48
 */
public class JColorTextPane extends JTextPane implements DocumentListener,
        CaretListener {

  private ArrayList<TextChange> changes = new ArrayList<>();
  /** to remenber what string was deleted on an undo */
  private String lastDocument;
  private int maxUndo = 500;
  /** index of the current state in the undo redo stack */
  private int index = -1;
  /** flag to not add change in changes when undo or redo */
  private boolean shouldAdd = true;
  private ILexer lexer;
  private StyledDocument sd;
  private EventListenerList listeners = new EventListenerList();
  private ArrayList<StyledToken> tokens;
  
  private boolean lineWrap;

  public JColorTextPane() {
    setDoubleBuffered(true);
    sd = new DefaultStyledDocument();
    setDocument(sd);   
    pbWithThis();
  }
  
  private void pbWithThis(){
    sd.addDocumentListener(this);
    addCaretListener(this);    
  }
  
  /**
   * LineWrap doesn't exist on jtextpane...
   * from
   * www.developpez.net/forums/d103398/java/interfaces-graphiques-java/
   * awt-swing/swing-jtextpane-line-wrap-automatique/
   * @return 
   */
  @Override
  public boolean getScrollableTracksViewportWidth() {
    Component parent = getParent();
    ComponentUI uii = getUI();

    return parent != null ? (uii.getPreferredSize(this).width <= parent
      .getSize().width) : true;
  }  
  
  public void setLineWrap(boolean lw){
    lineWrap = lw;
    //repaint();
  }
  
  public boolean isLineWrap(){
    return lineWrap;
  }

  public void setLexer(ILexer lexer) {
    this.lexer = lexer;

  }
  
  public void stylesChanged(){
     colorize(tokens);
  }

  private ArrayList<StyledToken> createStyledTokens(String text) {
    return lexer.lex(text);
  }

  private void updateText() { 
    String text = getText() + "\n";
    tokens = createStyledTokens(text);
    colorize(tokens);
    fireTextChanged();
  }
  
  public final void addLexiconPaneListener(ColorTextPaneListener listener) {
    listeners.add(ColorTextPaneListener.class, listener);
  }

  public void removeLexiconPaneListener(ColorTextPaneListener listener) {
    listeners.remove(ColorTextPaneListener.class, listener);
  }  
  
  private void fireTextChanged() {
    ColorTextPaneListener[] listenerList2 = (ColorTextPaneListener[]) listeners.getListeners(ColorTextPaneListener.class);
    for (ColorTextPaneListener listener : listenerList2) {
      listener.textChanged(new TextChangedEvent(this));
    }
  }
  private void fireCaretMoved() {
    ColorTextPaneListener[] listenerList2 = (ColorTextPaneListener[]) listeners.getListeners(ColorTextPaneListener.class);
    for (ColorTextPaneListener listener : listenerList2) {
      listener.caretMoved(new CaretMovedEvent(this, getCaretLine(), getCaretColumn()));
    }
  }  

  /**
   * Colore le texte avec la liste de StyledTokens fournie.
   *
   * @param styledTokens
   */
  private void colorize(final ArrayList<StyledToken> styledTokens) {
    try {
      SwingUtilities.invokeLater(new Runnable() {

        @Override
        public void run() {
          for (StyledToken st : styledTokens) {
            sd.setCharacterAttributes(st.getOffset(), st.getLength(),
                    st.getStyle(), true);
          }
        }
      });
    } catch (Exception ex) {
      System.err.println("JColorPane error, in method colorize");
    }
  }

  @Override
  public void insertUpdate(DocumentEvent e) {
    lastDocument = getText();
    updateText();
    try {
      if (shouldAdd){
        String str = getText(e.getOffset(), e.getLength());
        addChange(new TextChange(str, e.getOffset(), e.getLength(), true));
      } else {
        shouldAdd = true;
      }
    } catch (Exception ex) {
      System.err.println(ex.toString());
    }
    fireTextChanged();
  }

  @Override
  public void removeUpdate(DocumentEvent e) {
    updateText();
    try {
      if (shouldAdd){
        String str = lastDocument.substring(e.getOffset(), e.getOffset() + e.getLength());
        addChange(new TextChange(str, e.getOffset(), e.getLength(), false));
      } else {
        shouldAdd = true;
      }
    } catch (Exception ex) {
      System.err.println(ex.toString());
    }
    lastDocument = getText();
    fireTextChanged();
  }

  @Override
  public void changedUpdate(DocumentEvent e) {
  }

  @Override
  public void caretUpdate(CaretEvent e) {
    //System.out.println("line : " + getCaretLine());
    fireCaretMoved();
  }

  public boolean isTextSelected(){
    int start = getSelectionStart();
    int end = getSelectionEnd(); 
    return (start != end);
  }

  
  private void addChange(TextChange tc) {
    // supprimer les éléments suivants index
    if (index != changes.size() - 1) {
      for (int i = changes.size() - 1; i > index; i--) {
        changes.remove(i);
      }
    }
    // Ajouter le nouveau à la liste
    changes.add(tc);
    index++;
    // Supprimer le premier élément s'il y en a trop
    if (changes.size() > maxUndo) {
      changes.remove(0);
      index--;
    }
    
  }

  public boolean isUndoPossible() { 
    return index > -1;
  }

  public boolean isRedoPossible() {
    return index < changes.size() - 1;
  }

  public void undo() {  
    if (isUndoPossible()) {
      shouldAdd = false;
      TextChange tc = changes.get(index);
      index--;
      try {
        if (tc.isAdded()) {
          sd.remove(tc.getOffset(), tc.getLength());
        } else {
          sd.insertString(tc.getOffset(), tc.getText(), null);
        }
      } catch (Exception ex) {
        System.err.println(ex.toString());
      }
      requestFocus();
      if (tc.isAdded()){
        setCaretPosition(tc.getOffset());
      } else {
        setCaretPosition(tc.getOffset() + tc.getLength());
      }      
    }
  }

  public void redo() {
    if (isRedoPossible()) {
      shouldAdd = false;
      index++;
      TextChange tc = changes.get(index);
      try {
        if (!tc.isAdded()) {
          sd.remove(tc.getOffset(), tc.getLength());
        } else {
          sd.insertString(tc.getOffset(), tc.getText(), null);
        }        
      } catch (Exception ex) {
        System.err.println(ex.toString());
      }
      requestFocus();
      if (tc.isAdded()){
        setCaretPosition(tc.getOffset() + tc.getLength());
      } else {
        setCaretPosition(tc.getOffset());
      }      
    }
  }
//  /**
//   * from http://java-sl.com/tip_row_column.html
//   * @return 
//   */  
//  public int getCaretLine (int pos){
//    int rn = (pos==0) ? 1 : 0;
//    try {
//      int offs=pos;
//      while( offs>0) {
//        offs=Utilities.getRowStart(this, offs)-1;
//        rn++;
//      }
//    } catch (BadLocationException e) {
//      System.err.println("Caret problem!");
//      return -1;
//    }
//    return rn;    
//  }  
  
  private int getCaretLine(){
    int offset = getCaretPosition();
    return sd.getDefaultRootElement().getElementIndex(offset);
  }
  private int getCaretColumn(){
    int sStart = getCaretPosition();
    Element root = sd.getDefaultRootElement();
    int n = root.getElementIndex(sStart);
    Element para = root.getElement(n);
    int start = para.getStartOffset();
    return sStart - start + 1;
  }  
  
  /**
   * Insert a string at the beginning of each selected lines.
   * Used for indentation or comment 
   * @param str the string to be inserted
   */
  public void insertStringAtBeginningLines(String str){
    int sStart = getSelectionStart();
    int sEnd = getSelectionEnd();  
    Element root = sd.getDefaultRootElement();
    Element para;
    int start = root.getElementIndex(sStart);
    int end = root.getElementIndex(sEnd);
    for (int i = start; i <= end; i++){
      para = root.getElement(i);
      try {
        sd.insertString( para.getStartOffset(), str,null );
      } catch (BadLocationException ex) {
        System.err.println("Text Insertion error!");
      }      
    }
  }  
  
}





