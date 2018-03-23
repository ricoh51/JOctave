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

import java.util.ArrayList;
import jcolortextpane.ILexer;
import jcolortextpane.StyledToken;

/**
 *
 * @author marchand
 */
public class OctaveLexer implements ILexer{

  @Override
  public ArrayList<StyledToken> lex(String str) {
    ArrayList<StyledToken> tokens = new ArrayList<>();
    try {
      JFlexOctave lex = new JFlexOctave(new java.io.StringReader(str), tokens);
			lex.yylex();
    } catch (Exception e) {
      System.err.println(e.getMessage());
    }
    return tokens;
  }
  
}
