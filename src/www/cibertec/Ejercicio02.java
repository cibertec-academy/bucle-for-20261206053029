package www.cibertec;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

// Ejercicio 02 · Reto alumno · Caso Rosita: tabla de precios
// Doña Rosa vende cuadernos: Standford S/ 6.50 · Alpha S/ 5.00 · Justus S/ 4.50 · Loro S/ 3.50.
// Para la marca elegida, muestra en el textArea el importe a pagar de 1 a 12 cuadernos:
//   - Importe compra = precio x cantidad.
//   - Con 12 cuadernos se aplica el descuento del 10%.
// Usa un for y los métodos obtenerPrecio y calcularDescuento (ya vienen abajo, de la Semana 4).
// ¡Hazlo como la tabla de multiplicar!
// La ventana ya está armada: solo programa el botón Tabla.
public class Ejercicio02 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblMarca;
	private JComboBox<String> cboMarca;
	private JButton btnTabla;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Ejercicio02 frame = new Ejercicio02();
			frame.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the frame.
	 */
	public Ejercicio02() {
		setTitle("Caja Rosita");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 420, 330);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblMarca = new JLabel("Marca");
		lblMarca.setBounds(10, 14, 80, 23);
		contentPane.add(lblMarca);

		cboMarca = new JComboBox<String>();
		cboMarca.setModel(new DefaultComboBoxModel<String>(new String[] {"Standford", "Alpha", "Justus", "Loro"}));
		cboMarca.setBounds(95, 14, 120, 23);
		contentPane.add(cboMarca);

		btnTabla = new JButton("Tabla");
		btnTabla.addActionListener(this);
		btnTabla.setBounds(270, 12, 120, 25);
		contentPane.add(btnTabla);

		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(270, 42, 120, 25);
		contentPane.add(btnBorrar);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 80, 380, 200);
		contentPane.add(scrollPane);

		textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
		scrollPane.setViewportView(textArea);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnTabla) {
			actionPerformedBtnTabla(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	protected void actionPerformedBtnTabla(ActionEvent e) {
		// Declaración de variables

		// Entrada de datos

		// Proceso de cálculo

		// Salida de resultados

	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboMarca.setSelectedIndex(0);
		textArea.setText("");
	}

	// Métodos de la Semana 4 (ya hechos): úsalos en el botón Tabla

	// Devuelve el precio de la marca: 0 Standford, 1 Alpha, 2 Justus, 3 Loro
	double obtenerPrecio(int marca) {
		switch (marca) {
		case 0:
			return 6.50;
		case 1:
			return 5.00;
		case 2:
			return 4.50;
		default:
			return 3.50;
		}
	}

	// Devuelve el descuento: 10% del importe si lleva 12 cuadernos o más
	double calcularDescuento(double importeCompra, int cantidad) {
		if (cantidad >= 12) {
			return importeCompra * 0.10;
		}
		return 0;
	}
}
