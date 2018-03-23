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


/* --------------------------Usercode Section------------------------ */

package joctave2;

import java.util.List;
import javax.swing.text.Style;
import javax.swing.text.StyleContext;
import jcolortextpane.StyledToken;

%%

/* -----------------Options and Declarations Section----------------- */

%class JFlexOctave
%public

%line
%column

%unicode

%eofclose

%ctorarg List<StyledToken> list
%integer 

%{
  public static final StyleContext sc = new StyleContext();
  public static final Style TYPE1 = sc.addStyle("type1", null);
  public static final Style TYPE2 = sc.addStyle("type2", null);
  public static final Style TYPE3 = sc.addStyle("type3", null);
  public static final Style TYPE4 = sc.addStyle("type4", null);
  public static final Style TYPE5 = sc.addStyle("type5", null);
  public static final Style TYPE6 = sc.addStyle("type6", null);
  public static final Style TYPE7 = sc.addStyle("type7", null);  
  public static final Style TYPE8 = sc.addStyle("type8", null);
  public static final Style TYPE9 = sc.addStyle("type9", null);  
  public static final Style TYPE10 = sc.addStyle("type10", null); 
  StringBuffer string = new StringBuffer();
  List liste;
  int offset = 0;

  private void add(Style style, String str){
    liste.add(new StyledToken(style, offset, str));
    offset += str.length();
  }


%}

%init{
  liste = list;
%init}

LineTerminator = \r|\n|\r\n

Blanc     = {LineTerminator} | [ \t\f]

/* Les nombres réels */
Cas1    = [0-9]+ \. [0-9]*
Cas2    = \. [0-9]+
Cas3    = [0-9]+
Exposant = [eE] [+-]? [0-9]+
Reel = ({Cas1}|{Cas2}|{Cas3}) {Exposant}?
id = [:jletter:][:jletterdigit:]*

InputCharacter = [^\r\n]
Comment1 = "#" {InputCharacter}* {LineTerminator}
Comment2 = "%" {InputCharacter}* {LineTerminator}
//Comment3 = "#{" {InputCharacter}* ~"}#"
Comment3 = "#{" ~"}#"
Comment4 = "%{" ~"}%"
Comment = {Comment1} | {Comment2} | {Comment3} | {Comment4}

//String = "\"" [^\"] ~"\""
//String = "\"" {^LineTerminator} ~"\""

%state STRING

%%
/* ------------------------Lexical Rules Section---------------------- */


<YYINITIAL> {
  
  "+"  |
  "."  |
  "-"  |
  "*"  |
  "/"  |
  "\\" |
  "^"  |
  "'"  |
  "<"  |
  "="  |
  ">"  |
  "!"  |
  "~"  |
  "&"  |
  "|"  |
  ":"  |
  "("  |
  ")"  |
  "["  |
  "]"  |
  ","  |
  ";"  { add(TYPE1, yytext()); } // Operators

  "__FILE__"                |
  "__LINE__"                |
  "break"                   |
  "case"                    |
  "catch"                   |
  "classdef"                |
  "continue"                |
  "do"                      |
  "else"                    |
  "elseif"                  |
  "end"                     |
  "end_try_catch"           |
  "end_unwind_protect"      |
  "endclassdef"             |
  "endenumeration"          |
  "endevents"               |
  "endfor"                  |
  "endfunction"             |
  "endif"                   |
  "endmethods"              |
  "endparfor"               |
  "endproperties"           |
  "endswitch"               |
  "endwhile"                |
  "enumeration"             |
  "events"                  |
  "for"                     |
  "function"                |
  "get"                     |
  "global"                  |
  "if"                      |
  "methods"                 |
  "otherwise"               |
  "parfor"                  |
  "persistent"              |
  "properties"              |
  "return"                  |
  "set"                     |
  "static"                  |
  "switch"                  |
  "try"                     |
  "until"                   |
  "unwind_protect"          |
  "unwind_protect_cleanup"  |
  "while"                   { add(TYPE2, yytext()); } // Keywords

  {Reel}                    { add(TYPE3, yytext()); } // Numbers
  {id}                      { add(TYPE4, yytext());} // Identificators

  {Comment}                 { add(TYPE5, yytext());} // Comments
  \"                        { string.setLength(0); 
                              string.append(yytext());
                              yybegin(STRING); 
                            }
  //{String}                { add(TYPE6, yytext());} // Strings
  {Blanc}                   { offset++; }

}

<STRING> {
  \"                        { yybegin(YYINITIAL); 
                              string.append(yytext());
                              add(TYPE6, string.toString());
                            }
  [^\n\r\"\\]+              { string.append( yytext() ); }
  \\t                       { string.append('\t'); }
  \\n                       { string.append('\n'); }

  \\r                       { string.append('\r'); }
  \\\"                      { string.append('\"'); }
  \\                        { string.append('\\'); }
}

[^]                         { add(TYPE7, yytext()); // Errors
}
