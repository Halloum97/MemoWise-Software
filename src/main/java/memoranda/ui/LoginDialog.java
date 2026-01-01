package main.java.memoranda.ui;

import javax.swing.*;

import main.java.memoranda.API.ApiController;
import main.java.memoranda.API.AuthenticationException;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class LoginDialog extends JDialog {
    private ApiController api;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;


    public LoginDialog(Frame parent, ApiController api) {
        super(parent, "Login", true);
        this.api = api;
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Username Label and Field
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Username:"), gbc);

        usernameField = new JTextField(15);
        gbc.gridx = 1;
        add(usernameField, gbc);

        // Password Label and Field
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Password:"), gbc);

        passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        add(passwordField, gbc);

        // Login Button
        loginButton = new JButton("Login");
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(loginButton, gbc);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    authenticateUser();
                } catch (HeadlessException e1) {
                    e1.printStackTrace();
                } catch (AuthenticationException e1) {
                    e1.printStackTrace();
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        });

        pack();
        setLocationRelativeTo(parent);
    }

    private void authenticateUser() throws HeadlessException, AuthenticationException, IOException {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        api.authenticate(username, password);

        if (api.getAuth() != null) { 
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
