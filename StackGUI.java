package src;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StackGUI extends JFrame implements ActionListener {

    private StackLogic stack;
    private JTextField inputField;
    private JPanel stackPanel;   // To visually display the stack
    private JButton pushBtn, popBtn, peekBtn, displayBtn;
    private JTextArea outputArea;

    public StackGUI() {
        stack = new StackLogic(10);

        setTitle("Stack Simulation - Java + DS Project");
        setSize(450, 550);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lbl = new JLabel("Enter value:");
        lbl.setBounds(20, 20, 100, 25);
        add(lbl);

        inputField = new JTextField();
        inputField.setBounds(120, 20, 120, 25);
        add(inputField);

        pushBtn = new JButton("Push");
        popBtn = new JButton("Pop");
        peekBtn = new JButton("Peek");
        displayBtn = new JButton("Display");

        pushBtn.setBounds(20, 60, 90, 30);
        popBtn.setBounds(120, 60, 90, 30);
        peekBtn.setBounds(220, 60, 90, 30);
        displayBtn.setBounds(320, 60, 90, 30);

        add(pushBtn);
        add(popBtn);
        add(peekBtn);
        add(displayBtn);

        // Output area for push/pop/peek messages
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        outputArea.setBounds(20, 110, 390, 60);
        add(outputArea);

        // Panel where stack items will be shown visually
        stackPanel = new JPanel();
        stackPanel.setLayout(new BoxLayout(stackPanel, BoxLayout.Y_AXIS));
        stackPanel.setBounds(20, 190, 390, 300);
        stackPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(stackPanel);

        // Button actions
        pushBtn.addActionListener(this);
        popBtn.addActionListener(this);
        peekBtn.addActionListener(this);
        displayBtn.addActionListener(this);

        setVisible(true);
    }

    // Method to refresh the visual stack panel
    private void updateStackView() {
        stackPanel.removeAll();

        String[] items = stack.display().split("\n");

        if (items[0].equals("Stack is empty!")) {
            JLabel emptyLabel = new JLabel("Stack is empty!");
            emptyLabel.setFont(new Font("Arial", Font.BOLD, 16));
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            stackPanel.add(emptyLabel);
        } else {
            for (String item : items) {
                if (item.equals("Stack Elements:")) continue;

                JPanel box = new JPanel();
                box.setBackground(new Color(46, 204, 113)); // green
                box.setPreferredSize(new Dimension(350, 40));
                box.setMaximumSize(new Dimension(350, 40));
                box.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

                JLabel text = new JLabel(item, SwingConstants.CENTER);
                text.setForeground(Color.WHITE);
                text.setFont(new Font("Arial", Font.BOLD, 16));

                box.setLayout(new BorderLayout());
                box.add(text, BorderLayout.CENTER);

                stackPanel.add(Box.createVerticalStrut(10));
                stackPanel.add(box);
            }
        }

        stackPanel.revalidate();
        stackPanel.repaint();
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == pushBtn) {
            try {
                int value = Integer.parseInt(inputField.getText());
                boolean ok = stack.push(value);

                if (ok) outputArea.setText("Pushed: " + value);
                else outputArea.setText("Stack Overflow!");
            } catch (Exception ex) {
                outputArea.setText("Enter a valid number!");
            }
        }

        if (e.getSource() == popBtn) {
            Integer val = stack.pop();
            if (val == null) outputArea.setText("Stack Underflow!");
            else outputArea.setText("Popped: " + val);
        }

        if (e.getSource() == peekBtn) {
            Integer val = stack.peek();
            if (val == null) outputArea.setText("Stack is empty!");
            else outputArea.setText("Top element: " + val);
        }

        if (e.getSource() == displayBtn) {
            updateStackView();
        }
    }

    public static void main(String[] args) {
        new StackGUI();
    }
}
