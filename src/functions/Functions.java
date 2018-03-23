package functions;

import java.io.*;
import javax.swing.JOptionPane;

/**
 * Classe qui crée un morceau du lexer. Elle ouvre le
 * fichier "octave_functions/functions_list.temp" (précédemment créé 
 * avec la page html du site gnu octave) et crée le fichier
 * "octave_functions/good_functions_list.temp" que l'on peut ensuite
 * coller dans le lexer
 * @author marchand, 27 févr. 2013, 11:17:53
 */
public class Functions {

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
      JOptionPane.showMessageDialog(null, new String[]{
                "Unable to open file", fileName,},
              "File Open Error", JOptionPane.ERROR_MESSAGE);
      return null;
    }
    return str2;
  }  
  private void saveFile(String str, String fileName){
    try {
      OutputStream os = new BufferedOutputStream(new FileOutputStream(fileName));
      try (Writer w = new OutputStreamWriter(os)) {
        w.write(str);
      }
    } catch (IOException e) {
      JOptionPane.showMessageDialog(null, new String[]{
                "Unable to save file", fileName,},
              "File Save Error", JOptionPane.ERROR_MESSAGE);
    }    
  }  
  private String transformList(String list){
    String good = "";
    // split all \n
    String[] str = list.split("\n");
    String[] str2;
    String s;
    for (int i = 0; i < str.length; i++){
      str2 = str[i].split(":");
      s = str2[0].trim();
      if (i < str.length - 1){
        good = good + "  \"" + s +"\" |" + "\n";
      } else {
        good = good + "  \"" + s +"\" { add(TYPE8, yytext()); }" + "\n";
      }
    }
    
    return good;
  }
  
  public static void main(String args[]) {
    Functions f = new Functions();
    String str = f.open("octave_functions/functions_list.temp");
    String str2 = f.transformList(str);
    f.saveFile(str2, "octave_functions/good_functions_list.temp");
    System.out.println(str);
  }  
  
}
