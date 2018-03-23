package jcolortextpane;

import java.util.EventListener;

/**
 *
 * @author marchand, 2 mars 2013, 21:48:47
 */
public interface ColorTextPaneListener extends EventListener {
  public void textChanged(TextChangedEvent event);
  public void caretMoved(CaretMovedEvent event);
}
