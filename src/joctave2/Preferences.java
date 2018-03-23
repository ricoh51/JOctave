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

import java.awt.Color;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class Preferences{
  private String JOCTAVE_PROPS = "joctave.properties";
  private static Properties properties = new Properties();
  String octavePath = "";
  String octaveParams = "";
  Color operators , keywords, numbers, comments, strings, ids, errors, functions;
  boolean autoSave;
  String editorFont, editorSize;
  double dividerLocation;
  String lastDir;
  String tab;
  String octaveFont, octaveSize;
  Color octaveBackColor, octaveForeColor;
  String startCommand, runCommand;
  Color editorBackColor;
  boolean operatorsBold, operatorsItalic;
  boolean keywordsBold, keywordsItalic;
  boolean numbersBold, numbersItalic;
  boolean commentsBold, commentsItalic;
  boolean stringsBold, stringsItalic;
  boolean identificatorsBold, identificatorsItalic;
  boolean errorsBold, errorsItalic;
  boolean functionsBold, functionsItalic;
  boolean autoChangeDirectory;
  
  public Preferences(boolean def){
    if (def){
      octaveParams = "--interactive";
      if (isUnix()) {
        octavePath = "/usr/bin/octave";
      } else {
        octavePath = "";
      }
      operators = Color.BLUE;
      keywords = new Color(42, 60, 97);
      numbers = new Color(85, 53, 7);
      comments = new Color(130, 130, 130);
      strings = new Color(189, 134, 56);
      ids = new Color(5, 5, 5);
      errors = Color.RED;
      //temp.functions = new Color(87, 118, 87);
      functions = Color.ORANGE;
      autoSave = true;
      editorFont = "Arial";
      editorSize = "18";
      dividerLocation = 0.80;
      lastDir = "";
      tab = "    ";

      octaveFont = "Arial";
      octaveSize = "18";   
      octaveBackColor = new Color(0, 0, 0);
      octaveForeColor = new Color(255, 255, 255);
      startCommand = "";
      runCommand = "";
      
      editorBackColor = new Color(255, 255, 255);
      operatorsBold = true;
      operatorsItalic = false;
      keywordsBold = false;
      keywordsItalic = false;  
      numbersBold = false;
      numbersItalic = false;         
      commentsBold = false;
      commentsItalic = false;         
      stringsBold = false;
      stringsItalic = false;        
      identificatorsBold = false;
      identificatorsItalic = false;        
      errorsBold = false;
      errorsItalic = false;        
      functionsBold = false;
      functionsItalic = false;   
      
      autoChangeDirectory = true;
    }
   
  }
  
  void cloneInto(Preferences p){
    p.octavePath = octavePath;
    p.octaveParams = octaveParams;
    p.operators = new Color (operators.getRGB());
    p.keywords = new Color (keywords.getRGB());
    p.numbers = new Color (numbers.getRGB());
    p.comments = new Color (comments.getRGB());
    p.strings = new Color (strings.getRGB());
    p.ids = new Color (ids.getRGB());
    p.errors = new Color (errors.getRGB());
    p.functions = new Color (functions.getRGB());
    p.autoSave = autoSave;
    p.editorFont = editorFont;
    p.editorSize = editorSize;  
    p.dividerLocation = dividerLocation;
    p.lastDir = lastDir;
    p.tab = tab;

    p.octaveFont = octaveFont;
    p.octaveSize = octaveSize;
    p.octaveBackColor = new Color (octaveBackColor.getRGB());
    p.octaveForeColor = new Color (octaveForeColor.getRGB());
    p.startCommand = startCommand;
    p.runCommand = runCommand;
    
    p.editorBackColor = new Color (editorBackColor.getRGB());
    p.operatorsBold = operatorsBold;
    p.operatorsItalic = operatorsItalic;
    p.keywordsBold = keywordsBold;
    p.keywordsItalic = keywordsItalic;
    p.numbersBold = numbersBold;
    p.numbersItalic = numbersItalic;
    p.commentsBold = commentsBold;
    p.commentsItalic = commentsItalic;
    p.stringsBold = stringsBold;
    p.stringsItalic = stringsItalic;
    p.identificatorsBold = identificatorsBold;
    p.identificatorsItalic = identificatorsItalic;
    p.errorsBold = errorsBold;
    p.errorsItalic = errorsItalic;
    p.functionsBold = functionsBold;
    p.functionsItalic = functionsItalic;
    
    p.autoChangeDirectory = autoChangeDirectory;
  }
  /**
  * from :
  * http://www.mkyong.com/java/how-to-detect-os-in-java-systemgetpropertyosname/
  *
  * @return
  */
  private static boolean isUnix() {
    String OS = System.getProperty("os.name").toLowerCase();
    return (OS.indexOf("nix") >= 0 || OS.indexOf("nux") >= 0 || OS.indexOf("aix") > 0);
  }    
    
  // Save the properties, path to Octave and all...
  public void saveProperties(/*Properties properties*/) {
    try {
      properties.put("Octave_Path", octavePath);
      properties.put("Octave_Parameters", octaveParams);
      properties.put("Operators_Color", colorToString(operators));
      properties.put("Keywords_Color", colorToString(keywords));
      properties.put("Numbers_Color", colorToString(numbers));
      properties.put("Comments_Color", colorToString(comments));
      properties.put("Strings_Color", colorToString(strings));
      properties.put("Ids_Color", colorToString(ids));
      properties.put("Errors_Color", colorToString(errors));
      properties.put("Functions_Color", colorToString(functions));
      properties.put("Auto_Save", Boolean.toString(autoSave));
      properties.put("Font_Name", editorFont);
      properties.put("Font_Size", editorSize);
      properties.put("Divider_Location", Double.toString(dividerLocation));
      properties.put("Last_Directory", lastDir);
      properties.put("Tab_Spaces", tab);
      properties.put("Octave_Font", octaveFont);
      properties.put("Octave_Size", octaveSize);
      properties.put("Octave_Back_Color", colorToString(octaveBackColor));
      properties.put("Octave_Fore_Color", colorToString(octaveForeColor));
      properties.put("Start_Command", startCommand);
      properties.put("Run_Command", runCommand);
      properties.put("Editor_Back_Color", colorToString(editorBackColor));
      properties.put("Operators_Bold", Boolean.toString(operatorsBold));
      properties.put("Operators_Italic", Boolean.toString(operatorsItalic));
      properties.put("Keywords_Bold", Boolean.toString(keywordsBold));
      properties.put("Keywords_Italic", Boolean.toString(keywordsItalic));      
      properties.put("Numbers_Bold", Boolean.toString(numbersBold));
      properties.put("Numbers_Italic", Boolean.toString(numbersItalic));      
      properties.put("Comments_Bold", Boolean.toString(commentsBold));
      properties.put("Comments_Italic", Boolean.toString(commentsItalic));      
      properties.put("Strings_Bold", Boolean.toString(stringsBold));
      properties.put("Strings_Italic", Boolean.toString(stringsItalic));      
      properties.put("Identificators_Bold", Boolean.toString(identificatorsBold));
      properties.put("Identificators_Italic", Boolean.toString(identificatorsItalic));      
      properties.put("Errors_Bold", Boolean.toString(errorsBold));
      properties.put("Errors_Italic", Boolean.toString(errorsItalic));      
      properties.put("Functions_Bold", Boolean.toString(functionsBold));
      properties.put("Functions_Italic", Boolean.toString(functionsItalic));      
      
      properties.put("Auto_Change_Directory", Boolean.toString(autoChangeDirectory));
      try (FileOutputStream out = new FileOutputStream(JOCTAVE_PROPS)) {
        properties.store(out, getDate());
      }
    } catch (Exception e) {
      System.out.println(e);
    }
  }
  
  /**
   * Load the properties, path to Octave and all...
   */
  public void loadProperties(/*Properties properties*//*, Preferences pref, Preferences defaultPref*/) {
    try {
      Preferences defaultPref = new Preferences(true);
      File temp = new File(JOCTAVE_PROPS);
      if (temp.exists()) { // the file already exists
        properties.load(new FileInputStream(JOCTAVE_PROPS));
        octavePath = properties.getProperty("Octave_Path", defaultPref.octavePath);
        octaveParams = properties.getProperty("Octave_Parameters", defaultPref.octaveParams);
        operators = stringToColor(properties.getProperty("Operators_Color", colorToString(defaultPref.operators)));
        keywords = stringToColor(properties.getProperty("Keywords_Color", colorToString(defaultPref.keywords)));
        numbers = stringToColor(properties.getProperty("Numbers_Color", colorToString(defaultPref.numbers)));
        comments = stringToColor(properties.getProperty("Comments_Color", colorToString(defaultPref.comments)));
        strings = stringToColor(properties.getProperty("Strings_Color", colorToString(defaultPref.strings)));
        ids = stringToColor(properties.getProperty("Ids_Color", colorToString(defaultPref.ids)));
        errors = stringToColor(properties.getProperty("Errors_Color", colorToString(defaultPref.errors)));
        functions = stringToColor(properties.getProperty("Functions_Color", colorToString(defaultPref.functions)));
        autoSave = Boolean.parseBoolean(properties.getProperty("Auto_Save", Boolean.toString(defaultPref.autoSave)));
        editorFont = properties.getProperty("Font_Name", defaultPref.editorFont);
        editorSize = properties.getProperty("Font_Size", defaultPref.editorSize);
        dividerLocation = Double.parseDouble(properties.getProperty("Divider_Location", Double.toString(defaultPref.dividerLocation)));
        lastDir = properties.getProperty("Last_Directory", defaultPref.lastDir);
        tab = properties.getProperty("Tab_Spaces", defaultPref.tab);
        octaveFont = properties.getProperty("Octave_Font", defaultPref.octaveFont);
        octaveSize = properties.getProperty("Octave_Size", defaultPref.octaveSize);
        octaveBackColor = stringToColor(properties.getProperty("Octave_Back_Color", colorToString(defaultPref.octaveBackColor)));
        octaveForeColor = stringToColor(properties.getProperty("Octave_Fore_Color", colorToString(defaultPref.octaveForeColor)));
        startCommand = properties.getProperty("Start_Command", defaultPref.startCommand);
        runCommand = properties.getProperty("Run_Command", defaultPref.runCommand);
        editorBackColor = stringToColor(properties.getProperty("Editor_Back_Color", colorToString(defaultPref.editorBackColor)));
        operatorsBold = Boolean.parseBoolean(properties.getProperty("Operators_Bold", Boolean.toString(defaultPref.operatorsBold)));
        operatorsItalic = Boolean.parseBoolean(properties.getProperty("Operators_Italic", Boolean.toString(defaultPref.operatorsItalic)));
        keywordsBold = Boolean.parseBoolean(properties.getProperty("Keywords_Bold", Boolean.toString(defaultPref.keywordsBold)));
        keywordsItalic = Boolean.parseBoolean(properties.getProperty("Keywords_Italic", Boolean.toString(defaultPref.keywordsItalic)));
        numbersBold = Boolean.parseBoolean(properties.getProperty("Numbers_Bold", Boolean.toString(defaultPref.numbersBold)));
        numbersItalic = Boolean.parseBoolean(properties.getProperty("Numbers_Italic", Boolean.toString(defaultPref.numbersItalic)));
        commentsBold = Boolean.parseBoolean(properties.getProperty("Comments_Bold", Boolean.toString(defaultPref.commentsBold)));
        commentsItalic = Boolean.parseBoolean(properties.getProperty("Comments_Italic", Boolean.toString(defaultPref.commentsItalic)));
        stringsBold = Boolean.parseBoolean(properties.getProperty("Strings_Bold", Boolean.toString(defaultPref.stringsBold)));
        stringsItalic = Boolean.parseBoolean(properties.getProperty("Strings_Italic", Boolean.toString(defaultPref.stringsItalic)));
        identificatorsBold = Boolean.parseBoolean(properties.getProperty("Identificators_Bold", Boolean.toString(defaultPref.identificatorsBold)));
        identificatorsItalic = Boolean.parseBoolean(properties.getProperty("Identificators_Italic", Boolean.toString(defaultPref.identificatorsItalic)));
        errorsBold = Boolean.parseBoolean(properties.getProperty("Errors_Bold", Boolean.toString(defaultPref.errorsBold)));
        errorsItalic= Boolean.parseBoolean(properties.getProperty("Errors_Italic", Boolean.toString(defaultPref.errorsItalic)));
        functionsBold = Boolean.parseBoolean(properties.getProperty("Functions_Bold", Boolean.toString(defaultPref.functionsBold)));
        functionsItalic = Boolean.parseBoolean(properties.getProperty("Functions_Italic", Boolean.toString(defaultPref.functionsItalic)));
        autoChangeDirectory = Boolean.parseBoolean(properties.getProperty("Auto_Change_Directory", Boolean.toString(defaultPref.autoChangeDirectory)));
  
      } else { try (FileOutputStream out = new FileOutputStream(JOCTAVE_PROPS)) {
          properties.setProperty("Octave_Path", defaultPref.octavePath);
          properties.setProperty("Octave_Parameters", defaultPref.octaveParams);
          properties.setProperty("Operators_Color", colorToString(defaultPref.operators));
          properties.setProperty("Keywords_Color", colorToString(defaultPref.keywords));
          properties.setProperty("Numbers_Color", colorToString(defaultPref.numbers));
          properties.setProperty("Comments_Color", colorToString(defaultPref.comments));
          properties.setProperty("Strings_Color", colorToString(defaultPref.strings));
          properties.setProperty("Ids_Color", colorToString(defaultPref.ids));
          properties.setProperty("Errors_Color", colorToString(defaultPref.errors));
          properties.setProperty("Functions_Color", colorToString(defaultPref.functions));
          properties.setProperty("Auto_Save", Boolean.toString(defaultPref.autoSave));
          properties.setProperty("FontName", defaultPref.editorFont);
          properties.setProperty("Font_Size", defaultPref.editorSize);
          properties.setProperty("Divider_Location", Double.toString(defaultPref.dividerLocation));
          properties.setProperty("Last_Directory", defaultPref.lastDir);
          properties.setProperty("Tab_Spaces", defaultPref.tab);
          properties.setProperty("Octave_Font", defaultPref.octaveFont);
          properties.setProperty("Octave_Size", defaultPref.octaveSize);
          properties.setProperty("Octave_Back_Color", colorToString(defaultPref.octaveBackColor));
          properties.setProperty("Octave_Fore_Color", colorToString(defaultPref.octaveForeColor));
          properties.setProperty("Start_Command", defaultPref.startCommand);
          properties.setProperty("Run_Command", defaultPref.runCommand);
          properties.setProperty("Editor_Back_Color", colorToString(defaultPref.editorBackColor));
          properties.setProperty("Operators_Bold", Boolean.toString(defaultPref.operatorsBold));
          properties.setProperty("Operators_Italic", Boolean.toString(defaultPref.operatorsItalic));
          properties.setProperty("Keywords_Bold", Boolean.toString(defaultPref.keywordsBold));
          properties.setProperty("Keywords_Italic", Boolean.toString(defaultPref.keywordsItalic));          
          properties.setProperty("Numbers_Bold", Boolean.toString(defaultPref.numbersBold));
          properties.setProperty("Numbers_Italic", Boolean.toString(defaultPref.numbersItalic));          
          properties.setProperty("Comments_Bold", Boolean.toString(defaultPref.commentsBold));
          properties.setProperty("Comments_Italic", Boolean.toString(defaultPref.commentsItalic));          
          properties.setProperty("Strings_Bold", Boolean.toString(defaultPref.stringsBold));
          properties.setProperty("Strings_Italic", Boolean.toString(defaultPref.stringsItalic));          
          properties.setProperty("Identificators_Bold", Boolean.toString(defaultPref.identificatorsBold));
          properties.setProperty("Identificators_Italic", Boolean.toString(defaultPref.identificatorsItalic));          
          properties.setProperty("Errors_Bold", Boolean.toString(defaultPref.errorsBold));
          properties.setProperty("Errors_Italic", Boolean.toString(defaultPref.errorsItalic));          
          properties.setProperty("Functions_Bold", Boolean.toString(defaultPref.functionsBold));
          properties.setProperty("Functions_Italic", Boolean.toString(defaultPref.functionsItalic));          
          
          properties.setProperty("Auto_Change_Directory", Boolean.toString(defaultPref.autoChangeDirectory));
          defaultPref.cloneInto(this);
          properties.store(out, getDate());
        }
      }
    } catch (IOException | NumberFormatException e) {
      System.out.println(e);
    }
  }    
  
  
  
  
  private String colorToString(Color color) {
    return Integer.toString(color.getRGB());
  }

  private Color stringToColor(String str) {
    return new Color(Integer.parseInt(str));
  }
  private String getDate()  {
    Date date = new Date();
    DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    return dateFormat.format(date);    
  }  
} 
