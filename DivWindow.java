import java.awt.*;
import java.awt.event.*;

public class DivWindow extends Frame implements ActionListener {

    String keymsg = "This is a test of an AWT program with Text Field and Button.";
    String mousemsg = "";
    int mouseX = 30, mouseY = 30;

    Button divide;
    TextField ta1, ta2;

    public DivWindow() {
        addKeyListener(new MyKeyAdapter(this));
        addMouseListener(new MyMouseAdapter(this));
        addWindowListener(new MyWindowAdapter());

        ta1 = new TextField("");
        ta1.setBounds(10, 50, 40, 20);

        ta2 = new TextField("");
        ta2.setBounds(55, 50, 40, 20);
        divide = new Button("/");
        divide.setBounds(100, 50, 40, 20);
        setLayout(null);
        add(ta1);
        add(ta2);
        add(divide);

        divide.addActionListener(this);
    }

    public void paint(Graphics g) {
        g.drawString(keymsg, 10, 40);
        g.drawString(mousemsg, mouseX, mouseY);
    }

    public void actionPerformed(ActionEvent ae) {
        String str = ae.getActionCommand();

        try {
            if (str.equals("/")) {
                int o1 = Integer.parseInt(ta1.getText());
                int o2 = Integer.parseInt(ta2.getText());

                keymsg = "Result : " + (o1 / o2);
            }
        } catch (Exception e) {
            keymsg = "Exception : " + e.getMessage();
        }
        repaint();
    }

    public static void main(String args[]) {

        DivWindow divwin = new DivWindow();
        divwin.setSize(new Dimension(400, 100));
        divwin.setTitle("An AWT-Based Application");
        divwin.setVisible(true);
    }
}

class MyKeyAdapter extends KeyAdapter {

    DivWindow divWindow;

    public MyKeyAdapter(DivWindow divWindow) {
        this.divWindow = divWindow;
    }

    public void keyTyped(KeyEvent ke) {
        divWindow.repaint();
    }
}

class MyMouseAdapter extends MouseAdapter {

    DivWindow divWindow;

    public MyMouseAdapter(DivWindow divWindow) {
        this.divWindow = divWindow;
    }

    public void mousePressed(MouseEvent me) {
        divWindow.mouseX = me.getX();
        divWindow.mouseY = me.getY();
        divWindow.mousemsg = "Mouse Down at " + divWindow.mouseX + ", " + divWindow.mouseY;
        divWindow.repaint();
    }
}

class MyWindowAdapter extends WindowAdapter {

    public void windowClosing(WindowEvent we) {
        System.exit(0);
    }
}
