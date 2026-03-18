package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {
    JLabel label1,label2,label3;

    JTextField textField;

    JPasswordField passwordField;

    JButton button1,button2,button3;


    Login(){
        super("Bank Management System");  // this should be in top of the all below code,tittle of the frame

        //BACKGROUND
        ImageIcon i1c =new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image i2c =i1c.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon i3c=new ImageIcon(i2c);
        JLabel imageC =new JLabel(i3c);     // bg should be added first
        imageC.setBounds(0,0,850,480);
        add(imageC);

        // IMAGE1
        ImageIcon i1a =new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2a =i1a.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3a=new ImageIcon(i2a);
        JLabel imageA =new JLabel(i3a);    //image is added in bg
        imageA.setBounds(350,10,100,100);
        imageC.add(imageA);

        //IMAGE2
        ImageIcon i1b =new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image i2b =i1b.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3b=new ImageIcon(i2b);
        JLabel imageB =new JLabel(i3b);      //image is added in bg
        imageB.setBounds(630,350,100,100);
        imageC.add(imageB);

        //TEXT1
        label1 =new JLabel("Welcome to ATM");   // JLabel main work is to write Text on our frame
        label1.setBounds(230,125,450,40);
        label1.setForeground(Color.WHITE);      // add colour in font
        label1.setFont(new Font("Avantgrade",Font.BOLD,38)); // change font size,design
        imageC.add(label1);

        //TEXT2
        label2=new JLabel("Card No: ");
        label2.setFont(new Font("Ralway",Font.BOLD,28));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150,190,375,30);
        imageC.add(label2);

        //input
        textField= new JTextField(15);
        textField.setBounds(325,190,230,30);
        textField.setFont(new Font("Arial",Font.BOLD,14));
        imageC.add(textField);

        //TEXT3
        label3=new JLabel("PIN: ");
        label3.setFont(new Font("Ralway",Font.BOLD,28));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150,250,375,30);
        imageC.add(label3);

        //input password
        passwordField =new JPasswordField(15);
        passwordField.setBounds(325,250,230,30);
        passwordField.setFont(new Font("Arial",Font.BOLD,14));
        imageC.add(passwordField);

        button1=new JButton("SIGN IN");
        button1.setFont(new Font("Arial",Font.BOLD,14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setOpaque(true);              //this one paint its own background
        button1.setBorderPainted(false);      //Don’t draw the default border around the button
        button1.setFocusPainted(false);       //Removes the focus indicator
        button1.setBounds(300,300,100,30);
        button1.addActionListener(this);
        imageC.add(button1);


        button2=new JButton("CLEAbR");
        button2.setFont(new Font("Arial",Font.BOLD,14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setOpaque(true);              //this one paint its own background
        button2.setBorderPainted(false);      //Don’t draw the default border around the button
        button2.setFocusPainted(false);       //Removes the focus indicator
        button2.setBounds(450,300,100,30);
        button2.addActionListener(this);
        imageC.add(button2);


        button3=new JButton("SIGN UP");
        button3.setFont(new Font("Arial",Font.BOLD,14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setOpaque(true);              //this one paint its own background
        button3.setBorderPainted(false);      //Don’t draw the default border around the button
        button3.setFocusPainted(false);       //Removes the focus indicator
        button3.setBounds(300,350,230,30);
        button3.addActionListener(this);
        imageC.add(button3);

        setSize(850,480);   // frame visibility is by default zero
        setVisible(true);                // true to make it visible
        setLocation(450,200);     // to move the frame in xy plane

    }

    @Override
    public void actionPerformed(ActionEvent event){
        try{
            if(event.getSource()==button1){

            }
            else if(event.getSource()==button2){
                textField.setText("");
                passwordField.setText("");
            }
            else if(event.getSource()==button3){

            }
        }catch (Exception e){
            e.printStackTrace();
        }


    }

    public static void main(String[] args) {
        new Login();
    }

}
