package edu.eam.ingesoft.fundamentos.producto.gui;

import edu.eam.ingesoft.fundamentos.producto.logica.Producto;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class ProductoGUI extends JFrame {
    
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JComboBox<String> cmbCategoria;
    private JTextField txtStock;
    private JTextField txtCantidad;
    private JTextArea txtResultados;
    private Producto productoActual;
    
    private static final Color PRIMARY_COLOR = new Color(41, 98, 255);
    private static final Color SUCCESS_COLOR = new Color(76, 175, 80);
    private static final Color WARNING_COLOR = new Color(255, 152, 0);
    private static final Color ERROR_COLOR = new Color(244, 67, 54);
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(33, 33, 33);
    private static final Color TEXT_SECONDARY = new Color(117, 117, 117);
    
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 28);
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font RESULT_FONT = new Font("Consolas", Font.PLAIN, 14);
    
    public ProductoGUI() {
        inicializarVentana();
        crearComponentes();
        setVisible(true);
    }
    
    private void inicializarVentana() {
        setTitle("Sistema de Gestión de Productos - Aurora Retail");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 700);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(700, 600));
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void crearComponentes() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        mainPanel.add(crearTitulo(), BorderLayout.NORTH);
        mainPanel.add(crearPanelCentral(), BorderLayout.CENTER);
        
        setContentPane(mainPanel);
    }
    
    private JPanel crearTitulo() {
        JPanel tituloPanel = new JPanel();
        tituloPanel.setBackground(BACKGROUND_COLOR);
        tituloPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JLabel titulo = new JLabel("Sistema de Gestión de Productos");
        titulo.setFont(TITLE_FONT);
        titulo.setForeground(PRIMARY_COLOR);
        tituloPanel.add(titulo);
        
        return tituloPanel;
    }
    
    private JPanel crearPanelCentral() {
        JPanel centralPanel = new JPanel(new GridBagLayout());
        centralPanel.setBackground(BACKGROUND_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(10, 0, 10, 0);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        centralPanel.add(crearFormularioProducto(), gbc);
        
        gbc.gridy = 1;
        centralPanel.add(crearFormularioVenta(), gbc);
        
        gbc.gridy = 2;
        centralPanel.add(crearBotones(), gbc);
        
        gbc.gridy = 3;
        gbc.weighty = 1.0;
        centralPanel.add(crearPanelResultados(), gbc);
        
        return centralPanel;
    }
    
    private JPanel crearFormularioProducto() {
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(CARD_COLOR);
        cardPanel.setBorder(createCardBorder("Datos del Producto"));
        cardPanel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 10, 8, 10);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        cardPanel.add(createLabel("Nombre del Producto:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        txtNombre = createTextField("Ingrese el nombre del producto");
        cardPanel.add(txtNombre, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        cardPanel.add(createLabel("Precio Unitario:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        txtPrecio = createTextField("0.00");
        cardPanel.add(txtPrecio, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        cardPanel.add(createLabel("Categoría:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        String[] categorias = {"Basica", "Silver", "Gold", "Platinum"};
        cmbCategoria = new JComboBox<>(categorias);
        cmbCategoria.setFont(LABEL_FONT);
        cmbCategoria.setPreferredSize(new Dimension(200, 35));
        cardPanel.add(cmbCategoria, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        cardPanel.add(createLabel("Stock Inicial:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        txtStock = createTextField("0");
        cardPanel.add(txtStock, gbc);
        
        return cardPanel;
    }
    
    private JPanel crearFormularioVenta() {
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(CARD_COLOR);
        cardPanel.setBorder(createCardBorder("Operación"));
        cardPanel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 10, 8, 10);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        cardPanel.add(createLabel("Cantidad:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        txtCantidad = createTextField("0");
        cardPanel.add(txtCantidad, gbc);
        
        return cardPanel;
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(TEXT_COLOR);
        return label;
    }
    
    private JTextField createTextField(String placeholder) {
        JTextField textField = new JTextField(20);
        textField.setFont(LABEL_FONT);
        textField.setPreferredSize(new Dimension(200, 35));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        textField.setText(placeholder);
        textField.setForeground(TEXT_SECONDARY);
        
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(TEXT_COLOR);
                }
                textField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText(placeholder);
                    textField.setForeground(TEXT_SECONDARY);
                }
                textField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
            }
        });
        
        return textField;
    }
    
    private JPanel crearBotones() {
        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        botonesPanel.setBackground(BACKGROUND_COLOR);
        
        JButton btnCrear = createButton("Crear Producto", PRIMARY_COLOR);
        btnCrear.addActionListener(e -> crearProducto());
        
        JButton btnCalcular = createButton("Calcular Precio", SUCCESS_COLOR);
        btnCalcular.addActionListener(e -> calcularPrecio());
        
        JButton btnVender = createButton("Vender", WARNING_COLOR);
        btnVender.addActionListener(e -> venderProducto());
        
        JButton btnRecargar = createButton("Recargar Stock", new Color(33, 150, 243));
        btnRecargar.addActionListener(e -> recargarStock());
        
        JButton btnLimpiar = createButton("Limpiar", new Color(158, 158, 158));
        btnLimpiar.addActionListener(e -> limpiarCampos());
        
        botonesPanel.add(btnCrear);
        botonesPanel.add(btnCalcular);
        botonesPanel.add(btnVender);
        botonesPanel.add(btnRecargar);
        botonesPanel.add(btnLimpiar);
        
        return botonesPanel;
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(140, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private JPanel crearPanelResultados() {
        JPanel resultadosPanel = new JPanel(new BorderLayout());
        resultadosPanel.setBackground(CARD_COLOR);
        resultadosPanel.setBorder(createCardBorder("Resultados"));
        
        txtResultados = new JTextArea();
        txtResultados.setFont(RESULT_FONT);
        txtResultados.setEditable(false);
        txtResultados.setBackground(new Color(250, 250, 250));
        txtResultados.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(txtResultados);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(224, 224, 224), 1));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        
        resultadosPanel.add(scrollPane, BorderLayout.CENTER);
        
        return resultadosPanel;
    }
    
    private Border createCardBorder(String title) {
        TitledBorder titledBorder = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            title,
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 16),
            PRIMARY_COLOR
        );
        
        return BorderFactory.createCompoundBorder(
            titledBorder,
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
    }
    
    private void crearProducto() {
        try {
            String nombre = getTextFieldValue(txtNombre, "Ingrese el nombre del producto");
            if (nombre.isEmpty()) {
                throw new Exception("Por favor ingrese el nombre del producto");
            }
            
            double precio = validarPrecio(getTextFieldValue(txtPrecio, "0.00"));
            String categoria = (String) cmbCategoria.getSelectedItem();
            int stock = validarStock(getTextFieldValue(txtStock, "0"));
            
            productoActual = new Producto(nombre, precio, categoria, stock);
            
            StringBuilder resultado = new StringBuilder();
            resultado.append("✅ Producto creado exitosamente!\n\n");
            resultado.append("📦 Nombre: ").append(productoActual.getNombre()).append("\n");
            resultado.append("💰 Precio: $").append(String.format("%.2f", productoActual.getPrecioUnitario())).append("\n");
            resultado.append("🏷️ Categoría: ").append(productoActual.getCategoria()).append("\n");
            resultado.append("📊 Stock inicial: ").append(productoActual.getStockDisponible()).append(" unidades");
            
            txtResultados.setForeground(SUCCESS_COLOR);
            txtResultados.setText(resultado.toString());
            
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }
    
    private void calcularPrecio() {
        try {
            if (productoActual == null) {
                throw new Exception("Primero debe crear un producto");
            }
            
            int cantidad = validarCantidad(getTextFieldValue(txtCantidad, "0"));
            double total = productoActual.calcularPrecioTotal(cantidad);
            
            StringBuilder resultado = new StringBuilder();
            resultado.append("💵 CÁLCULO DE PRECIO\n");
            resultado.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            resultado.append("📦 Producto: ").append(productoActual.getNombre()).append("\n");
            resultado.append("💰 Precio unitario: $").append(String.format("%.2f", productoActual.getPrecioUnitario())).append("\n");
            resultado.append("🏷️ Categoría: ").append(productoActual.getCategoria()).append("\n");
            resultado.append("📊 Cantidad solicitada: ").append(cantidad).append("\n");
            resultado.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            
            if (total > 0) {
                resultado.append("✅ TOTAL A PAGAR: $").append(String.format("%.2f", total));
                txtResultados.setForeground(SUCCESS_COLOR);
            } else {
                resultado.append("❌ No hay suficiente stock disponible");
                resultado.append("\n📊 Stock actual: ").append(productoActual.getStockDisponible());
                txtResultados.setForeground(ERROR_COLOR);
            }
            
            txtResultados.setText(resultado.toString());
            
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }
    
    private void venderProducto() {
        try {
            if (productoActual == null) {
                throw new Exception("Primero debe crear un producto");
            }
            
            int cantidad = validarCantidad(getTextFieldValue(txtCantidad, "0"));
            boolean vendido = productoActual.vender(cantidad);
            
            StringBuilder resultado = new StringBuilder();
            resultado.append("🛒 OPERACIÓN DE VENTA\n");
            resultado.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            
            if (vendido) {
                double total = productoActual.calcularPrecioTotal(cantidad);
                resultado.append("✅ Venta realizada exitosamente!\n\n");
                resultado.append("📦 Producto: ").append(productoActual.getNombre()).append("\n");
                resultado.append("📊 Cantidad vendida: ").append(cantidad).append("\n");
                resultado.append("💰 Total: $").append(String.format("%.2f", total)).append("\n");
                resultado.append("📊 Stock restante: ").append(productoActual.getStockDisponible());
                txtResultados.setForeground(SUCCESS_COLOR);
            } else {
                resultado.append("❌ Venta rechazada - Stock insuficiente\n\n");
                resultado.append("📊 Stock disponible: ").append(productoActual.getStockDisponible()).append("\n");
                resultado.append("📊 Cantidad solicitada: ").append(cantidad);
                txtResultados.setForeground(ERROR_COLOR);
            }
            
            txtResultados.setText(resultado.toString());
            
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }
    
    private void recargarStock() {
        try {
            if (productoActual == null) {
                throw new Exception("Primero debe crear un producto");
            }
            
            int cantidad = validarCantidad(getTextFieldValue(txtCantidad, "0"));
            productoActual.recargarStock(cantidad);
            
            StringBuilder resultado = new StringBuilder();
            resultado.append("📦 RECARGA DE STOCK\n");
            resultado.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            resultado.append("✅ Stock recargado exitosamente!\n\n");
            resultado.append("📦 Producto: ").append(productoActual.getNombre()).append("\n");
            resultado.append("➕ Cantidad agregada: ").append(cantidad).append("\n");
            resultado.append("📊 Stock actual: ").append(productoActual.getStockDisponible());
            
            txtResultados.setForeground(SUCCESS_COLOR);
            txtResultados.setText(resultado.toString());
            
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }
    
    private String getTextFieldValue(JTextField textField, String placeholder) {
        String text = textField.getText().trim();
        if (text.equals(placeholder)) {
            return "";
        }
        return text;
    }
    
    private double validarPrecio(String precioStr) throws Exception {
        if (precioStr.isEmpty()) {
            throw new Exception("El precio no puede estar vacío");
        }
        try {
            double precio = Double.parseDouble(precioStr);
            if (precio < 0) {
                throw new Exception("El precio no puede ser negativo");
            }
            return precio;
        } catch (NumberFormatException e) {
            throw new Exception("El precio debe ser un número válido");
        }
    }
    
    private int validarStock(String stockStr) throws Exception {
        if (stockStr.isEmpty()) {
            throw new Exception("El stock no puede estar vacío");
        }
        try {
            int stock = Integer.parseInt(stockStr);
            if (stock < 0) {
                throw new Exception("El stock no puede ser negativo");
            }
            return stock;
        } catch (NumberFormatException e) {
            throw new Exception("El stock debe ser un número entero válido");
        }
    }
    
    private int validarCantidad(String cantidadStr) throws Exception {
        if (cantidadStr.isEmpty()) {
            throw new Exception("La cantidad no puede estar vacía");
        }
        try {
            int cantidad = Integer.parseInt(cantidadStr);
            if (cantidad <= 0) {
                throw new Exception("La cantidad debe ser mayor a 0");
            }
            return cantidad;
        } catch (NumberFormatException e) {
            throw new Exception("La cantidad debe ser un número entero válido");
        }
    }
    
    private void limpiarCampos() {
        txtNombre.setText("Ingrese el nombre del producto");
        txtNombre.setForeground(TEXT_SECONDARY);
        txtPrecio.setText("0.00");
        txtPrecio.setForeground(TEXT_SECONDARY);
        cmbCategoria.setSelectedIndex(0);
        txtStock.setText("0");
        txtStock.setForeground(TEXT_SECONDARY);
        txtCantidad.setText("0");
        txtCantidad.setForeground(TEXT_SECONDARY);
        txtResultados.setText("");
        txtResultados.setForeground(TEXT_COLOR);
        productoActual = null;
    }
    
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductoGUI());
    }
}