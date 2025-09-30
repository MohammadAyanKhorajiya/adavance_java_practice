import java.awt.*;
import java.awt.event.*;

public class p8 extends Frame implements ActionListener {
    Button b;

    p8() {
        super("Jishan Maraviya");
        setSize(500, 500);
        setLayout(new FlowLayout());

        b = new Button("Change BG");
        b.setBackground(Color.RED);
        add(b);
        b.addActionListener(this);

        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent a) {
        Color current = b.getBackground();
        if (current.equals(Color.RED)) {
            b.setBackground(Color.GREEN);
        } else if (current.equals(Color.GREEN)) {
            b.setBackground(Color.BLUE);
        } else {
            b.setBackground(Color.RED);
        }
    }

    public static void main(String[] args) {
        new p8();
    }
}
