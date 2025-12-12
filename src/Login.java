
// import java.awt.Choice;
// import java.awt.Color;
// import java.awt.Image;
// import java.awt.event.ActionListener;
// import java.sql.ResultSet;

// import javax.swing.ImageIcon;
// import javax.swing.JButton;
// import javax.swing.JFrame;
// import javax.swing.JLabel;
// import javax.swing.JTextField;
// import javax.swing.JOptionPane;

// public class Login  extends  JFrame implements  ActionListener
// {
//                  JButton b1, b2, b3;
//                     JTextField a1, a2, a3;
//                     Choice c1;

//          Login()
//           {
//             // set background color
//             getContentPane().setBackground(Color.white);


//             // writing text on the frame
//             JLabel Ibla1=  new JLabel("Login Page");
//            Ibla1.setBounds(300, 20, 100, 20);
//             add(Ibla1);

//                // password

//                  JLabel Ibla2=  new JLabel("password");
//            Ibla2.setBounds(300, 60, 100, 20);
//             add(Ibla2);

//             // username
//             JLabel Ibla3=  new JLabel("username");
//             Ibla3.setBounds(300, 100, 100, 20);
//             add(Ibla3);

//             // input field 
//              a1 = new JTextField(20);
//             a1.setBounds(400, 60, 150, 20);
//             add(a1);

//                c1 = new Choice();
//             c1.add("admin");
//             // c1.add("user");
//             c1.add("Customer");
//             c1.setBounds(400, 20, 150, 20);
//             add(c1);


//             // button add
//             ImageIcon i1= new ImageIcon("src/icon/login.png");
//             Image i2= i1.getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH);
//             ImageIcon i3= new ImageIcon(i2);
//              b1 = new JButton("login" , i3);
//             b1.setBounds(330, 140, 100, 20);
//             b1.addActionListener(this);
//             add(b1);



//                  ImageIcon i4= new ImageIcon("src/icon/cancel.jpg");
//             Image i5= i4.getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH);
//             ImageIcon i6= new ImageIcon(i5);
//              b2 = new JButton("Cancel",i6);
//             b2.setBounds(470, 140, 100, 20);
//             b2.addActionListener(this);
//             add(b2);



//                     ImageIcon i7= new ImageIcon("src/icon/signup.png");
//             Image i8= i7.getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH);
//             ImageIcon i9= new ImageIcon(i8);
//              b3 = new JButton("Signup",i9);
//             b3.setBounds(400, 180, 100, 20);
//             b3.addActionListener(this);
//             add(b3);


//              ImageIcon i10 = new ImageIcon(ClassLoader.getSystemResource("icon/second.jpg"));
//         Image i11 = i10.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
//         ImageIcon i12 = new ImageIcon(i11);
//         JLabel image = new JLabel(i12);
//         image.setBounds(0, 0, 250, 250);
//         add(image);
        


//               a2 = new JTextField(20);
//             a2.setBounds(400, 30, 150, 20);
//             add(a2);

//              a3 = new JTextField(20);
//             a3.setBounds(400, 100, 150, 20);
//             add(a3);

//             setTitle("login page");
//             setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//             setSize(640,300);
//             setLocation(400,200);
//             setLayout(null);
//             setVisible(true);

//         }
//         public void actionPerformed(java.awt.event.ActionEvent ae) 
//         {
//             if (ae.getSource() == b1) {
//                 String username = a1.getText();
//                 String password = a2.getText(); 
//                 String usertype = c1.getSelectedItem();
//                 try{
//                     // Database connection
//                    Conn c = new Conn();
//                     String query = "select * from login where username = '"+username+"' and password = '"+password+"' and usertype = '"+usertype+"'";
//                   ResultSet rs=  c.s.executeQuery(query);
//                     if(rs.next()){
//                         setVisible(false);
//                         new Project();
//                     }else{
//                         JOptionPane.showMessageDialog( null,"Invalid login credentials");
//                         a1.setText("");
//                         a2.setText("");
//                     }
//                 }
//                 catch(Exception e){
//                     e.printStackTrace();
//                 }

//                 this.setVisible(false);
//                 new Splash();
                
//             } else if (ae.getSource() == b2) {
//                 System.exit(0);
//             } else if (ae.getSource() == b3) {
//                 this.setVisible(false);
//                 new Signup();
//             }
//         }
    
//     public static void main(String[] args) 
//     {
//         new Login();
//     }

// }





                                          

// import java.awt.*;
// import java.awt.event.*;
// import java.sql.*;
// import javax.swing.*;

// public class Login extends JFrame implements ActionListener{

//     JButton login, cancel, signup;
//     JTextField username, password;
//     Choice logginin;
//     Login() {
//         super("Login Page");
//         getContentPane().setBackground(Color.WHITE);
//         setLayout(null);
        
//         JLabel lblusername = new JLabel("Username");
//         lblusername.setBounds(300, 20, 100, 20);
//         add(lblusername);
        
//         username = new JTextField();
//         username.setBounds(400, 20, 150, 20);
//         add(username);
        
//         JLabel lblpassword = new JLabel("Password");
//         lblpassword.setBounds(300, 60, 100, 20);
//         add(lblpassword);
        
//         password = new JTextField();
//         password.setBounds(400, 60, 150, 20);
//         add(password);
        
//         JLabel loggininas = new JLabel("Loggin in as");
//         loggininas.setBounds(300, 100, 100, 20);
//         add(loggininas);
        
//         logginin = new Choice();
//         logginin.add("Admin");
//         logginin.add("Customer");
//         logginin.setBounds(400, 100, 150, 20);
//         add(logginin);
        
//         ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));
//         Image i2 = i1.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT);
//         login = new JButton("Login", new ImageIcon(i2));
//         login.setBounds(330, 160, 100, 20);
//         login.addActionListener(this);
//         add(login);
        
//         ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("icon/cancel.jpg"));
//         Image i4 = i3.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT);
//         cancel = new JButton("Cancel", new ImageIcon(i4));
//         cancel.setBounds(450, 160, 100, 20);
//         cancel.addActionListener(this);
//         add(cancel);
        
//         ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("icon/signup.png"));
//         Image i6 = i5.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT);
//         signup = new JButton("Signup", new ImageIcon(i6));
//         signup.setBounds(380, 200, 100, 20);
//         signup.addActionListener(this);
//         add(signup);
        
//         ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/second.jpg"));
//         Image i8 = i7.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
//         ImageIcon i9 = new ImageIcon(i8);
//         JLabel image = new JLabel(i9);
//         image.setBounds(0, 0, 250, 250);
//         add(image);
        
//         setSize(640, 300);
//         setLocation(400, 200);
//         setVisible(true);
//     }
    
//     public void actionPerformed(ActionEvent ae) {
//         if (ae.getSource() == login) {
//             String susername = username.getText();
//             String spassword = password.getText();
//             String user = logginin.getSelectedItem();
            
//             try {
//                 Conn c = new Conn();
//                 String query = "select * from login where username = '"+susername+"' and password = '"+spassword+"' and user = '"+user+"'";
                
//                 ResultSet rs = c.s.executeQuery(query);
                
//                 if (rs.next()) {
//                       String meter = rs.getString("meter_no");
//                     setVisible(false);
//                     new Project(user,meter);
//                 } else {
//                     JOptionPane.showMessageDialog(null, "Invalid Login");
//                     username.setText("");
//                     password.setText("");
//                 }
                
//             } catch (Exception e) {
//                 e.printStackTrace();
//             }
//         } else if (ae.getSource() == cancel) {
//             setVisible(false);
//         } else if (ae.getSource() == signup) {
//             setVisible(false);
            
//             new Signup();
//         }
//     }
    
//     public static void main(String[] args) {
//         new Login();
//     }
// }






















import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Login extends JFrame implements ActionListener{

    JButton login, cancel, signup;
    JTextField username, password;
    Choice logginin;
    Login() {
        super("Login Page");
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(300, 20, 100, 20);
        add(lblusername);
        
        username = new JTextField();
        username.setBounds(400, 20, 150, 20);
        add(username);
        
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(300, 60, 100, 20);
        add(lblpassword);
        
        password = new JTextField();
        password.setBounds(400, 60, 150, 20);
        add(password);
        
        JLabel loggininas = new JLabel("Loggin in as");
        loggininas.setBounds(300, 100, 100, 20);
        add(loggininas);  
        
        logginin = new Choice();
        logginin.add("Admin");
        logginin.add("Customer");
        logginin.setBounds(400, 100, 150, 20);
        add(logginin);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));
        Image i2 = i1.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT);
        login = new JButton("Login", new ImageIcon(i2));
        login.setBounds(330, 160, 100, 20);
        login.addActionListener(this);
        add(login);
        
        ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("icon/cancel.jpg"));
        Image i4 = i3.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT);
        cancel = new JButton("Cancel", new ImageIcon(i4));
        cancel.setBounds(450, 160, 100, 20);
        cancel.addActionListener(this);
        add(cancel);
        
        ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("icon/signup.png"));
        Image i6 = i5.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT);
        signup = new JButton("Signup", new ImageIcon(i6));
        signup.setBounds(380, 200, 100, 20);
        signup.addActionListener(this);
        add(signup);
        
        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/second.jpg"));
        Image i8 = i7.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i9 = new ImageIcon(i8);
        JLabel image = new JLabel(i9);
        image.setBounds(0, 0, 250, 250);
        add(image);
        
        setSize(640, 300);
        setLocation(400, 200);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            String susername = username.getText();
            String spassword = password.getText();
            String user = logginin.getSelectedItem();
            
            try {
                Conn c = new Conn();
                String query = "select * from login where username = '"+susername+"' and password = '"+spassword+"' and user = '"+user+"'";
                
                ResultSet rs = c.s.executeQuery(query);
                
                if (rs.next()) {
                    String meter = rs.getString("meter_no");
                    setVisible(false);
                    new Project(user, meter);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Login");
                    username.setText("");
                    password.setText("");
                }
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == cancel) {
            setVisible(false);
        } else if (ae.getSource() == signup) {
            setVisible(false);
            
            new Signup();
        }
    }
    
    public static void main(String[] args) {
        new Login();
    }
}