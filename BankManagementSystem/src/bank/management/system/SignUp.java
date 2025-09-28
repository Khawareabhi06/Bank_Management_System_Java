package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.event.AncestorListener;
import javax.swing.plaf.FontUIResource;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUp extends JFrame implements ActionListener {
    JRadioButton r1,r2,m1,m2,m3;

    Random ran=new Random();
    long first4=(ran.nextLong()%9000L)+1000L;
    String first =" "+ Math.abs(first4);

    JTextField textname ,textFname,textEmail,textAdd,textCity,textPin,textState;

    JDateChooser datechooser;

    JButton next;
    SignUp(){

        super("APPLICATION FORM");

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image);

        JLabel label1=new JLabel("APPLICATION FORM NO : "+first);
        label1.setBounds(160,20,600,40);
        label1.setFont(new Font("Releway",Font.BOLD,38));
        add(label1);

        JLabel label2=new JLabel("Page 1");
        label2.setFont(new Font("Releway",Font.BOLD,22));
        label2.setBounds(360,70,600,30);
        add(label2);

        JLabel label3=new JLabel("Personal Details");
        label3.setFont(new Font("Releway",Font.BOLD,22));
        label3.setBounds(330,100,600,30);
        add(label3);

        JLabel labelname=new JLabel("Name : ");
        labelname.setFont(new Font("Releway",Font.BOLD,20));
        labelname.setBounds(100,170,100,30);
        add(labelname);

        textname=new JTextField();
        textname.setFont(new Font("Releway",Font.BOLD,14));
        textname.setBounds(300,170,400,30);
        add(textname);

        JLabel labelFname =new JLabel("Fathers Name : ");
        labelFname.setFont(new Font("Releway",Font.BOLD,20));
        labelFname.setBounds(100,220,200,30);
        add(labelFname);

        textFname=new JTextField();
        textFname.setFont(new Font("Releway",Font.BOLD,14));
        textFname.setBounds(300,220,400,30);
        add(textFname);

        JLabel DOB =new JLabel("Date Of Birth : ");
        DOB.setFont(new Font("Releway",Font.BOLD,20));
        DOB.setBounds(100,320,200,30);
        add(DOB);

        datechooser =new JDateChooser();
        datechooser.setForeground(new Color(105,105,105));
        datechooser.setBounds(300,320,400,30);
        add(datechooser);

        JLabel labelG=new JLabel("Gender : ");
        labelG.setFont(new Font("Releway",Font.BOLD,20));
        labelG.setBounds(100,270,200,30);
        add(labelG);

        r1=new JRadioButton("Male");
        r1.setFont(new Font("Releway",Font.BOLD,14));
        r1.setBackground(new Color(222,255,228));
        r1.setBounds(300,270,60,30);
        add(r1);

        r2=new JRadioButton("Female");
        r2.setFont(new Font("Releway",Font.BOLD,14));
        r2.setBackground(new Color(222,255,228));
        r2.setBounds(450,270,90,30);
        add(r2);

        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        JLabel labelEmail =new JLabel("Email Address : ");
        labelEmail.setFont(new Font("Releway",Font.BOLD,20));
        labelEmail.setBounds(100,370,200,30);
        add(labelEmail);

        textEmail=new JTextField();
        textEmail.setFont(new Font("Releway",Font.BOLD,14));
        textEmail.setBounds(300,370,400,30);
        add(textEmail);

        JLabel labelMs =new JLabel("Marris Status : ");
        labelMs.setFont(new Font("Releway",Font.BOLD,20));
        labelMs.setBounds(100,420,200,30);
        add(labelMs);

        m1=new JRadioButton("Marrid");
        m1.setBounds(300,420,100,30);
        m1.setBackground(new Color(222,255,228));
        m1.setFont(new Font("Releway",Font.BOLD,14));
        add(m1);

        m2=new JRadioButton("UnMarrid");
        m2.setBounds(450,420,100,30);
        m2.setBackground(new Color(222,255,228));
        m2.setFont(new Font("Releway",Font.BOLD,14));
        add(m2);

        m3=new JRadioButton("Other");
        m3.setBounds(630,420,100,30);
        m3.setBackground(new Color(222,255,228));
        m3.setFont(new Font("Releway",Font.BOLD,14));
        add(m3);

        ButtonGroup buttonGroup1=new ButtonGroup();
        buttonGroup1.add(m1);
        buttonGroup1.add(m2);
        buttonGroup1.add(m3);


        JLabel labelAdd =new JLabel("Address : ");
        labelAdd.setFont(new Font("Releway",Font.BOLD,20));
        labelAdd.setBounds(100,470,200,30);
        add(labelAdd);

        textAdd=new JTextField();
        textAdd.setFont(new Font("Releway",Font.BOLD,14));
        textAdd.setBounds(300,470,400,30);
        add(textAdd);

        JLabel labelCity =new JLabel("City : ");
        labelCity.setFont(new Font("Releway",Font.BOLD,20));
        labelCity.setBounds(100,520,200,30);
        add(labelCity);

        textCity=new JTextField();
        textCity.setFont(new Font("Releway",Font.BOLD,14));
        textCity.setBounds(300,520,400,30);
        add(textCity);

        JLabel labelPin =new JLabel("Pin Code: ");
        labelPin.setFont(new Font("Releway",Font.BOLD,20));
        labelPin.setBounds(100,570,200,30);
        add(labelPin);

        textPin=new JTextField();
        textPin.setFont(new Font("Releway",Font.BOLD,14));
        textPin.setBounds(300,570,400,30);
        add(textPin);

        JLabel labelState =new JLabel("State: ");
        labelState.setFont(new Font("Releway",Font.BOLD,20));
        labelState.setBounds(100,620,200,30);
        add(labelState);

        textState=new JTextField();
        textState.setFont(new Font("Releway",Font.BOLD,14));
        textState.setBounds(300,620,400,30);
        add(textState);

        next =new JButton("Next");
        next.setFont(new Font("Releway",Font.BOLD,14));
        next.setBackground(Color.black);
        next.setForeground(Color.WHITE);
        next.setBounds(620,670,80,30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(new Color(222,255,228));
        setLayout(null);
        setSize(850,750);
        setLocation(320,10);
        setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String formno=first;
        String name=textname.getText();
        String fname=textFname.getText();
        String dob=((JTextField)datechooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(r1.isSelected()){
            gender="male";
        }
        else if(r2.isSelected()){
            gender="Female";
        }
        String email=textEmail.getText();
        String marital=null;
        if(m1.isSelected()){
            marital="marrid";
        } else if (m2.isSelected()) {
            marital="UnMarrid";
        } else if (m3.isSelected()) {
            marital="Other";
        }
        String address=textAdd.getText();
        String city=textCity.getText();
        String pincode=textPin.getText();
        String state=textState.getText();

        try{
            if(textname.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Fill All The Fields");
            }
            else {
                Con con1=new Con();
                String q="insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
                con1.statement.executeUpdate(q);
                new SignUp2(formno);
                setVisible(false);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignUp();
    }


}
