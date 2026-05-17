import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel;
    private JTabbedPane tabbedPane1;
    private JSpinner spNumStack;
    private JTextField txtPeso;
    private JComboBox cbOrigen;
    private JComboBox cbDestino;
    private JTextField txtReceptor;
    private JButton REGISTRARPAQUETEButton;
    private JSpinner spiNumero;
    private JButton btnNumero;
    private JButton listarTodosButton;
    private JTextArea txtlistar;
    Agencia norte = new Agencia();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public Ventana() {
        REGISTRARPAQUETEButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int track=Integer.parseInt(spNumStack.getValue().toString());
                float peso=Float.parseFloat(txtPeso.getText());
                String origen=cbOrigen.getSelectedItem().toString();
                String destino=cbDestino.getSelectedItem().toString();
                String receptor = txtReceptor.getText().toString();
                Paquete p = new Paquete(track, peso, origen, destino, receptor);
                if (norte.agregar(p) == false){
                    JOptionPane.showMessageDialog(null,"Revise el numero de track unico y ordenado");
                }else {
                    JOptionPane.showMessageDialog(null, "Paquete registrado");
                }
            }
        });


        btnNumero.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numero = Integer.parseInt(spiNumero.getValue().toString());
                int indice = norte.buscarBinario(numero);
                if (indice != -1){
                    txtlistar.setText(norte.getValor(indice).toString());
                    JOptionPane.showMessageDialog(null, "Numero encontrado");
                }else{
                    JOptionPane.showMessageDialog(null, "No existe");
                }
            }
        });
        listarTodosButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtlistar.setText(norte.listar());
            }
        });
    }
}
