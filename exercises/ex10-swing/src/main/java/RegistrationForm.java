import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window. The two labelled text fields
 * are stacked vertically, with the "Submit" and "Cancel" buttons centred in a
 * row beneath them.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form panel with aligned label and input columns.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JTextField firstName = new JTextField(12);
    JTextField lastName = new JTextField(12);
    JLabel firstNameLabel = new JLabel("First name:");
    JLabel lastNameLabel = new JLabel("Last name:");
    firstNameLabel.setLabelFor(firstName);
    lastNameLabel.setLabelFor(lastName);

    JPanel labels = new JPanel(new GridLayout(2, 1, 0, 5));
    labels.add(firstNameLabel);
    labels.add(lastNameLabel);

    JPanel inputs = new JPanel(new GridLayout(2, 1, 0, 5));
    inputs.add(firstName);
    inputs.add(lastName);

    JPanel fields = new JPanel(new BorderLayout(8, 0));
    fields.add(labels, BorderLayout.WEST);
    fields.add(inputs, BorderLayout.CENTER);

    JPanel buttons = new JPanel(new FlowLayout());
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));

    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
    panel.add(fields, BorderLayout.CENTER);
    panel.add(buttons, BorderLayout.SOUTH);
    return panel;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
