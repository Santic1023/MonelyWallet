package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Usuario;
import dao.UsuarioDAO;
import vista.LoginFrame;
import util.ColorScheme;

public class RegistroFrame extends JFrame {
    private JTextField txtUsuario;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private JButton btnRegistrar;
    private JButton btnVolver;
    private UsuarioDAO usuarioDAO;

    public RegistroFrame() {
        usuarioDAO = new UsuarioDAO();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("Monely Wallet - Registro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 450);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(ColorScheme.PANEL_BACKGROUND);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // logo y titulo
        JPanel panelLogo = new JPanel(new BorderLayout(10, 5));
        panelLogo.setBackground(ColorScheme.PANEL_BACKGROUND);
        LogoPanel logoPanel = new LogoPanel();
        logoPanel.setPreferredSize(new Dimension(60, 60));
        panelLogo.add(logoPanel, BorderLayout.WEST);

        JLabel lblAppName = new JLabel("MONELY WALLET");
        lblAppName.setFont(new Font("Arial", Font.BOLD, 18));
        lblAppName.setForeground(ColorScheme.TEXT_PRIMARY);
        panelLogo.add(lblAppName, BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(panelLogo, gbc);

        // titulo
        JLabel lblTitulo = new JLabel("Registro de Usuario");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(ColorScheme.TEXT_PRIMARY);
        gbc.gridy = 1;
        panel.add(lblTitulo, gbc);

        // usuario
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setForeground(ColorScheme.TEXT_SECONDARY);
        panel.add(lblUsuario, gbc);

        txtUsuario = new JTextField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtUsuario, gbc);

        // email
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(ColorScheme.TEXT_SECONDARY);
        panel.add(lblEmail, gbc);

        txtEmail = new JTextField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtEmail, gbc);

        // password
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setForeground(ColorScheme.TEXT_SECONDARY);
        panel.add(lblPassword, gbc);

        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtPassword, gbc);

        // confirmar password
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.gridy = 5;
        JLabel lblConfirmPassword = new JLabel("Confirmar Contraseña:");
        lblConfirmPassword.setForeground(ColorScheme.TEXT_SECONDARY);
        panel.add(lblConfirmPassword, gbc);

        txtConfirmPassword = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtConfirmPassword, gbc);

        // botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnRegistrar = new GradientButton("Registrarse");
        btnVolver = new GradientButton("Volver");

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarUsuario();
            }
        });

        btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                volverLogin();
            }
        });

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnVolver);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(panelBotones, gbc);

        add(panel);
    }

    private void registrarUsuario() {
        String usuario = txtUsuario.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());

        // Validaciones
        if (usuario.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtConfirmPassword.setText("");
            return;
        }

        if (password.length() < 4) {
            JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 4 caracteres",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (usuarioDAO.existeUsuario(usuario)) {
            JOptionPane.showMessageDialog(this, "El nombre de usuario ya existe",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (usuarioDAO.existeEmail(email)) {
            JOptionPane.showMessageDialog(this, "El email ya está registrado",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Registrar usuario
        Usuario nuevoUsuario = new Usuario(usuario, email, password);
        if (usuarioDAO.registrarUsuario(nuevoUsuario)) {
            JOptionPane.showMessageDialog(this, "Usuario registrado exitosamente",
                    "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
            volverLogin();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar usuario",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void volverLogin() {
        this.dispose();
        new LoginFrame().setVisible(true);
    }
}
