import java.awt.*;
import java.awt.event.*;

public class p10 extends Frame implements ActionListener {
    MenuBar mb;
    Menu menu;
    MenuItem m1, m2, m3;
    Label l;

    p10() {
        super("Jishan Maraviya");
        setSize(400, 400);
        setLayout(new FlowLayout());

        l = new Label("Select an option from the menu");
        add(l);

        mb = new MenuBar();
        setMenuBar(mb);

        menu = new Menu("File");
        mb.add(menu);

        m1 = new MenuItem("New");
        m2 = new MenuItem("Open");
        m3 = new MenuItem("Save");

        menu.add(m1);
        menu.add(m2);
        menu.add(m3);

        m1.addActionListener(this);
        m2.addActionListener(this);
        m3.addActionListener(this);

        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        l.setText(command + " selected");
    }

    public static void main(String[] args) {
        new p10();
    }
}
