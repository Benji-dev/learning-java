// Displays a frame containing a single "Close window"
// button. The frame can be closed by pressing the button.

import java.awt.*;
import java.awt.event.*;

// Driver class
public class ButtonTest2 {
  public static void main(String[] args) {
    Frame f = new ButtonTestFrame("Button Test");
    f.setSize(150, 100);
    f.setVisible(true);
  }
}
// Frame class
class ButtonTestFrame extends Frame {
  public ButtonTestFrame(String title) {
    super(title);
    setLayout(new FlowLayout());
    Button b = new Button("Close window");
    add(b);
    b.addActionListener(new ButtonListener());
  }
}

// Listener for button
class ButtonListener implements ActionListener {
  public void actionPerformed(ActionEvent evt) {
    System.exit(0);
  }
}