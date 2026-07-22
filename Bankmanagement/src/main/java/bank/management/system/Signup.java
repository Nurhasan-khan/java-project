package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {
    JTextField textPin;
    JTextField textState;
    JTextField textAddress;
    JTextField textCity;
    JTextField textName;
    JTextField textFName;
    JDateChooser calendar;
    JTextField textEmail;
    JRadioButton r1,r2, s1, s2, r3;
    JButton next;

    Random ran = new Random();
    int getApplicationNo = ran.nextInt(9000) + 1000;
    String applicationNO = " "+Math.abs(getApplicationNo);

    Signup(){
        super("APPLICATION FORM");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon bankImg = new ImageIcon(i2);
        JLabel image1 = new JLabel(bankImg);
        image1.setBounds(25, 10, 100, 100);
        add(image1);

        JLabel label1 = new JLabel("APPLICATION FORM NO. "+applicationNO);
        label1.setBounds(160,20,600,40);
        label1.setFont(new Font("raleway",Font.BOLD,22));
        add(label1);

        JLabel label2 = new JLabel("Page 1");
        label2.setBounds(330,60,600,30);
        label2.setFont(new Font("raleway",Font.BOLD,22));
        add(label2);

        JLabel label3 = new JLabel("Personal Details");
        label3.setBounds(290,90,600,30);
        label3.setFont(new Font("raleway",Font.BOLD,22));
        add(label3);

        JLabel labelName = new JLabel("Name :");
        labelName.setBounds(100,190,100,30);
        labelName.setFont(new Font("Raleway",Font.BOLD,22));
        add(labelName);

        textName = new JTextField();
        textName.setBounds(300,190,400,30);
        textName.setFont(new Font("Arial",Font.BOLD,14));
        add(textName);

        JLabel labelFName = new JLabel("Father's Name :");
        labelFName.setBounds(100,250,200,30);
        labelFName.setFont(new Font("Raleway",Font.BOLD,22));
        add(labelFName);

        textFName = new JTextField();
        textFName.setBounds(300,240,400,30);
        textFName.setFont(new Font("Arial",Font.BOLD,14));
        add(textFName);

        JLabel labelDOB = new JLabel("Date of Birth :");
        labelDOB.setBounds(100,340,200,30);
        labelDOB.setFont(new Font("Raleway",Font.BOLD,22));
        add(labelDOB);

        calendar = new JDateChooser();
        calendar.setForeground(new Color(105,105,105));
        calendar.setBounds(300,340,400,30);
        add(calendar);

        JLabel labelGender = new JLabel("Gender :");
        labelGender.setBounds(100,290,200,30);
        labelGender.setFont(new Font("Raleway",Font.BOLD,22));
        add(labelGender);

        r1 = new JRadioButton("Male");
        r1.setBounds(300,290,60,30);
        r1.setBackground(new Color(222,255,228));
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        add(r1);

        r2 = new JRadioButton("Female");
        r2.setBounds(450,290,90,30);
        r2.setBackground(new Color(222,255,228));
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        add(r2);

        r3 = new JRadioButton("Others");
        r3.setBounds(600,290,100,30);
        r3.setBackground(new Color(222,255,228));
        r3.setFont(new Font("Raleway",Font.BOLD,14));
        add(r3);

        ButtonGroup genderButtons = new ButtonGroup();
        genderButtons.add(r1);
        genderButtons.add(r2);
        genderButtons.add(r3);

        JLabel labelEmail = new JLabel("Email Address :");
        labelEmail.setBounds(100,390,200,30);
        labelEmail.setFont(new Font("Raleway",Font.BOLD,22));
        add(labelEmail);

        textEmail = new JTextField();
        textEmail.setBounds(300,390,400,30);
        textEmail.setFont(new Font("Arial",Font.BOLD,14));
        add(textEmail);

        JLabel labelMarriedStatus = new JLabel("Marriage Status :");
        labelMarriedStatus.setBounds(100,440,200,30);
        labelMarriedStatus.setFont(new Font("Raleway",Font.BOLD,22));
        add(labelMarriedStatus);

        s1 = new JRadioButton("Married");
        s1.setBounds(300,440,90,30);
        s1.setBackground(new Color(222,255,228));
        s1.setFont(new Font("Raleway",Font.BOLD,14));
        add(s1);

        s2 = new JRadioButton("Unmarried");
        s2.setBounds(450,440,100,30);
        s2.setBackground(new Color(222,255,228));
        s2.setFont(new Font("Raleway",Font.BOLD,14));
        add(s2);

        ButtonGroup statusButtons = new ButtonGroup();
        statusButtons.add(s1);
        statusButtons.add(s2);


        JLabel labelAddress = new JLabel("Address :");
        labelAddress .setBounds(100,490,200,30);
        labelAddress .setFont(new Font("Raleway",Font.BOLD,22));
        add(labelAddress );

        textAddress = new JTextField();
        textAddress.setBounds(300,490,400,30);
        textAddress.setFont(new Font("Arial",Font.BOLD,14));
        add(textAddress);

        JLabel labelCity = new JLabel("City :");
        labelCity.setBounds(100,540,200,30);
        labelCity.setFont(new Font("Raleway",Font.BOLD,22));
        add(labelCity);

        textCity = new JTextField();
        textCity.setBounds(300,540,400,30);
        textCity.setFont(new Font("Arial",Font.BOLD,14));
        add(textCity);

        JLabel labelPin = new JLabel("Pin Code :");
        labelPin.setBounds(100,590,200,30);
        labelPin.setFont(new Font("Raleway",Font.BOLD,22));
        add(labelPin);

        textPin = new JTextField();
        textPin.setBounds(300,590,400,30);
        textPin.setFont(new Font("Arial",Font.BOLD,14));
        add(textPin);

        JLabel labelState = new JLabel("State :");
        labelState.setBounds(100,640,200,30);
        labelState.setFont(new Font("Raleway",Font.BOLD,22));
        add(labelState);

        textState = new JTextField();
        textState.setBounds(300,640,400,30);
        textState.setFont(new Font("Arial",Font.BOLD,14));
        add(textState);

        next = new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(620,710,80,30);
        next.addActionListener(this);
        add(next);



        getContentPane().setBackground(new Color(222,255,228));
        setLayout(null);
        setSize(850,800);
        setLocation(375,0);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent e){
        var applicationNO = this.applicationNO;
        var name = textName.getText();
        var fName = textFName.getText();
        var email = textEmail.getText();
        var city = textCity.getText();
        var state = textState.getText();
        var pin = textPin.getText();
        var address = textAddress.getText();
        String dob = ((JTextField) calendar.getDateEditor().getUiComponent()).getText();
        String maritalStatus =  s1.isSelected() ? "Married" : "Unmarried";
        String gender = null;
        if (r1.isSelected())
            gender = "Male";
        else if (r2.isSelected())
            gender = "Female";
        else
            gender = "Others";
        try{
            if (textName.getText().equals(""))
                JOptionPane.showMessageDialog(null,"Fill all the fields !!!!");
            else{
                Connection con = DBConnection.getConnection.get();
                String query = """
                        INSERT INTO signup (form_no, name , father_name, dob , email , gender ,
                        marital_status, address , city , state , pin_code)
                        VALUES (?,?,?,?,?,?,?,?,?,?,?);
                        """;
                PreparedStatement preparedStatement = con.prepareStatement(query);
                preparedStatement.setString(1,applicationNO);
                preparedStatement.setString(2,name);
                preparedStatement.setString(3,fName);
                preparedStatement.setString(4,dob);
                preparedStatement.setString(5,email);
                preparedStatement.setString(6,gender);
                preparedStatement.setString(7,maritalStatus);
                preparedStatement.setString(8,address);
                preparedStatement.setString(9,city);
                preparedStatement.setString(10,state);
                preparedStatement.setString(11,pin);
                preparedStatement.executeUpdate();
                new Signup2();
                setVisible(false);
            }
        }catch (Exception E){
            E.printStackTrace();
        }

    }

}
