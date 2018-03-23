/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package jcolortextpane;

import java.util.ArrayList;

/**
 *
 * @author marchand
 */
public interface ILexer {
   public ArrayList<StyledToken> lex(String str);
}
