import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class JanelaRestaurante {

    public void criarJanela() {
        JFrame canvas = new JFrame();
        JButton btnEntrada = new JButton();
        JButton btnCarne = new JButton();
        JButton btnPeixe = new JButton();
        JButton btnBebidas = new JButton();
        JButton btnSobremesa = new JButton();
        JButton btnSair = new JButton();
        JLabel mensagem = new JLabel();
        JTextField nome = new JTextField();
        JTextField age = new JTextField();
        JButton btnValidar = new JButton();
        JLabel nameLabel = new JLabel();
        JLabel agelabel = new JLabel();
        JFrame canvasEntrada = new JFrame();
        
        canvas.setSize(600 , 600);
        canvas.setTitle("Restaurante Java");
        canvas.setLocationRelativeTo(null);
        canvas.setResizable(false);
        canvas.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        canvas.setVisible(true);
        canvas.setLayout(null);

        canvas.add(mensagem);
        mensagem.setText("Bem vindo ao restaurante");
        mensagem.setBounds(210, 80, 200, 200);

        canvas.add(nameLabel);
        nameLabel.setText("Whats ur name");
        nameLabel.setBounds(243, 30, 200, 20);

        canvas.add(agelabel);
        agelabel.setText("Whats ur age");
        agelabel.setBounds(250, 68, 200, 20);

        canvas.add(nome);
        nome.setBounds(190, 50, 200, 20);
        nome.getText();

        canvas.add(age);
        age.setBounds(190, 90, 200, 20);

        canvas.add(btnValidar);
        btnValidar.setText("Validar");
        btnValidar.setBounds(213, 120, 150, 30);
        btnValidar.setBackground(Color.pink);
        btnValidar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                String nomeText = nome.getText().trim();
                if (nomeText.isEmpty()) {
                    mensagem.setText("Write a name first u fucking nigger");
                    return;
                }
                try{
                    int ageint = Integer.parseInt(age.getText().trim());
                    
                    if(ageint < 0 || ageint > 120 ) {
                        mensagem.setText("Invalid age my nigga");
                        return;
                    }
                    mensagem.setText("Bem vindo ao Restaurante " + nomeText);
                    
                    btnEntrada.setEnabled(true);
                    btnCarne.setEnabled(true);
                    btnPeixe.setEnabled(true);
                    btnSobremesa.setEnabled(true);
                    if (ageint <= 18) {
                        btnBebidas.setVisible(false);
                       }else{
                           btnBebidas.setVisible(true);   
                       }
                    } catch(NumberFormatException e) {
                        mensagem.setText("No bumass decimals u fuckass nigger");
                    }
            }
        });
        canvas.add(btnEntrada);
        btnEntrada.setText("Entradas");
        btnEntrada.setBounds(213, 200, 150, 30);
        btnEntrada.setBackground(Color.pink);
        btnEntrada.setEnabled(false);

        canvasEntrada.setSize(500 , 400);
        canvasEntrada.setTitle("Entradas");
        canvasEntrada.setLayout(null);
        canvasEntrada.setLocationRelativeTo(null);
        canvasEntrada.setResizable(false);
        canvasEntrada.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JButton entr1 = new JButton();
        JButton entr2 = new JButton();
        JButton vltr = new JButton();

        canvasEntrada.add(entr1);
        canvasEntrada.add(entr2);
        canvasEntrada.add(vltr);

        btnEntrada.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                canvasEntrada.setVisible(true);
            }
        });

        canvas.add(btnCarne);
        btnCarne.setText("Pratos de Carne");
        btnCarne.setBounds(213, 240, 150, 30);
        btnCarne.setBackground(Color.pink);
        btnCarne.setEnabled(false);

        canvas.add(btnPeixe);
        btnPeixe.setText("Pratos de Peixe");
        btnPeixe.setBounds(213, 280, 150, 30);
        btnPeixe.setBackground(Color.pink);
        btnPeixe.setEnabled(false);

        canvas.add(btnSobremesa);
        btnSobremesa.setText("Sobremesas");
        btnSobremesa.setBounds(213, 320, 150, 30);
        btnSobremesa.setBackground(Color.pink);
        btnSobremesa.setEnabled(false);

        canvas.add(btnBebidas);
        btnBebidas.setText("Bebidas");
        btnBebidas.setBounds(213, 360, 150, 30);
        btnBebidas.setVisible(false);
        btnBebidas.setBackground(Color.pink);

        canvas.add(btnSair);
        btnSair.setText("Sair");
        btnSair.setBounds(213, 400, 150, 30);
        btnSair.setBackground(Color.pink);
        btnSair.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent event) {
             canvas.dispose();
           } 
        });
}}