package jcolortextpane;

import java.util.EventObject;

/**
 *
 * @author marchand, 5 mars 2013, 09:41:30
 */
public class CaretMovedEvent extends EventObject{
  private final int caretLine;
  private final int caretColumn;

  public CaretMovedEvent(Object source, int caretLine, int caretColumn) {
    super(source);
    this.caretLine = caretLine;
    this.caretColumn = caretColumn;
  }

  public int getCaretColumn() {
    return caretColumn;
  }

  public int getCaretLine() {
    return caretLine;
  }
  
}
