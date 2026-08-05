package ejerciciointerfaz.visual;

import javax.swing.*;
import java.awt.*;

/**
 * Formulario de Registro de Cliente con validación de campos.
 */
public class RegistroCliente extends JFrame {

    private JLabel lblTitulo;

    private JLabel lblNombre;
    private JTextField txtNombre;

    private JLabel lblApellido;
    private JTextField txtApellido;

    private JLabel lblEdad;
    private JSpinner spinEdad;

    private JLabel lblEmail;
    private JTextField txtEmail;

    private JLabel lblTelefono;
    private JTextField txtTelefono;

    private JLabel lblGenero;
    private JRadioButton rbMasculino;
    private JRadioButton rbFemenino;
    private ButtonGroup bgGenero;

    private JLabel lblPais;
    private JComboBox<String> cbPais;

    private JLabel lblIntereses;
    private JCheckBox chkDeportes;
    private JCheckBox chkMusica;
    private JCheckBox chkTecnologia;

    private JLabel lblComentarios;
    private JTextArea txtComentarios;
    private JScrollPane scrollComentarios;

    private JLabel lblContrasena;
    private JPasswordField pfContrasena;

    private JButton btnRegistrar;
    private JButton btnLimpiar;

    private JLabel lblMensaje;

    public RegistroCliente() {
        initComponents();
        configurarEventos();
    }

    private void initComponents() {
        setTitle("Registro de Cliente");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        setResizable(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        lblTitulo = new JLabel("Registro de Cliente", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(lblTitulo, gbc);
        gbc.gridwidth = 1;

        // Nombre
        lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField(20);
        addFila(lblNombre, txtNombre, gbc, 1);

        // Apellido
        lblApellido = new JLabel("Apellido:");
        txtApellido = new JTextField(20);
        addFila(lblApellido, txtApellido, gbc, 2);

        // Edad
        lblEdad = new JLabel("Edad:");
        spinEdad = new JSpinner(new SpinnerNumberModel(18, 1, 120, 1));
        addFila(lblEdad, spinEdad, gbc, 3);

        // Email
        lblEmail = new JLabel("Email:");
        txtEmail = new JTextField(20);
        addFila(lblEmail, txtEmail, gbc, 4);

        // Teléfono
        lblTelefono = new JLabel("Telefono:");
        txtTelefono = new JTextField(20);
        addFila(lblTelefono, txtTelefono, gbc, 5);

        // Contraseña
        lblContrasena = new JLabel("Contrasena:");
        pfContrasena = new JPasswordField(20);
        addFila(lblContrasena, pfContrasena, gbc, 6);

        // Género
        lblGenero = new JLabel("Genero:");
        rbMasculino = new JRadioButton("Masculino");
        rbFemenino = new JRadioButton("Femenino");
        bgGenero = new ButtonGroup();
        bgGenero.add(rbMasculino);
        bgGenero.add(rbFemenino);
        JPanel panelGenero = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelGenero.add(rbMasculino);
        panelGenero.add(rbFemenino);
        addFila(lblGenero, panelGenero, gbc, 7);

        // País
        lblPais = new JLabel("Pais:");
        cbPais = new JComboBox<>(new String[]{"-- Seleccione --", "Mexico", "Colombia", "Argentina", "Espana", "Otro"});
        addFila(lblPais, cbPais, gbc, 8);

        // Intereses
        lblIntereses = new JLabel("Intereses:");
        chkDeportes = new JCheckBox("Deportes");
        chkMusica = new JCheckBox("Musica");
        chkTecnologia = new JCheckBox("Tecnologia");
        JPanel panelIntereses = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelIntereses.add(chkDeportes);
        panelIntereses.add(chkMusica);
        panelIntereses.add(chkTecnologia);
        addFila(lblIntereses, panelIntereses, gbc, 9);

        // Comentarios
        lblComentarios = new JLabel("Comentarios:");
        txtComentarios = new JTextArea(3, 20);
        txtComentarios.setLineWrap(true);
        txtComentarios.setWrapStyleWord(true);
        scrollComentarios = new JScrollPane(txtComentarios);
        addFila(lblComentarios, scrollComentarios, gbc, 10);

        // Botones
        btnRegistrar = new JButton("Registrar");
        btnLimpiar = new JButton("Limpiar");
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnLimpiar);
        gbc.gridx = 0; gbc.gridy = 11; gbc.gridwidth = 2;
        add(panelBotones, gbc);
        gbc.gridwidth = 1;

        // Mensaje
        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0; gbc.gridy = 12; gbc.gridwidth = 2;
        add(lblMensaje, gbc);

        pack();
        setLocationRelativeTo(null);
    }

    private void addFila(JLabel label, JComponent campo, GridBagConstraints gbc, int fila) {
        gbc.gridx = 0; gbc.gridy = fila; gbc.weightx = 0;
        add(label, gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        add(campo, gbc);
    }

    private void configurarEventos() {
        btnRegistrar.addActionListener(e -> registrar());
        btnLimpiar.addActionListener(e -> limpiar());
    }

    private void registrar() {
        String nombre    = txtNombre.getText().trim();
        String apellido  = txtApellido.getText().trim();
        String email     = txtEmail.getText().trim();
        String telefono  = txtTelefono.getText().trim();
        String contrasena = new String(pfContrasena.getPassword()).trim();
        String pais      = (String) cbPais.getSelectedItem();
        boolean generoOk = rbMasculino.isSelected() || rbFemenino.isSelected();

        if (nombre.isEmpty()) {
            mostrarError("El campo Nombre no puede estar vacio.");
            txtNombre.requestFocus();
            return;
        }
        if (apellido.isEmpty()) {
            mostrarError("El campo Apellido no puede estar vacio.");
            txtApellido.requestFocus();
            return;
        }
        if (email.isEmpty()) {
            mostrarError("El campo Email no puede estar vacio.");
            txtEmail.requestFocus();
            return;
        }
        if (!email.matches("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$")) {
            mostrarError("El Email no tiene formato valido (ej: usuario@correo.com).");
            txtEmail.requestFocus();
            return;
        }
        if (telefono.isEmpty()) {
            mostrarError("El campo Telefono no puede estar vacio.");
            txtTelefono.requestFocus();
            return;
        }
        if (!telefono.matches("\\d{7,15}")) {
            mostrarError("El Telefono debe contener solo digitos (7-15 numeros).");
            txtTelefono.requestFocus();
            return;
        }
        if (contrasena.isEmpty()) {
            mostrarError("El campo Contrasena no puede estar vacio.");
            pfContrasena.requestFocus();
            return;
        }
        if (contrasena.length() < 6) {
            mostrarError("La Contrasena debe tener al menos 6 caracteres.");
            pfContrasena.requestFocus();
            return;
        }
        if (!generoOk) {
            mostrarError("Debe seleccionar un Genero.");
            return;
        }
        if ("-- Seleccione --".equals(pais)) {
            mostrarError("Debe seleccionar un Pais.");
            return;
        }
        if (!chkDeportes.isSelected() && !chkMusica.isSelected() && !chkTecnologia.isSelected()) {
            mostrarError("Debe seleccionar al menos un Interes.");
            return;
        }

        lblMensaje.setForeground(new Color(0, 150, 0));
        lblMensaje.setText("Cliente registrado correctamente: " + nombre + " " + apellido);
    }

    private void limpiar() {
        txtNombre.setText("");
        txtApellido.setText("");
        spinEdad.setValue(18);
        txtEmail.setText("");
        txtTelefono.setText("");
        pfContrasena.setText("");
        bgGenero.clearSelection();
        cbPais.setSelectedIndex(0);
        chkDeportes.setSelected(false);
        chkMusica.setSelected(false);
        chkTecnologia.setSelected(false);
        txtComentarios.setText("");
        lblMensaje.setText(" ");
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setForeground(Color.RED);
        lblMensaje.setText(mensaje);
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // usa look and feel por defecto
        }
        java.awt.EventQueue.invokeLater(() -> new RegistroCliente().setVisible(true));
    }
}
