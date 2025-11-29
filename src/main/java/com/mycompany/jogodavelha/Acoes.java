package com.mycompany.jogodavelha;

import javax.swing.JButton;
import javax.swing.JLabel;

public class Acoes {

    private Game jogo;

    private JLabel L1, L2;
    private JButton B1, B2, B3, B4, B5, B6, B7, B8, B9;
    private boolean vez = true;

    public void init() {
        jogo = new Game();
        jogo.setVisible(true);

        B1 = jogo.getjButton1();
        B2 = jogo.getjButton2();
        B3 = jogo.getjButton3();
        B4 = jogo.getjButton4();
        B5 = jogo.getjButton5();
        B6 = jogo.getjButton6();
        B7 = jogo.getjButton7();
        B8 = jogo.getjButton8();
        B9 = jogo.getjButton9();

        L1 = jogo.getjLabel3();
        L2 = jogo.getjLabel4();

        play();
    }

    public String verificar() {
        String d = diagonal();
        String v = vertical();
        String h = horizontal();

        if (!d.isEmpty())
            return d;
        if (!v.isEmpty())
            return v;
        if (!h.isEmpty())
            return h;
        return "";
    }

    private String vertical() {
        if (B1.getText().equals("X") && B4.getText().equals("X") && B7.getText().equals("X"))
            return "X";
        if (B2.getText().equals("X") && B5.getText().equals("X") && B8.getText().equals("X"))
            return "X";
        if (B3.getText().equals("X") && B6.getText().equals("X") && B9.getText().equals("X"))
            return "X";

        if (B1.getText().equals("O") && B4.getText().equals("O") && B7.getText().equals("O"))
            return "O";
        if (B2.getText().equals("O") && B5.getText().equals("O") && B8.getText().equals("O"))
            return "O";
        if (B3.getText().equals("O") && B6.getText().equals("O") && B9.getText().equals("O"))
            return "O";
        return "";
    }

    private String horizontal() {
        if (B1.getText().equals("X") && B2.getText().equals("X") && B3.getText().equals("X"))
            return "X";
        if (B4.getText().equals("X") && B5.getText().equals("X") && B6.getText().equals("X"))
            return "X";
        if (B7.getText().equals("X") && B8.getText().equals("X") && B9.getText().equals("X"))
            return "X";

        if (B1.getText().equals("O") && B2.getText().equals("O") && B3.getText().equals("O"))
            return "O";
        if (B4.getText().equals("O") && B5.getText().equals("O") && B6.getText().equals("O"))
            return "O";
        if (B7.getText().equals("O") && B8.getText().equals("O") && B9.getText().equals("O"))
            return "O";
        return "";
    }

    private String diagonal() {
        if (B1.getText().equals("X") && B5.getText().equals("X") && B9.getText().equals("X"))
            return "X";
        if (B1.getText().equals("O") && B5.getText().equals("O") && B9.getText().equals("O"))
            return "O";
        if (B3.getText().equals("X") && B5.getText().equals("X") && B7.getText().equals("X"))
            return "X";
        if (B3.getText().equals("O") && B5.getText().equals("O") && B7.getText().equals("O"))
            return "O";
        return "";
    }

    public String jogar() {
        if (vez) {
            vez = false;
            return "X";
        } else {
            vez = true;
            return "O";
        }
    }

    public void play() {
        while (true) {
            if (empate()) {
                reset();
            }
            if (verificar().equals("X")) {
                int pontos = Integer.parseInt(L1.getText());
                pontos++;
                L1.setText(String.valueOf(pontos));
                reset();
            }
            if (verificar().equals("O")) {
                int pontos1 = Integer.parseInt(L2.getText());
                pontos1++;
                L2.setText(String.valueOf(pontos1));
                reset();
            }
        }
    }

    public void reset() {
        B1.setText("");
        B2.setText("");
        B3.setText("");
        B4.setText("");
        B5.setText("");
        B6.setText("");
        B7.setText("");
        B8.setText("");
        B9.setText("");

        vez = true;
    }

    public boolean empate() {
        JButton[] btn = { B1, B2, B3, B4, B5, B6, B7, B8, B9 };
        for (JButton jButton : btn) {
            if (jButton.getText().isEmpty()) {
                return false;
            }
        }
        return true;
    }
}