/* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *
 Copyright (C) 2008-2013  Marchand Eric <ricoh51@free.fr>
    
 This file is part of JOctave2.

 Freegressi is free software: you can redistribute it and/or modify
 it under the terms of the GNU General Public License as published by
 the Free Software Foundation, either version 3 of the License, or
 (at your option) any later version.

 Freegressi is distributed in the hope that it will be useful,
 but WITHOUT ANY WARRANTY; without even the implied warranty of
 MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 GNU General Public License for more details.

 You should have received a copy of the GNU General Public License
 along with Freegressi.  If not, see <http://www.gnu.org/licenses/>.

 * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * */
package vieux;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.prefs.Preferences;
import javax.swing.*;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.ComponentUI;
import javax.swing.text.*;
import jcolortextpane.StyledToken;
import joctave2.MainFrame;


/**
 * Classe qui définit un JTextPane spécialisé dans la coloration syntaxique.
 * Pour Octave
 *
 * @author marchand
 */
public class JEditorPane extends JTextPane implements DocumentListener, CaretListener{
  private StyledDocument sd;
  private static String EOL = System.getProperty("line.separator");
  public final static StyleContext sc = new StyleContext();
  public static Style OPERATOR = sc.addStyle("operator", null);
  public static Style KEYWORD = sc.addStyle("keyword", null);
  public static Style NUMBER = sc.addStyle("number", null);
  public static Style COMMENT = sc.addStyle("comment", null);
  public static Style STRING = sc.addStyle("string", null);
  public static Style PAREN = sc.addStyle("paren", null);
  public static Style OTHER = sc.addStyle("other", null);  
  public static Style ERRORS = sc.addStyle("error", null);
  public static Style FUNCTIONS = sc.addStyle("functions", null);
  private int caretPosition;
  private UndoAction undoAction = new UndoAction("Undo (Ctrl Z)",
          new javax.swing.ImageIcon(getClass().getResource("/img/undo_26x26.png")),
          "Undo", 0);
  private RedoAction redoAction = new RedoAction("Redo (Ctrl Y)",
          new javax.swing.ImageIcon(getClass().getResource("/img/redo_26x26.png")),
          "Redo", 0);
  private CommentAction commentAction = new CommentAction("Toggle comment (Ctrl Shift C)",
          null,
          "Insert or delete comments", 0);  
  private TabAction tabAction = new TabAction("Indent (Tab)",
          new javax.swing.ImageIcon(getClass().getResource("/img/indent.png")),
          "Tabulations", 0);  
  private ShiftTabAction shiftTabAction = new ShiftTabAction("Unindent (Shift Tab)",
          new javax.swing.ImageIcon(getClass().getResource("/img/unindent.png")),
          "Tabulations", 0);   
  private CopyAction copyAction = new CopyAction("Copy to clipboard (Ctrl C)",
          new javax.swing.ImageIcon(getClass().getResource("/img/copy_26x26.png")),
          "Copy", 0);  
  private PasteAction pasteAction = new PasteAction("Paste from clipboard (Ctrl V)",
          new javax.swing.ImageIcon(getClass().getResource("/img/paste_26x26.png")),
          "Paste", 0);  
  private CutAction cutAction = new CutAction("Cut to clipboard (Ctrl X)",
          new javax.swing.ImageIcon(getClass().getResource("/img/Editcut24.png")),
          "Cut", 0);  
  private ArrayList<EditState> states = new ArrayList<>();
  private int maxUndo = 50;
  private int index = -1;
  private boolean mustUpdate = true;
  private final MainFrame mf;
  private Preferences pref;
  private JPopupMenu popup = new JPopupMenu();
  
  public JEditorPane(MainFrame mf, Preferences pref){
    super();
    this.mf = mf;
    this.pref = pref;
    setDoubleBuffered(true);
    sd = new DefaultStyledDocument();
    setDocument(sd);
    preferencesChanged(pref);   
    updateText(null);   
    createKeyBindings();
    MouseListener popupListener = new PopupListener();
    addMouseListener(popupListener);
    popup.add(mf.runFileAction);
    popup.add(undoAction);
    popup.add(redoAction);
    popup.addSeparator();
    popup.add(cutAction);
    popup.add(copyAction);
    popup.add(pasteAction);
    popup.addSeparator();
    popup.add(commentAction);
    popup.add(tabAction);
    popup.add(shiftTabAction);    
    
    updateActions();
  }
  private void createKeyBindings(){
    KeyStroke ctrlZ = KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_MASK);
    getInputMap().put(ctrlZ, "undo");
    getActionMap().put("undo",undoAction);
    KeyStroke ctrlY = KeyStroke.getKeyStroke(KeyEvent.VK_Y, InputEvent.CTRL_MASK);
    getInputMap().put(ctrlY, "redo");
    getActionMap().put("redo",redoAction);
    KeyStroke ctrlS = KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_MASK);
    getInputMap().put(ctrlS, "save");
    getActionMap().put("save",mf.saveAction); 
    KeyStroke F5 = KeyStroke.getKeyStroke("F5");
    getInputMap().put(F5, "run");
    getActionMap().put("run",mf.runFileAction);
    KeyStroke ctrlShiftC = KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_MASK | InputEvent.SHIFT_MASK);
    getInputMap().put(ctrlShiftC, "comment");
    getActionMap().put("comment",commentAction);   
    KeyStroke tab = KeyStroke.getKeyStroke("TAB");
    getInputMap().put(tab, "tab");
    getActionMap().put("tab",tabAction); 
    KeyStroke shiftTab = KeyStroke.getKeyStroke(KeyEvent.VK_TAB, InputEvent.SHIFT_MASK);
    getInputMap().put(shiftTab, "shiftTab");
    getActionMap().put("shiftTab",shiftTabAction);    
  }
  /**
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
  
  private void setStyle(Style style, Color color, boolean bold, boolean italic){
    StyleConstants.setForeground(style, color);
    StyleConstants.setBold(style, bold);
    StyleConstants.setItalic(style, italic);
  }
  public final void preferencesChanged(Preferences pref){
    this.pref = pref;
//    Font newFont = new Font(pref.editorFont, Font.PLAIN, Integer.parseInt(pref.editorSize));
//    setFont(newFont);
//    setBackground(pref.editorBackColor);
//    setStyle(OPERATOR, pref.operators, pref.operatorsBold, pref.operatorsItalic);
//    setStyle(KEYWORD, pref.keywords, pref.keywordsBold, pref.keywordsItalic);
//    setStyle(NUMBER, pref.numbers, pref.numbersBold, pref.numbersItalic);
//    setStyle(COMMENT, pref.comments, pref.commentsBold, pref.commentsItalic);
//    setStyle(STRING, pref.strings, pref.stringsBold, pref.stringsItalic);
//    setStyle(OTHER, pref.ids, pref.identificatorsBold, pref.identificatorsItalic);
//    setStyle(ERRORS, pref.errors, pref.errorsBold, pref.errorsItalic);
//    setStyle(FUNCTIONS, pref.functions, pref.functionsBold, pref.functionsItalic);
    
    updateText(null);
  }

  /**
   * Colore le texte avec la liste de StyledTokens fournie.
   *
   * @param styledTokens
   */
  private void colorize(final ArrayList<StyledToken> styledTokens){
    try{
      SwingUtilities.invokeLater(new Runnable() {
        @Override
        public void run() {
          for (StyledToken st : styledTokens){
            sd.setCharacterAttributes(st.getOffset(),st.getLength(),
                    st.getStyle(), true);
          }
        }
      });
    }catch(Exception ex){
      System.err.println("JColorPane error, in method colorize");
    }
  }

  public final void updateText(DocumentEvent e){
//    String text = getText() + "\n";
//    EditState es = createStyledTokens(text);
//    colorize(es.getTokens());    
//    addEditState(es);
  }
//  private EditState createStyledTokens(String text){
//    ArrayList<StyledToken> tokens = new ArrayList<>();
//		text = text.replace(EOL, "\n");
//		try {
//			Lexer lex = new Lexer(new java.io.StringReader(text), tokens);
//			lex.yylex();
//      EditState es = new EditState(text, tokens, caretPosition);
//      return es;    
//		} catch (Exception ex) {
//      System.err.println(ex.getMessage());
//			return null;
//		}    
//  }
  
  @Override
  public void insertUpdate(DocumentEvent e) {
//    caretPosition += e.getLength();
//    if (mustUpdate) {
//      updateText(e);
//    } else{
//      mustUpdate = true;
//    }
//    mf.fileModified();
//    updateActions();
  }

  @Override
  public void removeUpdate(DocumentEvent e) {
//    if (mustUpdate) {
//      updateText(e);
//    }
//    mf.fileModified();
//    updateActions();
  }

  @Override
  public void changedUpdate(DocumentEvent e) {  }

  @Override
  public void caretUpdate(CaretEvent e) {
//    caretPosition = e.getDot();
//    mf.caretPositionChanged(this);
//    updateActions();
  }

  public int getCaretLine(){
    return getCaretLine(caretPosition);   
  }
  
  /**
   * from http://java-sl.com/tip_row_column.html
   * @return 
   */  
  private int getCaretLine (int pos){
    int rn = (pos==0) ? 1 : 0;
    try {
      int offs=pos;
      while( offs>0) {
        offs=Utilities.getRowStart(this, offs)-1;
        rn++;
      }
    } catch (BadLocationException e) {
      System.err.println("Caret problem!");
      return -1;
    }
    return rn;    
  }
  /**
   * from http://java-sl.com/tip_row_column.html
   * @return 
   */
  public int getCaretColumn(){
    try {
      return caretPosition-Utilities.getRowStart(this, caretPosition)+1;
    } catch (BadLocationException e) {
      System.err.println("Caret problem!");
    }
    return -1;
  }  
  
  private boolean isTextSelected(){
    int start = getSelectionStart();
    int end = getSelectionEnd(); 
    return (start != end);
  }
  private void updateActions() {
    boolean ts = isTextSelected();
    undoAction.setEnabled(isUndoPossible());
    redoAction.setEnabled(isRedoPossible());
    cutAction.setEnabled(ts);
    pasteAction.setEnabled(true);
    copyAction.setEnabled(ts);
    tabAction.setEnabled(true);
    shiftTabAction.setEnabled(ts);
    commentAction.setEnabled(true);
  }

  public class EditState {
    private String text;
    private ArrayList<StyledToken> tokens;
    private int caret;

    public EditState(String text, ArrayList<StyledToken> tokens, int caret){
      this.text = text;
      this.tokens = tokens;
      this.caret = caret;
    }

    public int getCaretPosition() {
      return this.caret;
    }

    public String getText() {
      return text;
    }

    public ArrayList<StyledToken> getTokens() {
      return tokens;
    }
  }  
 
  private void updateAll(EditState es){
    mustUpdate = false;
    setText(es.getText());
    colorize(es.getTokens());   
    requestFocus(); 
    setCaretPosition(es.getCaretPosition());
  }
  public void setMaxUndo(int maxUndo){
    this.maxUndo = maxUndo;
  } 
  private boolean isUndoPossible(){
    System.out.println("index : " + index);
    return index > 1;
  }

  private boolean isRedoPossible(){
    return index < states.size() - 1;
  }  
  private void addEditState(EditState es){
    // supprimer les éléments suivants index
    if (index != states.size() - 1) {
      for (int i = states.size() - 1; i > index; i--) {
        states.remove(i);
      }
    }
    // Ajouter le nouveau es à la liste
    states.add(es);
    index++;
    // Supprimer le premier élément s'il y en a trop
    if (states.size() > maxUndo){
      states.remove(0);
      index--;
    }
  }  

  public EditState undo(){
    if (!isUndoPossible()) {
      return null;
    }
    index--;
    EditState es = states.get(index);
    return es;
  }  
  public EditState redo(){
    if (!isRedoPossible()) {
      return null;
    }
    index++;
    EditState es = states.get(index);
    return es;
  }  
  // The Undo action
  public class UndoAction extends AbstractAction {
    public UndoAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }    
    @Override
    public void actionPerformed(ActionEvent evt) {
      if (!isUndoPossible()){
        return;
      }
      EditState es = undo();
      updateAll(es);
    }
  } 
  
  // The Redo action
  public class RedoAction extends AbstractAction {
    public RedoAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }    
    @Override
    public void actionPerformed(ActionEvent evt) {
      if (!isRedoPossible()){
        return;
      }
      EditState es = redo();
      updateAll(es);
    }
  }
          
  public class CopyAction extends AbstractAction {
    public CopyAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }    
    @Override
    public void actionPerformed(ActionEvent evt) {
      copy();
    }
  }

  public class PasteAction extends AbstractAction {
    public PasteAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }    
    @Override
    public void actionPerformed(ActionEvent evt) {    
      paste();
    }
  } 

  public class CutAction extends AbstractAction {
    public CutAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }    
    @Override
    public void actionPerformed(ActionEvent evt) {
      cut();
    }
  }  
  /**
   * The Comment action Ctrl Shift C
   * if the line begins with "%" : remove the "%"
   * else add "%" at the beginning of line
   */
  public class CommentAction extends AbstractAction {
    public CommentAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }    
    @Override
    public void actionPerformed(ActionEvent evt) {
      int start = getSelectionStart();
      int end = getSelectionEnd();
      int firstLine = getCaretLine(start);
      int lastLine = getCaretLine(end);
      Element root = sd.getDefaultRootElement();
      int paraLine;
      Element para;
      String str;
      for (int i = 0; i < root.getElementCount(); i++){
        para = root.getElement(i);
        paraLine = getCaretLine(para.getStartOffset());
        try {
          if (paraLine >= firstLine && paraLine <= lastLine){
            str = getText(para.getStartOffset(), 1);
            if (str.equals("%")){
              sd.remove(para.getStartOffset(), 1);
            }else{
              sd.insertString( para.getStartOffset(), "%",null );
            }
          }
        } catch (BadLocationException ex) {
          System.err.println("Text Insertion error!");
        }
      }
    }
  }
  
  // The Tabaction
  public class TabAction extends AbstractAction {
    public TabAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }    
    @Override
    public void actionPerformed(ActionEvent evt) {
//      int start = getSelectionStart();
//      int end = getSelectionEnd();  
//      if (start == end){ // insert normal tab
//        try {
//          sd.insertString( start, pref.tab,null );
//        } catch (BadLocationException ex) {
//          System.err.println("Text Insertion error!");
//        }
//      }else{ //insert tab at the beginning of the selected lines
//        int firstLine = getCaretLine(start);
//        int lastLine = getCaretLine(end);
//        Element root = sd.getDefaultRootElement();
//        int paraLine;
//        Element para;
//        for (int i = 0; i < root.getElementCount(); i++){
//          para = root.getElement(i);
//          paraLine = getCaretLine(para.getStartOffset());
//          try {
//            if (paraLine >= firstLine && paraLine <= lastLine){
//              sd.insertString( para.getStartOffset(), pref.tab,null );
//            }
//          } catch (BadLocationException ex) {
//            System.err.println("Text Insertion error!");
//          }
//        }        
//      }
    }
  }  

  // The ShiftTabaction
  public class ShiftTabAction extends AbstractAction {
    public ShiftTabAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }    
    @Override
    public void actionPerformed(ActionEvent evt) {
//      int start = getSelectionStart();
//      int end = getSelectionEnd();  
//      if (start != end){ // do nothing
//        int firstLine = getCaretLine(start);
//        int lastLine = getCaretLine(end);
//        Element root = sd.getDefaultRootElement();
//        int paraLine;
//        Element para;
//        String str; 
//        for (int i = 0; i < root.getElementCount(); i++){
//          para = root.getElement(i);
//          paraLine = getCaretLine(para.getStartOffset());
//          try {
//            if (paraLine >= firstLine && paraLine <= lastLine){
//              start = para.getStartOffset();
//              int n = 0;
//              for (int j = 0; j < pref.tab.length(); j++){
//                str = getText(start + j, 1);
//                if (str.equals(" ") || str.equals("\t")){
//                  n++;
//                }else{
//                  break;
//                } 
//              }
//              sd.remove(start, n);             
//            }
//          } catch (BadLocationException ex) {
//            System.err.println("Text Insertion error!");
//          }
//        }        
//      }
    }
  }  
  class PopupListener extends MouseAdapter {
    @Override
    public void mousePressed(MouseEvent e) {
        maybeShowPopup(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        maybeShowPopup(e);
    }

    private void maybeShowPopup(MouseEvent e) {
        if (e.isPopupTrigger()) {
            popup.show(e.getComponent(),
                       e.getX(), e.getY());
        }
    }
  }  
}
