import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
        setTitle("Gestión de Finanzas - Registro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        JLabel lblTitulo = new JLabel("Registro de Usuario");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(lblTitulo, gbc);
        
        // Usuario
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Usuario:"), gbc);
        
        txtUsuario = new JTextField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtUsuario, gbc);
        
        // Email
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Email:"), gbc);
        
        txtEmail = new JTextField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtEmail, gbc);
        
        // Password
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Contraseña:"), gbc);
        
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtPassword, gbc);
        
        // Confirmar Password
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Confirmar Contraseña:"), gbc);
        
        txtConfirmPassword = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtConfirmPassword, gbc);
        
        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnRegistrar = new JButton("Registrarse");
        btnVolver = new JButton("Volver");
        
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
        gbc.gridy = 5;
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

