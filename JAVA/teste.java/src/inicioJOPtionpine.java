import javax.swing.JOptionPane;

public class inicioJOPtionpine {
    public static void main(String[] args) {
        String nome = JOptionPane.showInputDialog("Digite seu nome:");
        JOptionPane.showMessageDialog(null, "Olá, " + nome + "!");
    }
}
