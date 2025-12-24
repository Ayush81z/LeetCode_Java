import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String a = JOptionPane.showInputDialog("?");
        JOptionPane.showMessageDialog(null, "You replied: " + a);
    }
}

