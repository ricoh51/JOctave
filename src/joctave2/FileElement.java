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

import javax.swing.JScrollPane;
import jcolortextpane.JColorTextPane;
import jcolortextpane.TextLineNumber;

public class FileElement {
  private String dir;
  private String name;
  private boolean modified;
  /** No directory for this file */
  private boolean nameAvailable;
  private final JColorTextPane textPane;
  private final JScrollPane jsp;
  private final TextLineNumber tln;
  
  
  public FileElement (String dir,String name,boolean modified,
          boolean nameAvailable, JColorTextPane textPane, JScrollPane jsp,
          TextLineNumber tln){
    this.dir = dir;
    this.name = name;
    this.modified = modified;
    this.nameAvailable = nameAvailable;
    this.textPane = textPane;
    this.jsp = jsp;
    this.tln = tln;
  }

  public TextLineNumber getTln() {
    return tln;
  }

  public JScrollPane getJsp() {
    return jsp;
  }
  
  public void setDir (String str){
    dir = str;
  }
  public void setName (String str){
    name = str;
  }  
  public void setModified (boolean flag){
    modified = flag;
  }
  public String getDir (){
    return dir;
  }
  public String getName (){
    return name;
  }  
  public boolean isModified (){
    return modified;
  }
  public JColorTextPane getTextPane (){
    return textPane;
  }

  public boolean isNameAvailable() {
    return nameAvailable;
  }

  public void setNameAvailable(boolean nameAvailable) {
    this.nameAvailable = nameAvailable;
  }
  
}
