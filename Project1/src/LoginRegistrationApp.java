import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class LoginRegistrationApp extends JFrame implements ActionListener {

    CardLayout cardLayout = new CardLayout();
    JPanel mainPanel = new JPanel(cardLayout);
    HashMap<String, String> users = new HashMap<>();

    JTextField loginUserField = new JTextField();
    JPasswordField loginPassField = new JPasswordField();
    JLabel loginMessage = new JLabel();

    JTextField regUserField = new JTextField();
    JPasswordField regPassField = new JPasswordField();
    JLabel regMessage = new JLabel();

    public LoginRegistrationApp() {

        setTitle("Login & Registration Form");
        setSize(380, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel loginPanel = new JPanel(null);
        JPanel regPanel = new JPanel(null);

        JLabel l1 = new JLabel("Login");
        l1.setBounds(150, 10, 100, 30);
        loginPanel.add(l1);

        JLabel lu = new JLabel("Username:");
        JLabel lp = new JLabel("Password:");
        JButton loginBtn = new JButton("Login");
        JButton goRegBtn = new JButton("Register");

        lu.setBounds(40, 60, 100, 30);
        lp.setBounds(40, 100, 100, 30);
        loginUserField.setBounds(130, 60, 180, 30);
        loginPassField.setBounds(130, 100, 180, 30);
        loginBtn.setBounds(130, 150, 80, 30);
        goRegBtn.setBounds(220, 150, 90, 30);
        loginMessage.setBounds(40, 200, 300, 30);
        loginMessage.setForeground(Color.RED);

        loginPanel.add(lu);
        loginPanel.add(lp);
        loginPanel.add(loginUserField);
        loginPanel.add(loginPassField);
        loginPanel.add(loginBtn);
        loginPanel.add(goRegBtn);
        loginPanel.add(loginMessage);

        loginBtn.addActionListener(this);
        goRegBtn.addActionListener(e -> cardLayout.show(mainPanel, "reg"));

        JLabel r1 = new JLabel("Register");
        r1.setBounds(150, 10, 100, 30);
        regPanel.add(r1);

        JLabel ru = new JLabel("Username:");
        JLabel rp = new JLabel("Password:");
        JButton regBtn = new JButton("Register");
        JButton goLoginBtn = new JButton("Back");

        ru.setBounds(40, 60, 100, 30);
        rp.setBounds(40, 100, 100, 30);
        regUserField.setBounds(130, 60, 180, 30);
        regPassField.setBounds(130, 100, 180, 30);
        regBtn.setBounds(130, 150, 100, 30);
        goLoginBtn.setBounds(240, 150, 70, 30);
        regMessage.setBounds(40, 200, 300, 30);
        regMessage.setForeground(Color.RED);

        regPanel.add(ru);
        regPanel.add(rp);
        regPanel.add(regUserField);
        regPanel.add(regPassField);
        regPanel.add(regBtn);
        regPanel.add(goLoginBtn);
        regPanel.add(regMessage);

        regBtn.addActionListener(this);
        goLoginBtn.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        mainPanel.add(loginPanel, "login");
        mainPanel.add(regPanel, "reg");
        add(mainPanel);
        cardLayout.show(mainPanel, "login");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Login")) {
            try {
                String user = loginUserField.getText();
                String pass = String.valueOf(loginPassField.getPassword());
                if (user.isEmpty() || pass.isEmpty()) throw new Exception("Fields cannot be empty");
                if (users.containsKey(user) && users.get(user).equals(pass)) {
                    loginMessage.setForeground(Color.GREEN);
                    loginMessage.setText("Login Successful!");
                } else throw new Exception("Invalid Username or Password");
            } catch (Exception ex) {
                loginMessage.setForeground(Color.RED);
                loginMessage.setText(ex.getMessage());
            }
        }

        if (e.getActionCommand().equals("Register")) {
            try {
                String user = regUserField.getText();
                String pass = String.valueOf(regPassField.getPassword());
                if (user.isEmpty() || pass.isEmpty()) throw new Exception("Fields cannot be empty");
                if (users.containsKey(user)) throw new Exception("User already exists");
                users.put(user, pass);
                regMessage.setForeground(Color.GREEN);
                regMessage.setText("Registration Successful");
            } catch (Exception ex) {
                regMessage.setForeground(Color.RED);
                regMessage.setText(ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new LoginRegistrationApp().setVisible(true);
    }
}
