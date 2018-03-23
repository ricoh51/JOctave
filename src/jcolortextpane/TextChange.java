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
package jcolortextpane;

/**
 * Un changement dans le texte du JLexiconPane, destiné à être 
 * rétabli ou annulé par undo ou redo
 * @author marchand, 2 mars 2013, 10:08:30
 */
public class TextChange {
  private String text;
  private int offset, length;
  private boolean added;
  
  public TextChange(String text, int offset, int length, boolean added){
    this.text = text;
    this.offset = offset;
    this.length = length;
    this.added = added;
  }

  /** 
   * 
   * @return la longueur du texte
   */
  public int getLength() {
    return length;
  }

  /**
   * 
   * @return l'offset du texte
   */
  public int getOffset() {
    return offset;
  }

  /**
   * 
   * @return le texte
   */
  public String getText() {
    return text;
  }

  public boolean isAdded() {
    return added;
  }
  
  
}
