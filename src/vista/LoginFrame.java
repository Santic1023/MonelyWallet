package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Usuario;
import dao.UsuarioDAO;
import util.ColorScheme;

public class LoginFrame extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegistro;
    private UsuarioDAO usuarioDAO;

    public LoginFrame() {
        usuarioDAO = new UsuarioDAO();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("Monely Wallet - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 400);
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
        JLabel lblTitulo = new JLabel("Iniciar Sesión");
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

        // password
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setForeground(ColorScheme.TEXT_SECONDARY);
        panel.add(lblPassword, gbc);

        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtPassword, gbc);

        // botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnLogin = new GradientButton("Iniciar Sesión");
        btnRegistro = new GradientButton("Registrarse");

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarSesion();
            }
        });

        btnRegistro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirRegistro();
            }
        });

        panelBotones.add(btnLogin);
        panelBotones.add(btnRegistro);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(panelBotones, gbc);

        add(panel);
    }

    private void iniciarSesion() {
        String usuario = txtUsuario.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (usuario.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario usuarioAutenticado = usuarioDAO.iniciarSesion(usuario, password);

        if (usuarioAutenticado != null) {
            JOptionPane.showMessageDialog(this, "¡Bienvenido, " + usuarioAutenticado.getNombreUsuario() + "!",
                    "Login Exitoso", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();
            new MainFrame(usuarioAutenticado).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos",
                    "Error de Autenticación", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
        }
    }

    private void abrirRegistro() {
        this.dispose();
        new RegistroFrame().setVisible(true);
    }
}
