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

import javax.swing.text.Style;

/**
 * The tokens recognized by the lexer.
 * @author marchand
 */
  public class StyledToken{
    private int offset;
    private int length;
    private Style style;
    /** the string is unused at this time */
    private String str;

    public StyledToken(Style style, int offset, String str ){
      this.offset = offset;
      this.length = str.length();
      this.style = style;
      this.str = str;
    }

    public int getLength() {
      return length;
    }

    public Style getStyle() {
      return style;
    }

    public int getOffset() {
      return offset;
    }

    public String getStr() {
      return str;
    }

    
  }
