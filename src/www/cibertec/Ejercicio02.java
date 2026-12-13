package www.cibertec;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

// Ejercicio 02 · Reto alumno · Caso Rosita: los números pares
// Doña Rosa numera sus cuadernos. Ingresa una cantidad y muestra los números del 1 hasta esa cantidad. Con un for:
//   - Imprime cada número.
//   - Al final, muestra cuántos de esos números son pares (contador).
//   - Muestra la suma de todos esos números (acumulador).
// Ejemplo con 5: salen 1, 2, 3, 4, 5. Pares: 2 (el 2 y el 4). Suma: 1+2+3+4+5 = 15.
// Un número es par si i % 2 == 0. La ventana ya está armada: solo programa el botón Procesar.
public class Ejercicio02 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblCantidad;
	private JTextField txtCantidad;
	private JButton btnProcesar;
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

		lblCantidad = new JLabel("Cantidad");
		lblCantidad.setBounds(10, 14, 80, 23);
		contentPane.add(lblCantidad);

		txtCantidad = new JTextField();
		txtCantidad.setBounds(95, 14, 120, 23);
		contentPane.add(txtCantidad);
		txtCantidad.setColumns(10);

		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(270, 12, 120, 25);
		contentPane.add(btnProcesar);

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
		if (e.getSource() == btnProcesar) {
			actionPerformedBtnProcesar(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	protected void actionPerformedBtnProcesar(ActionEvent e) {
		// Declaración de variables

		// Entrada de datos

		// Proceso de cálculo

		// Salida de resultados

	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		txtCantidad.setText("");
		textArea.setText("");
		txtCantidad.requestFocus();
	}
}
