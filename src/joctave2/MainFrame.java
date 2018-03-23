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
package joctave2;

import java.awt.*;
import java.awt.event.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import jcolortextpane.*;

public final class MainFrame extends javax.swing.JFrame implements ColorTextPaneListener{

  private QuitAction quitAction = new QuitAction("Quit",
          new javax.swing.ImageIcon(getClass().getResource("/img/Crystal_Clear_action_exit-24.png")),
          "Quit " + appName, 0);
  private NewAction newAction = new NewAction("New",
          new javax.swing.ImageIcon(getClass().getResource("/img/Crystal_Clear_action_filenew24.png")),
          "New File", 0);
  private OpenAction openAction = new OpenAction("Open",
          new javax.swing.ImageIcon(getClass().getResource("/img/openfolder_26x26.png")),
          "Open a file", 0);
  private SaveAsAction saveAsAction = new SaveAsAction("Save as ...",
          new javax.swing.ImageIcon(getClass().getResource("/img/saveas_26x26.png")),
          "Save the file as ...", 0);
  public SaveAction saveAction = new SaveAction("Save",
          new javax.swing.ImageIcon(getClass().getResource("/img/save_26x26.png")),
          "Save the file (Ctrl S)", 0);
  private CloseAction closeAction = new CloseAction("Close",
          new javax.swing.ImageIcon(getClass().getResource("/img/Crystal_Clear_action_button_cancel-24.png")),
          "Close this file", 0);
  private LaunchOctaveAction launchOctaveAction = new LaunchOctaveAction("Launch Octave",
          new javax.swing.ImageIcon(getClass().getResource("/img/runoctave24.png")),
          "Launch Octave", 0);
  private StopOctaveAction stopOctaveAction = new StopOctaveAction("Stop Octave",
          new javax.swing.ImageIcon(getClass().getResource("/img/stopoctave24.png")),
          "Stop Octave", 0);
  public RunFileAction runFileAction = new RunFileAction("Run file",
          new javax.swing.ImageIcon(getClass().getResource("/img/Crystal_Clear_action_run.png")),
          "Run file (F5)", 0);
  private PreferencesAction preferencesAction = new PreferencesAction("Preferences",
          new javax.swing.ImageIcon(getClass().getResource("/img/Icon_tools24.png")),
          "Preferences", 0);
  private AboutAction aboutAction = new AboutAction("About...",
          new javax.swing.ImageIcon(getClass().getResource("/img/ksmiletris24.png")),
          "About... and Help", 0); 
  private UndoAction undoAction = new UndoAction("Undo",
          new javax.swing.ImageIcon(getClass().getResource("/img/undo_26x26.png")),
          "Undo", 0);  
  private RedoAction redoAction = new RedoAction("Redo",
          new javax.swing.ImageIcon(getClass().getResource("/img/redo_26x26.png")),
          "Redo", 0);  
  private CopyAction copyAction = new CopyAction("Copy",
          new javax.swing.ImageIcon(getClass().getResource("/img/copy_26x26.png")),
          "Copy", 0);   
  private PasteAction pasteAction = new PasteAction("Paste",
          new javax.swing.ImageIcon(getClass().getResource("/img/paste_26x26.png")),
          "Paste", 0); 
  private CutAction cutAction = new CutAction("Cut",
          new javax.swing.ImageIcon(getClass().getResource("/img/Editcut24.png")),
          "Cut", 0);
  private IndentAction indentAction = new IndentAction("Indent",
          new javax.swing.ImageIcon(getClass().getResource("/img/indent.png")),
          "Indent", 0);   
  private UnIndentAction unIndentAction = new UnIndentAction("Unindent",
          new javax.swing.ImageIcon(getClass().getResource("/img/unindent.png")),
          "Unindent", 0);  
  private CommentAction commentAction = new CommentAction("Comment",
          null,
          "Comment", 0);    
  private MainFrame mf;
  private JOctavePane jpo;
  private int fileNew = 1; // 
  private ArrayList<FileElement> files = new ArrayList<>();
  private JFileChooser chooser = new JFileChooser();
  private OctaveFilter openFilter, saveFilter;
  private Preferences pref = new Preferences(false);
  private Process process = null;
  private PrintWriter m_out;
  private boolean octaveLaunched = false;
  public static final String appName = "JOctave2";
  public static final String version = "1.0";
  private OctaveLexer octaveLexer = new OctaveLexer();
  private JPopupMenu popup = new JPopupMenu();

  @SuppressWarnings("LeakingThisInConstructor")
  public MainFrame() {
    initComponents();
    pref.loadProperties();
    mf = this;
    createUI();
    newAction.actionPerformed(null);
    pack();
    jSplitPane1.setDividerLocation(0.5);
    setLocationRelativeTo(null);
    
    addWindowListener(new WindowAdapter() {

      @Override
      public void windowClosing(WindowEvent evt) {
        quitAction.actionPerformed(null);
      }
    });
    jSplitPane1.addPropertyChangeListener(JSplitPane.DIVIDER_LOCATION_PROPERTY, new PropertyChangeListener() {

      @Override
      public void propertyChange(PropertyChangeEvent pce) {
        int max = jSplitPane1.getMaximumDividerLocation();
        int min = jSplitPane1.getMinimumDividerLocation();
        double pos = 1.0 * (jSplitPane1.getDividerLocation() - min) / (max - min);
        pref.dividerLocation = pos;
      }
    });
    int max = jSplitPane1.getMaximumDividerLocation();
    int min = jSplitPane1.getMinimumDividerLocation();
    int pos = (int) Math.round((max - min) * pref.dividerLocation) + min;
    jSplitPane1.setDividerLocation(pos);
    saveFilter = new OctaveFilter(
            new String[]{"m"},
            "Octave / Matlab files (*.m)");
    openFilter = new OctaveFilter(
            new String[]{"m"},
            "Octave / Matlab files (*.m)");
    chooser.addChoosableFileFilter(openFilter);
    //chooser.addChoosableFileFilter(saveFilter);
    jTabbedPane1.addChangeListener(new ChangeListener() {
      @Override
      public void stateChanged(ChangeEvent e) {
        updateActions();
      }
    });    
    jTabbedPane1.getSelectedComponent().requestFocus();

    keyboard();
    popup();
  }

  private void createUI() {
    setTitle("JOctave2");
    setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/octave48.png")));
    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
    setPreferredSize(new Dimension(800, 600));
    toolBar.add(newAction);
    toolBar.add(openAction);
    toolBar.add(saveAsAction);
    toolBar.add(saveAction);
    toolBar.add(preferencesAction);  
    toolBar.add(launchOctaveAction);
    toolBar.add(stopOctaveAction);
    toolBar.add(runFileAction);
    toolBar.add(aboutAction);
    toolBar.add(quitAction);
    jpo = new JOctavePane(this);
    jSplitPane1.setRightComponent(jpo);
    preferencesChanged();
  }
  private void popup(){
    popup.add(runFileAction);
    popup.add(undoAction);
    popup.add(redoAction);
    popup.addSeparator();
    popup.add(cutAction);
    popup.add(copyAction);
    popup.add(pasteAction);
    popup.addSeparator();
    popup.add(commentAction);
    popup.add(indentAction);
    popup.add(unIndentAction);     
  }
  private void keyboard(){
    KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new KeyEventDispatcher() {

      @Override
      public boolean dispatchKeyEvent(KeyEvent e) {
        if (e.getID() == KeyEvent.KEY_RELEASED) {
          int modifiersEx = e.getModifiersEx();
          String mod = KeyEvent.getModifiersExText(modifiersEx);
          if (e.getKeyCode() == KeyEvent.VK_F5) {
            runFileAction.actionPerformed(null);
          }
          else if (e.getKeyCode() == KeyEvent.VK_Z && mod.equals("Ctrl")) {  
            undoAction.actionPerformed(null);
            System.out.println("undo");
          } else if (e.getKeyCode() == KeyEvent.VK_Y  && mod.equals("Ctrl")) {
            redoAction.actionPerformed(null);
          }

        } else if (e.getID() == KeyEvent.KEY_TYPED) {

        }
        //return true: supprime l'event de la queue de message
        return false;
      }
    });    
  }

  @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        toolBar = new javax.swing.JToolBar();
        jSplitPane1 = new javax.swing.JSplitPane();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        statusPanel = new javax.swing.JPanel();
        caretLabel = new javax.swing.JLabel();
        fontLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        toolBar.setFloatable(false);
        toolBar.setRollover(true);

        jSplitPane1.setOrientation(javax.swing.JSplitPane.VERTICAL_SPLIT);
        jSplitPane1.setTopComponent(jTabbedPane1);

        caretLabel.setText("Caret : ");

        fontLabel.setText("Font :");

        javax.swing.GroupLayout statusPanelLayout = new javax.swing.GroupLayout(statusPanel);
        statusPanel.setLayout(statusPanelLayout);
        statusPanelLayout.setHorizontalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(caretLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(fontLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        statusPanelLayout.setVerticalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusPanelLayout.createSequentialGroup()
                .addGroup(statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(caretLabel)
                    .addComponent(fontLabel))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(toolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(statusPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jSplitPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(toolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSplitPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 234, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(statusPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

  public static void main(String args[]) {
    try {
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
        if ("Nimbus".equals(info.getName())) {
          javax.swing.UIManager.setLookAndFeel(info.getClassName());
          break;
        }
      }      
      
    } catch (ClassNotFoundException | InstantiationException |
            IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
    }
    java.awt.EventQueue.invokeLater(new Runnable() {

      @Override
      public void run() {
        new MainFrame().setVisible(true);
      }
    });
  }

  public void sendCommand(String str) {
    jpo.getTextarea().append(str);
    jpo.getTextarea().append("\n");
    sendStr(str);
  }

  private boolean TryToLaunchOctave(String path, String params) {
    try {
      //process = runtime.exec(octaveFile2);
      process = Runtime.getRuntime().exec(path + " " + params);
      m_out = new PrintWriter(process.getOutputStream());
      octaveLaunched = true;
    } catch (Exception e) {
      octaveLaunched = false;
      System.err.println(e.getMessage());
      JOptionPane.showMessageDialog(null, "Unable to launch Octave!");
      //displayConfigDialog();
      return false;
    }
    new Thread() {

      @Override
      public void run() {
        try {
          BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
          String line;
          try {
            while ((line = reader.readLine()) != null) {
              // Traitement du flux de sortie de l'application si besoin est
              jpo.getTextarea().append(line + "\n");
            }
          } finally {
            reader.close();
          }
        } catch (IOException ioe) {
          System.err.println(ioe.getMessage());
        }
      }
    }.start();
    // Consommation de la sortie d'erreur de l'application externe dans un Thread separe
    new Thread() {

      @Override
      public void run() {
        try {
          BufferedReader reader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
          String line;
          try {
            while ((line = reader.readLine()) != null) {
              // Traitement du flux d'erreur de l'application si besoin est
              jpo.getTextarea().append("> " + line + "\n");
            }
          } finally {
            reader.close();
          }
        } catch (IOException ioe) {
          System.err.println(ioe.getMessage());
        }
      }
    }.start();

    //process.destroy();
    return true;
  }

  private void sendStr(String str) {
    if (!octaveLaunched) {
      return;
    }
    try {
      m_out.println(str);
      m_out.flush();
    } catch (Exception e) {
      System.err.println(e.getMessage());
    }
  }

//  public void fileModified() {
//    FileElement fe = getSelectedFileElement();
//    reNameSelectedTabPane(fe.getName() + "*");
//    fe.setModified(true);
//    updateActions();
//  }

//  public void caretPositionChanged(JEditorPane jcp) {
////    int caretX = jcp.getCaretColumn();
////    int caretY = jcp.getCaretLine();
////    caretLabel.setText("Caret : " + caretX + " " + caretY);
//  }
  private void setStyle(Style style, String fontName, int fontSize,
          Color color, boolean bold, boolean italic){
    StyleConstants.setFontFamily(style, fontName);
    StyleConstants.setFontSize(style, fontSize);
    StyleConstants.setForeground(style, color);
    StyleConstants.setBold(style, bold);
    StyleConstants.setItalic(style, italic);
  }
  private void defineStyles(){
    int size = Integer.parseInt(pref.editorSize);
    setStyle(JFlexOctave.TYPE1, pref.editorFont, size, pref.operators, pref.operatorsBold, pref.operatorsItalic);
    setStyle(JFlexOctave.TYPE2, pref.editorFont, size, pref.keywords, pref.keywordsBold, pref.keywordsItalic);
    setStyle(JFlexOctave.TYPE3, pref.editorFont, size, pref.numbers, pref.numbersBold, pref.numbersItalic);
    setStyle(JFlexOctave.TYPE4, pref.editorFont, size, pref.ids, pref.identificatorsBold, pref.identificatorsItalic);
    setStyle(JFlexOctave.TYPE5, pref.editorFont, size, pref.comments, pref.commentsBold, pref.commentsItalic);
    setStyle(JFlexOctave.TYPE6, pref.editorFont, size, pref.strings, pref.stringsBold, pref.stringsItalic);
    setStyle(JFlexOctave.TYPE7, pref.editorFont, size, pref.errors, pref.errorsBold, pref.errorsItalic);
    setStyle(JFlexOctave.TYPE8, pref.editorFont, size, pref.functions, pref.functionsBold, pref.functionsItalic);     
    Font newFont = new Font(pref.editorFont, Font.PLAIN, size);
    for (FileElement fe : files) {
      fe.getTextPane().setFont(newFont);
      fe.getTextPane().setBackground(pref.editorBackColor);
      fe.getTextPane().stylesChanged();
    }    
  }
  private void preferencesChanged() {
    defineStyles();
    fontLabel.setText(pref.editorFont + " size " + pref.editorSize);
    jpo.preferencesChanged(pref);
    stopOctaveAction.actionPerformed(null);
    launchOctaveAction.actionPerformed(null);
  }

  private void updateActions() {
    launchOctaveAction.setEnabled(!octaveLaunched);
    stopOctaveAction.setEnabled(octaveLaunched); 
    FileElement fe = getSelectedFileElement();
    boolean ok = fe != null;

    saveAsAction.setEnabled(ok);
    saveAction.setEnabled(ok && fe.isModified() && fe.isNameAvailable());
    closeAction.setEnabled(ok);
    runFileAction.setEnabled(ok && octaveLaunched);
    
    if (!ok){
      return;
    }
    JColorTextPane jctp = fe.getTextPane();
    undoAction.setEnabled(jctp.isUndoPossible());
    redoAction.setEnabled(jctp.isRedoPossible());
    cutAction.setEnabled(jctp.isTextSelected());
    copyAction.setEnabled(jctp.isTextSelected());
    pasteAction.setEnabled(true);
    indentAction.setEnabled(jctp.isTextSelected());
    unIndentAction.setEnabled(true);
    commentAction.setEnabled(true);
    
  }

  @Override
  public void textChanged(TextChangedEvent event) {
    FileElement fe = getSelectedFileElement();
    reNameSelectedTabPane(fe.getName() + "*");
    fe.setModified(true);
    updateActions();
  }

  @Override
  public void caretMoved(CaretMovedEvent event) {
    caretLabel.setText("Caret : " + (event.getCaretLine() + 1) + "-" + event.getCaretColumn());
  }

  private class QuitAction extends AbstractAction {

    public QuitAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      for (FileElement fe : files){
        if (!canClose(fe)){
          return;
        }
      }
      for (int i = files.size() - 1; i > -1; i--){
        FileElement fe = files.get(i);
        closeFileElement(fe);      
      }
      stopOctaveAction.actionPerformed(null);
      //System.out.println("last dir : " + pref.lastDir);
      pref.saveProperties();      
      System.exit(0);
    }
  }

  private void createNewEditor(String dir, String name, boolean modified,
          boolean availableName, String text) {
    JColorTextPane jctp = new JColorTextPane();
    MouseListener popupListener = new PopupListener();
    jctp.addMouseListener(popupListener);    
    jctp.addLexiconPaneListener(this);
    jctp.setLexer(octaveLexer);
    JScrollPane jsp = new JScrollPane(jctp);
    TextLineNumber tln = new TextLineNumber(jctp);
    jctp.setText(text);
    jsp.setRowHeaderView(tln);
    jctp.setLineWrap(false);

    FileElement fe = new FileElement(dir, name, modified, availableName, jctp, jsp, tln);
    files.add(fe);
    jTabbedPane1.addTab(fe.getName(), jsp);
    int index = jTabbedPane1.getTabCount() - 1;
    jTabbedPane1.setTabComponentAt(index, new ButtonTabComponent(jTabbedPane1, mf));
    jTabbedPane1.setSelectedIndex(index);
//    textPane.getDocument().addDocumentListener(textPane);
//    textPane.addCaretListener(textPane);
//    jctp.updateText(null);
    jTabbedPane1.repaint();
  }

  private class NewAction extends AbstractAction {

    public NewAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      createNewEditor("", "No name " + fileNew, false, false, "");
      fileNew++;
      updateActions();
    }
  }

  private class OpenAction extends AbstractAction {

    public OpenAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }
    private String open(String fileName) {
      String str;
      String str2 = "";
      BufferedReader br;
      try {
        br = new BufferedReader(new FileReader(fileName));
        while ((str = br.readLine()) != null) {
          str2 += str + "\n";
        }
        br.close();
      } catch (Exception e) {
        JOptionPane.showMessageDialog(mf, new String[]{
                  "Unable to open file", fileName,},
                "File Open Error", JOptionPane.ERROR_MESSAGE);
        return null;
      }
      return str2;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
      chooser.setFileFilter(openFilter);
      chooser.setCurrentDirectory(new File(pref.lastDir));
      String approve = "Open";
      int returnVal = chooser.showDialog(null, approve);
      if (returnVal == JFileChooser.APPROVE_OPTION) {
        String dir = chooser.getCurrentDirectory().toString();
        String name = chooser.getSelectedFile().getName();
        String text = open(dir + File.separator + name);
        createNewEditor(dir, name, false, true, text);
        updateActions();
        // close the first file if empty
        if (files.size() == 2){
          FileElement fe = files.get(0);
          if (!fe.isNameAvailable() && fe.getTextPane().getText().length() == 0){
            closeFileElement(fe);
          }
        }
        pref.lastDir = dir;
      }
    }
  }

  private JColorTextPane getColorTextPane(JScrollPane jsp) {
    for (FileElement fe : files) {
      if (fe.getJsp().equals(jsp)) {
        return fe.getTextPane();
      }
    }
    return null;
  }

  private FileElement getFileElementFromColorPane(JColorTextPane ep) {
    for (FileElement fe : files) {
      if (fe.getTextPane().equals(ep)) {
        return fe;
      }
    }
    return null;
  }

  private FileElement getSelectedFileElement() {
    JScrollPane jsp = (JScrollPane) jTabbedPane1.getSelectedComponent();
    if (jsp == null) {
      return null;
    }
    JColorTextPane ep = getColorTextPane(jsp);
    FileElement fe = getFileElementFromColorPane(ep);
    return fe;
  }

  private int getTabPaneIndex(FileElement fe){
    int n = -1;
    for (int i = 0; i < jTabbedPane1.getTabCount(); i++){
      JScrollPane jsp = (JScrollPane) jTabbedPane1.getComponentAt(i);
      if (jsp.equals(fe.getJsp())){
        return i;
      }
    }
    return n;
  }
  private void reNameTabPane(int index, String newName){
    jTabbedPane1.setTitleAt(index, newName);
  }
  
  private void reNameSelectedTabPane(String newName) {
    reNameTabPane(jTabbedPane1.getSelectedIndex(), newName); 
  }

  private boolean saveFile(FileElement fe){
    String fileName = fe.getDir() + File.separator + fe.getName();
    try {
      OutputStream os = new BufferedOutputStream(new FileOutputStream(fileName));
      try (Writer w = new OutputStreamWriter(os)) {
        w.write(fe.getTextPane().getText());
        fe.setModified(false);
        reNameTabPane(getTabPaneIndex(fe), fe.getName());
        return true;
      }
    } catch (IOException e) {
      JOptionPane.showMessageDialog(mf, new String[]{
                "Unable to save file", fileName,},
              "File Save Error", JOptionPane.ERROR_MESSAGE);
      fe.setModified(true);  
      reNameTabPane(getTabPaneIndex(fe), fe.getName() + "*");
      return false;
    }    
  }
  
  private boolean saveFileAs(FileElement fe){
    chooser.setCurrentDirectory(new File(pref.lastDir));
    chooser.setFileFilter(saveFilter);
    String approve = "Save";
    int returnVal = chooser.showDialog(null, approve);
    boolean saveAs = false;
    if (returnVal == JFileChooser.APPROVE_OPTION) {
      if (chooser.getSelectedFile().exists()) {
        if (JOptionPane.showConfirmDialog(mf, "Overwrite this file?",
                "Warning", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
          saveAs = true;
        }
      } else {
        saveAs = true;
      }
      
    } 
    if (saveAs){
      fe.setDir(chooser.getCurrentDirectory().toString());
      fe.setName(chooser.getSelectedFile().getName());
      fe.setNameAvailable(true);
      saveAs = saveFile(fe);  
      pref.lastDir = chooser.getCurrentDirectory().toString();
    }
    return saveAs;
  }
  
  private class SaveAsAction extends AbstractAction {

    public SaveAsAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      FileElement fe = getSelectedFileElement();
      saveFileAs(fe);
      updateActions();
    }
  }

  /**
   * Save the selected file
   */
  public class SaveAction extends AbstractAction {

    public SaveAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
      FileElement fe = getSelectedFileElement();
      if (fe != null) {
        if (saveFile(fe)) {  

        } else {

        }
      }
      updateActions();
    }
  }

  
  private void closeFileElement(FileElement fe)  {
    JScrollPane jsp;
    for (int i = 0; i < jTabbedPane1.getTabCount(); i++){
      jsp = (JScrollPane) jTabbedPane1.getComponentAt(i);
      if (jsp.equals(fe.getJsp())){
        files.remove(fe);
        jTabbedPane1.remove(i);
        break;
      }
    }
    updateActions();
  }
  
  public void closeTab(int n) {
    JScrollPane jsp = (JScrollPane) jTabbedPane1.getComponentAt(n);
    for (FileElement fe : files){
      if (fe.getJsp().equals(jsp)){
        if (canClose(fe)){
          closeFileElement(fe);
        }
        return;
      }
    }
  }
  private boolean canClose(FileElement fe){
    if (fe != null) {
      if (fe.isModified()) {
        int ret = JOptionPane.showConfirmDialog(mf,
                fe.getName() + " is not saved! Save it?",
                "Warning", JOptionPane.YES_NO_CANCEL_OPTION);
        if (ret == JOptionPane.YES_OPTION) {
          if (fe.isNameAvailable()){
            return saveFile(fe);
          } else {
            return saveFileAs(fe);
          }
        } else if (ret == JOptionPane.CANCEL_OPTION){
          return false;
        } else { // NO_OPTION
          return true;
        }
      } else {
        return true;
      }
    } else {
      return false;
    }    
  }
  
  /**
   * Close the visible pane
   */
  private class CloseAction extends AbstractAction {

    public CloseAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      FileElement fe = getSelectedFileElement();
      if (canClose(fe)) {
        closeFileElement(fe);
      }
      updateActions();
    }
  }

  private class LaunchOctaveAction extends AbstractAction {

    public LaunchOctaveAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      jpo.getTextarea().setText("");
      TryToLaunchOctave(pref.octavePath, pref.octaveParams);
      String[] starts = pref.startCommand.split("\n");
      String command;
      if (starts.length > 0){
        for (int i = 0; i < starts.length; i++){
          command = starts[i];
          command.trim();
          if (!"".equals(command)){
            sendStr(command);
          }          
        }
      }
      //SendStr("PS1 (\"\")");
      updateActions();
    }
  }

  private class StopOctaveAction extends AbstractAction {

    public StopOctaveAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      if (octaveLaunched) {
        process.destroy();
        octaveLaunched = false;
      }
      updateActions();
    }
  }

  public class RunFileAction extends AbstractAction {

    public RunFileAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      jpo.getTextarea().setText("Run : " + getSelectedFileElement().getName());
      if (pref.autoSave){
        if (saveAction.isEnabled()){
          saveAction.actionPerformed(e);
        }
      }
      if (pref.autoChangeDirectory){
        //sendCommand("cd " + pref.lastDir);
        sendStr("cd " + pref.lastDir);
      }
      String[] runs = pref.runCommand.split("\n");
      String command;
      if (runs.length > 0){
        for (int i = 0; i < runs.length; i++){
          command = runs[i];
          command.trim();
          if (!"".equals(command)){
            sendStr(command);
          }
        }
      }      
      JScrollPane jsp = (JScrollPane) jTabbedPane1.getSelectedComponent();
      JColorTextPane ep = getColorTextPane(jsp);
      sendStr(ep.getText());
      updateActions();
    }
  }

  private class PreferencesAction extends AbstractAction {

    public PreferencesAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      JPrefDialog jdp = new JPrefDialog(mf, pref);
      jdp.setVisible(true);
      if (jdp.isOk()) {
//        Preferences p = jdp.getPreferences();
//        p.cloneInto(pref);
        pref = jdp.getPreferences();
        preferencesChanged();
      }
      jdp.dispose();
      updateActions();
    }
  }
  private class AboutAction extends AbstractAction {

    public AboutAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      JAboutDialog jda = new JAboutDialog(mf, true, "About " + appName, appName, version);
      jda.setVisible(true);
      //System.out.println(jda.test);
      jda.dispose();
    }
  }
  private class UndoAction extends AbstractAction {

    public UndoAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      getSelectedFileElement().getTextPane().undo();
    }
  }  
  private class RedoAction extends AbstractAction {

    public RedoAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      getSelectedFileElement().getTextPane().redo();
    }
  }  
  private class CopyAction extends AbstractAction {

    public CopyAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      getSelectedFileElement().getTextPane().copy();
    }
  } 
  private class PasteAction extends AbstractAction {

    public PasteAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      getSelectedFileElement().getTextPane().paste();
    }
  }  
  private class CutAction extends AbstractAction {

    public CutAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      getSelectedFileElement().getTextPane().cut();
    }
  }  
  private class IndentAction extends AbstractAction {

    public IndentAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      getSelectedFileElement().getTextPane().insertStringAtBeginningLines("\t");
    }
  } 
  private class UnIndentAction extends AbstractAction {

    public UnIndentAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      
    }
  }
  private class CommentAction extends AbstractAction {

    public CommentAction(String text, ImageIcon icon, String desc, Integer mnemonic) {
      super(text, icon);
      putValue(SHORT_DESCRIPTION, desc);
      putValue(MNEMONIC_KEY, mnemonic);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      getSelectedFileElement().getTextPane().insertStringAtBeginningLines("#");
    }
  } 
  
  /**
   * Filtres d'ouverture ou d'enregistrement de fichier Récupéré :
   * http://prevert.upmf-grenoble.fr/Prog/Java/swing/JFileChooser.html
   */
  private class OctaveFilter extends javax.swing.filechooser.FileFilter {
    String[] lesSuffixes;
    String laDescription;

    public OctaveFilter(String[] lesSuffixes,
            String laDescription) {
      this.lesSuffixes = lesSuffixes;
      this.laDescription = laDescription;
    }

    boolean appartient(String suffixe) {
      for (int i = 0; i < lesSuffixes.length; ++i) {
        if (suffixe.equals(lesSuffixes[i])) {
          return true;
        }
      }
      return false;
    }

    @Override
    public boolean accept(File f) {
      if (f.isDirectory()) {
        return true;
      }
      String suffixe = null;
      String s = f.getName();
      int i = s.lastIndexOf('.');
      if (i > 0 && i < s.length() - 1) {
        suffixe = s.substring(i + 1).toLowerCase();
      }
      return suffixe != null && appartient(suffixe);
    }

    @Override
    public String getDescription() {
      return laDescription;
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel caretLabel;
    private javax.swing.JLabel fontLabel;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JPanel statusPanel;
    private javax.swing.JToolBar toolBar;
    // End of variables declaration//GEN-END:variables
}
