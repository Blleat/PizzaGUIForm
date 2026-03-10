import javax.swing.JFrame;

public class PizzaGUIRunner {
    public static void main(String[] args) {
        PizzaGUIFrame frame = new PizzaGUIFrame();
        frame.setTitle("Pizza Order Form");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setSize(650, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}