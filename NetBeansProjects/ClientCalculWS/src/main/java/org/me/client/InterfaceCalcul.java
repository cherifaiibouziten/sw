package org.me.client;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import org.me.client.ws.CalculWS;
import org.me.client.ws.CalculWS_Service;

/** TP4 : interface graphique qui appelle le service web. */
public class InterfaceCalcul extends JFrame {

    private interface Operation {
        int appliquer(CalculWS port, int a, int b);
    }

    private final JTextField champA = new JTextField("2");
    private final JTextField champB = new JTextField("3");
    private final JLabel resultat = new JLabel("-");

    public InterfaceCalcul() {
        super("Client CalculWS");
        JPanel panneau = new JPanel(new GridLayout(0, 2, 8, 8));
        panneau.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        panneau.add(new JLabel("a (entier) :"));
        panneau.add(champA);
        panneau.add(new JLabel("b (entier) :"));
        panneau.add(champB);

        JButton additionner = new JButton("Addition");
        additionner.addActionListener(e -> appeler((p, a, b) -> p.addition(a, b)));
        JButton soustraire = new JButton("Soustraction");
        soustraire.addActionListener(e -> appeler((p, a, b) -> p.soustraction(a, b)));
        panneau.add(additionner);
        panneau.add(soustraire);

        panneau.add(new JLabel("Résultat :"));
        panneau.add(resultat);

        setContentPane(panneau);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void appeler(Operation operation) {
        try {
            int a = Integer.parseInt(champA.getText().trim());
            int b = Integer.parseInt(champB.getText().trim());
            CalculWS port = new CalculWS_Service().getCalculWSPort();
            resultat.setText(String.valueOf(operation.appliquer(port, a, b)));
        } catch (NumberFormatException ex) {
            resultat.setText("Saisir deux entiers");
        } catch (javax.xml.ws.WebServiceException ex) {
            resultat.setText("Service inaccessible");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfaceCalcul().setVisible(true));
    }
}
