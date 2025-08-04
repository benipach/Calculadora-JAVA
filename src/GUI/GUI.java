/*
 INTEGRANTES:
 Sambon Martin
 Mu;oz Kreimer Juan Ignacio
 Sivale Milton
 Pacheco Benicio
*/





package GUI;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import java.util.Arrays;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

public class GUI  {
	private JFrame frame;
	
	//barra lateral:
	

	
	private JPanel panelLateral;
	private JButton btnNormal;
	private JButton btnVectores;
	private JButton btnMatrices;
	private JButton btnSistema;	
	
	
	private JPanel panelModos;
	
	private JPanel panelNormal;
	private JPanel panelVectores;
	private JPanel panelMatrices;
	private JPanel panelSistema;
	
	//operaciones basicas
	private JTextField operacion;
	private JTextField ingresoYResultado;
	private JButton btnN7;
	private JButton btnAC;
	private JButton btnN4;
	private JButton btnDecimal;
	private JButton btnN1;
	private JButton btnN0;
	private JButton btnN2;
	private JButton btnN5;
	private JButton btnN8;
	private JButton btnC;
	private JButton btnSuma;
	private JButton btnIgual;
	private JButton btnN3;
	private JButton btnResta;
	private JButton btnMultiplicacion;
	private JButton btnN6;
	private JButton btnN9;
	private JButton btnDivision;
	private JButton btnPotencia;
	private JButton btnRaiz;
	private JLabel lblTextoHistorial;
	private JTextArea textAreaHistorial;
	private String operando1 = "";
	private String operando2 = "";
	private String operador = "";
	private boolean esperandoSegundoOperando = false;
	
	//Guardar historial (max 5)
	private java.util.List<String> historialOperaciones = new java.util.ArrayList<>();
	
	//vectores
	
	private JTextField textFieldPos1, textFieldPos2, textFieldPos3, textFieldPos4, textFieldPos5, textFieldPos6, textFieldPos7, textFieldPos18;
	private JTextField textFieldTamaño, textFieldEscalar;
	private JLabel lblNombreEnVectores, lblModoVectores, lblTamaño, lblEscalar;
	private JButton btnSumaVectores, btnRestaVectores, btnEscalarXVector, btnProductoEscalar, btnProductoVectorial, btnResolverVector;
	private JTextArea textAreaOpercion;
	private JButton btnBorrarVectores;
	private JTextField[] camposVector;
	private double[] vectorU;  //guardar el vector U
	private String operacionSeleccionada = "";  //guardar la operacion
	 
	
	//Sistemas
	private JTextField VALOR12X2;
	private JTextField VALOR22X2;
	private JTextField VALORDESPUESDEIGUAL12X2;
	private JTextField VALOR32X2;
	private JTextField VALOR42X2;
	private JTextField VALORDESPUESDEIGUAL22X2;
	private JTextField VALOR13X3;
	private JTextField VALOR23X3;
	private JTextField VALOR33X3;
	private JTextField VALORDESPUESDEIGUAL13X3;
	private JTextField VALORDESPUESDEIGUAL23X3;
	private JTextField VALOR43X3;
	private JTextField VALOR53X3;
	private JTextField VALOR63X3;
	private JTextField VALORDESPUESDEIGUAL33X3;
	private JTextField VALOR73X3;
	private JTextField VALOR83X3;
	private JTextField VALOR93X3;
	private JLabel lblNewLabel_4_1_1_4;
	private JLabel lblNewLabel_4_1_1_5;
	private JLabel lblNewLabel_4_1_1_6;
	private JButton RESOLVER3X3;
	
	//Matrices
    private JPanel contentPane;
    private JSpinner spinnerTamano;
    private JTextField escalarField;
    private JTextField[][] matrizA;
    private JTextField[][] matrizB;
    private JTextField[][] matrizResultado;
    private final int MAX_TAMS = 5;
    private String operacionSeleccionadaM = "Suma";
    

 private JSpinner   MSpinnerTamano;
 private JTextField MEscalarField;
 private JTextArea  MtextAreaOpMat;
 private String     MoperacionSeleccionadaM = "Suma";

 private JTextField[][] MmatrizA;
 private JTextField[][] MmatrizB;
 private JTextField[][] MmatrizResultado;

 private final int MAX_TAM = 5;
 private final int MIN_TAM = 2;
 
 private JTextArea textAreaOpMat;

	
	public GUI() {
		initialize();
	}
	public static void main(String[] args) {
	    EventQueue.invokeLater(() -> {
	        try {
	            new GUI();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    });
	}


	
	/**
	 * Initialize the contents of the frame.
	 */
	
	//parte2
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 473, 330);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		contentPane = new JPanel();
		contentPane.setLayout(null);
		frame.setContentPane(contentPane);

		
		
		//barra lateral
		panelLateral = new JPanel();
		panelLateral.setForeground(new Color(31, 31, 31));
		panelLateral.setBackground(new Color(31, 31, 31));
		panelLateral.setBounds(0, 0, 86, 291);
		frame.getContentPane().add(panelLateral);
		panelLateral.setLayout(null);
		
		btnNormal = new JButton("+ -");
		btnNormal.setForeground(new Color(34, 180, 85));
		btnNormal.setBackground(new Color(70, 70, 70));
		btnNormal.setBounds(10, 33, 66, 23);
		panelLateral.add(btnNormal);
		btnNormal.setFocusPainted(false);
		btnNormal.setBorderPainted(false); 
		
		btnVectores = new JButton("→");
		btnVectores.setForeground(new Color(34, 180, 85));
		btnVectores.setBackground(new Color(70, 70, 70));
		btnVectores.setBounds(10, 96, 66, 23);
		panelLateral.add(btnVectores);
		btnVectores.setFocusPainted(false);
		btnVectores.setBorderPainted(false); 
		
		btnMatrices = new JButton("[ ]");
		btnMatrices.setForeground(new Color(34, 180, 85));
		btnMatrices.setBackground(new Color(70, 70, 70));
		btnMatrices.setBounds(10, 161, 66, 23);
		panelLateral.add(btnMatrices);
		btnMatrices.setFocusPainted(false);
		btnMatrices.setBorderPainted(false); 
		
		btnSistema = new JButton("XYZ");
		btnSistema.setForeground(new Color(34, 180, 85));
		btnSistema.setBackground(new Color(70, 70, 70));
		btnSistema.setBounds(10, 225, 66, 23);
		panelLateral.add(btnSistema);
		btnSistema.setFocusPainted(false);
		btnSistema.setBorderPainted(false); 
		
		btnNormal.addActionListener(e -> cambiarModoYActualizar("Normal"));
		btnVectores.addActionListener(e -> cambiarModoYActualizar("Vectores"));
		btnMatrices.addActionListener(e -> cambiarModoYActualizar("Matrices"));
		btnSistema.addActionListener(e -> cambiarModoYActualizar("Sistema"));
		
		
		//panel central
		panelModos = new JPanel();
		panelModos.setBounds(85, 0, 379, 291);
		frame.getContentPane().add(panelModos);
		panelModos.setLayout(new CardLayout(0, 0));
		
		
		//paneles de cada funcion
		panelNormal = new JPanel();
		panelNormal.setLayout(null);
		
		
		//operaciones basicas
		panelNormal.setBackground(new Color(0, 0, 0));
		panelModos.add(panelNormal, "Normal");
		panelNormal.setLayout(null);
		
		JLabel NombreCalculadora = new JLabel("NeoCalc");
		NombreCalculadora.setForeground(Color.WHITE);
		NombreCalculadora.setHorizontalAlignment(SwingConstants.CENTER);
		NombreCalculadora.setBounds(145, 0, 71, 20);
		panelNormal.add(NombreCalculadora);
		
		operacion = new JTextField();
		operacion.setForeground(new Color(255, 255, 255));
		operacion.setBackground(new Color(70, 70, 70));
		operacion.setBounds(20, 27, 349, 20);
		panelNormal.add(operacion);
		operacion.setColumns(10);
		//bloquea para que el usuario lo edite o seleccione
		operacion.setEditable(false);
		operacion.setFocusable(false);
		
		
		ingresoYResultado = new JTextField();
		ingresoYResultado.setForeground(new Color(255, 255, 255));
		ingresoYResultado.setBackground(new Color(70, 70, 70));
		ingresoYResultado.setBounds(20, 47, 349, 53);
		panelNormal.add(ingresoYResultado);
		ingresoYResultado.setColumns(10);
		
		
		
		JLabel Modo = new JLabel("OPERACIONES BASICAS");
		Modo.setForeground(Color.WHITE);
		Modo.setBounds(20, 14, 142, 14);
		panelNormal.add(Modo);
		
		//botones
		btnN7 = new JButton("7");
		btnN7.setForeground(Color.WHITE);
		btnN7.setBackground(new Color(70, 70, 70));
		btnN7.setBounds(20, 139, 53, 33);
		panelNormal.add(btnN7);
		
		btnAC = new JButton("AC");
		btnAC.setBackground(new Color(70, 70, 70));
		btnAC.setForeground(new Color(34, 180, 85));
		btnAC.setBounds(20, 103, 53, 33);
		panelNormal.add(btnAC);
		
		btnN4 = new JButton("4");
		btnN4.setForeground(Color.WHITE);
		btnN4.setBackground(new Color(70, 70, 70));
		btnN4.setBounds(20, 175, 53, 33);
		panelNormal.add(btnN4);
		
		btnDecimal = new JButton(".");
		btnDecimal.setForeground(new Color(255, 255, 255));
		btnDecimal.setBackground(new Color(70, 70, 70));
		btnDecimal.setBounds(20, 247, 53, 33);
		panelNormal.add(btnDecimal);
		
		btnN1 = new JButton("1");
		btnN1.setForeground(Color.WHITE);
		btnN1.setBackground(new Color(70, 70, 70));
		btnN1.setBounds(20, 211, 53, 33);
		panelNormal.add(btnN1);
		
		btnN0 = new JButton("0");
		btnN0.setForeground(new Color(255, 255, 255));
		btnN0.setBackground(new Color(70, 70, 70));
		btnN0.setBounds(77, 247, 53, 33);
		panelNormal.add(btnN0);
		
		btnN2 = new JButton("2");
		btnN2.setForeground(Color.WHITE);
		btnN2.setBackground(new Color(70, 70, 70));
		btnN2.setBounds(77, 211, 53, 33);
		panelNormal.add(btnN2);
		
		btnN5 = new JButton("5");
		btnN5.setForeground(Color.WHITE);
		btnN5.setBackground(new Color(70, 70, 70));
		btnN5.setBounds(77, 175, 53, 33);
		panelNormal.add(btnN5);
		
		btnN8 = new JButton("8");
		btnN8.setForeground(Color.WHITE);
		btnN8.setBackground(new Color(70, 70, 70));
		btnN8.setBounds(77, 139, 53, 33);
		panelNormal.add(btnN8);
		
		btnC = new JButton("C");
		btnC.setForeground(new Color(34, 180, 85));
		btnC.setBackground(new Color(70, 70, 70));
		btnC.setBounds(77, 103, 53, 33);
		panelNormal.add(btnC);
		
		btnSuma = new JButton("+");
		btnSuma.setForeground(new Color(34, 180, 85));
		btnSuma.setBackground(new Color(70, 70, 70));
		btnSuma.setBounds(191, 247, 53, 33);
		panelNormal.add(btnSuma);
		
		btnIgual = new JButton("=");
		btnIgual.setForeground(new Color(242, 242, 242));
		btnIgual.setBackground(new Color(34, 180, 85));
		btnIgual.setBounds(134, 247, 53, 33);
		panelNormal.add(btnIgual);
		
		btnN3 = new JButton("3");
		btnN3.setForeground(Color.WHITE);
		btnN3.setBackground(new Color(70, 70, 70));
		btnN3.setBounds(134, 211, 53, 33);
		panelNormal.add(btnN3);
		
		btnResta = new JButton("-");
		btnResta.setForeground(new Color(34, 180, 85));
		btnResta.setBackground(new Color(70, 70, 70));
		btnResta.setBounds(191, 211, 53, 33);
		panelNormal.add(btnResta);
		
		btnMultiplicacion = new JButton("×");
		btnMultiplicacion.setForeground(new Color(34, 180, 85));
		btnMultiplicacion.setBackground(new Color(70, 70, 70));
		btnMultiplicacion.setBounds(191, 175, 53, 33);
		panelNormal.add(btnMultiplicacion);
		
		btnN6 = new JButton("6");
		btnN6.setForeground(Color.WHITE);
		btnN6.setBackground(new Color(70, 70, 70));
		btnN6.setBounds(134, 175, 53, 33);
		panelNormal.add(btnN6);
		
		btnN9 = new JButton("9");
		btnN9.setForeground(Color.WHITE);
		btnN9.setBackground(new Color(70, 70, 70));
		btnN9.setBounds(134, 139, 53, 33);
		panelNormal.add(btnN9);
		
		btnDivision = new JButton("÷");
		btnDivision.setForeground(new Color(34, 180, 85));
		btnDivision.setBackground(new Color(70, 70, 70));
		btnDivision.setBounds(191, 139, 53, 33);
		panelNormal.add(btnDivision);
		
		btnPotencia = new JButton("^");
		btnPotencia.setForeground(new Color(34, 180, 85));
		btnPotencia.setBackground(new Color(70, 70, 70));
		btnPotencia.setBounds(191, 103, 53, 33);
		panelNormal.add(btnPotencia);
		
		btnRaiz = new JButton("√");
		btnRaiz.setForeground(new Color(34, 180, 85));
		btnRaiz.setBackground(new Color(70, 70, 70));
		btnRaiz.setBounds(134, 103, 53, 33);
		panelNormal.add(btnRaiz);
		
		//eliminar cuadrado azul
		
		btnAC.setFocusPainted(false);
		btnC.setFocusPainted(false);
		btnN0.setFocusPainted(false);
		btnN1.setFocusPainted(false);
		btnN2.setFocusPainted(false);
		btnN3.setFocusPainted(false);
		btnN4.setFocusPainted(false);
		btnN5.setFocusPainted(false);
		btnN6.setFocusPainted(false);
		btnN7.setFocusPainted(false);
		btnN8.setFocusPainted(false);
		btnN9.setFocusPainted(false);
		btnDecimal.setFocusPainted(false);
		btnSuma.setFocusPainted(false);
		btnResta.setFocusPainted(false);
		btnMultiplicacion.setFocusPainted(false);
		btnDivision.setFocusPainted(false);
		btnPotencia.setFocusPainted(false);
		btnRaiz.setFocusPainted(false);
		btnIgual.setFocusPainted(false);
		//eliminar borde
		
		btnAC.setBorderPainted(false);
		btnC.setBorderPainted(false);
		btnN0.setBorderPainted(false);
		btnN1.setBorderPainted(false);
		btnN2.setBorderPainted(false);
		btnN3.setBorderPainted(false);
		btnN4.setBorderPainted(false);
		btnN5.setBorderPainted(false);
		btnN6.setBorderPainted(false);
		btnN7.setBorderPainted(false);
		btnN8.setBorderPainted(false);
		btnN9.setBorderPainted(false);
		btnDecimal.setBorderPainted(false);
		btnSuma.setBorderPainted(false);
		btnResta.setBorderPainted(false);
		btnMultiplicacion.setBorderPainted(false);
		btnDivision.setBorderPainted(false);
		btnPotencia.setBorderPainted(false);
		btnRaiz.setBorderPainted(false);
		btnIgual.setBorderPainted(false);
		
		lblTextoHistorial = new JLabel("HISTORIAL");
		lblTextoHistorial.setForeground(new Color(255, 255, 255));
		lblTextoHistorial.setHorizontalAlignment(SwingConstants.CENTER);
		lblTextoHistorial.setBounds(280, 111, 61, 14);
		panelNormal.add(lblTextoHistorial);
		
		textAreaHistorial = new JTextArea();
		textAreaHistorial.setForeground(new Color(34, 180, 85));
		textAreaHistorial.setBackground(new Color(70, 70, 70));
		textAreaHistorial.setBounds(254, 139, 115, 141);
		panelNormal.add(textAreaHistorial);
		
		//botones numericos y decimal:
		
		btnN0.addActionListener(e -> ingresarNumero("0"));
		btnN1.addActionListener(e -> ingresarNumero("1"));
		btnN2.addActionListener(e -> ingresarNumero("2"));
		btnN3.addActionListener(e -> ingresarNumero("3"));
		btnN4.addActionListener(e -> ingresarNumero("4"));
		btnN5.addActionListener(e -> ingresarNumero("5"));
		btnN6.addActionListener(e -> ingresarNumero("6"));
		btnN7.addActionListener(e -> ingresarNumero("7"));
		btnN8.addActionListener(e -> ingresarNumero("8"));
		btnN9.addActionListener(e -> ingresarNumero("9"));
		btnDecimal.addActionListener(e -> ingresarNumero("."));
		//boton de operaciones
		
		btnSuma.addActionListener(e -> ingresarOperador("+"));
		btnResta.addActionListener(e -> ingresarOperador("-"));
		btnMultiplicacion.addActionListener(e -> ingresarOperador("×"));
		btnDivision.addActionListener(e -> ingresarOperador("÷"));
		btnPotencia.addActionListener(e -> ingresarOperador("^"));
		btnRaiz.addActionListener(e -> {
		    operador = "√";
		    esperandoSegundoOperando = false;
		    operacion.setText("√" + ingresoYResultado.getText());
		    ingresoYResultado.setText("");
		});
		//igual y borrar
		
		btnIgual.addActionListener(e -> calcularResultado());
		btnAC.addActionListener(e -> borrarTodo());
		btnC.addActionListener(e -> borrarUltimoIngreso());
		
		//vectores
		panelVectores = new JPanel();
		panelVectores.setBackground(new Color(0, 0, 0));
		panelModos.add(panelVectores, "Vectores");
		panelVectores.setLayout(null);
		
		lblNombreEnVectores = new JLabel("NeoCalc");
		lblNombreEnVectores.setForeground(new Color(255, 255, 255));
		lblNombreEnVectores.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreEnVectores.setBounds(146, 0, 65, 14);
		panelVectores.add(lblNombreEnVectores);
		
		lblModoVectores = new JLabel("OPERACIONES CON VECTORES");
		lblModoVectores.setForeground(new Color(255, 255, 255));
		lblModoVectores.setBounds(10, 23, 194, 14);
		panelVectores.add(lblModoVectores);
		
		textFieldPos1 = new JTextField();
		textFieldPos1.setForeground(new Color(255, 255, 255));
		textFieldPos1.setBackground(new Color(70, 70, 70));
		textFieldPos1.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldPos1.setText("1");
		textFieldPos1.setBounds(10, 128, 35, 20);
		panelVectores.add(textFieldPos1);
		textFieldPos1.setColumns(10);
		
		textFieldPos2 = new JTextField();
		textFieldPos2.setForeground(new Color(255, 255, 255));
		textFieldPos2.setBackground(new Color(70, 70, 70));
		textFieldPos2.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldPos2.setText("2");
		textFieldPos2.setColumns(10);
		textFieldPos2.setBounds(55, 128, 35, 20);
		panelVectores.add(textFieldPos2);
		
		textFieldPos3 = new JTextField();
		textFieldPos3.setForeground(new Color(255, 255, 255));
		textFieldPos3.setBackground(new Color(70, 70, 70));
		textFieldPos3.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldPos3.setText("3");
		textFieldPos3.setColumns(10);
		textFieldPos3.setBounds(100, 128, 35, 20);
		panelVectores.add(textFieldPos3);
		
		textFieldPos4 = new JTextField();
		textFieldPos4.setForeground(new Color(255, 255, 255));
		textFieldPos4.setBackground(new Color(70, 70, 70));
		textFieldPos4.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldPos4.setText("4");
		textFieldPos4.setColumns(10);
		textFieldPos4.setBounds(146, 128, 35, 20);
		panelVectores.add(textFieldPos4);
		
		textFieldPos5 = new JTextField();
		textFieldPos5.setForeground(new Color(255, 255, 255));
		textFieldPos5.setBackground(new Color(70, 70, 70));
		textFieldPos5.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldPos5.setText("5");
		textFieldPos5.setColumns(10);
		textFieldPos5.setBounds(191, 128, 35, 20);
		panelVectores.add(textFieldPos5);
		
		textFieldPos6 = new JTextField();
		textFieldPos6.setForeground(new Color(255, 255, 255));
		textFieldPos6.setBackground(new Color(70, 70, 70));
		textFieldPos6.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldPos6.setText("6");
		textFieldPos6.setColumns(10);
		textFieldPos6.setBounds(236, 128, 35, 20);
		panelVectores.add(textFieldPos6);
		
		textFieldPos7 = new JTextField();
		textFieldPos7.setForeground(new Color(255, 255, 255));
		textFieldPos7.setBackground(new Color(70, 70, 70));
		textFieldPos7.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldPos7.setText("7");
		textFieldPos7.setColumns(10);
		textFieldPos7.setBounds(281, 128, 35, 20);
		panelVectores.add(textFieldPos7);
		
		textFieldPos18 = new JTextField();
		textFieldPos18.setForeground(new Color(255, 255, 255));
		textFieldPos18.setBackground(new Color(70, 70, 70));
		textFieldPos18.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldPos18.setText("8");
		textFieldPos18.setColumns(10);
		textFieldPos18.setBounds(326, 128, 35, 20);
		panelVectores.add(textFieldPos18);
		
		btnSumaVectores = new JButton("u+v");
		btnSumaVectores.setForeground(new Color(34, 180, 85));
		btnSumaVectores.setBackground(new Color(70, 70, 70));
		btnSumaVectores.setBounds(10, 177, 65, 31);
		panelVectores.add(btnSumaVectores);
		
		btnRestaVectores = new JButton("u−v");
		btnRestaVectores.setForeground(new Color(34, 180, 85));
		btnRestaVectores.setBackground(new Color(70, 70, 70));
		btnRestaVectores.setBounds(10, 214, 65, 31);
		panelVectores.add(btnRestaVectores);
		
		btnEscalarXVector = new JButton("λv");
		btnEscalarXVector.setForeground(new Color(34, 180, 85));
		btnEscalarXVector.setBackground(new Color(70, 70, 70));
		btnEscalarXVector.setBounds(295, 177, 66, 31);
		panelVectores.add(btnEscalarXVector);
		
		btnProductoEscalar = new JButton("u⋅v");
		btnProductoEscalar.setForeground(new Color(34, 180, 85));
		btnProductoEscalar.setBackground(new Color(70, 70, 70));
		btnProductoEscalar.setBounds(296, 216, 65, 31);
		panelVectores.add(btnProductoEscalar);
		
		btnProductoVectorial = new JButton("u×v");
		btnProductoVectorial.setForeground(new Color(34, 180, 85));
		btnProductoVectorial.setBackground(new Color(70, 70, 70));
		btnProductoVectorial.setBounds(10, 253, 65, 31);
		panelVectores.add(btnProductoVectorial);
		
		textFieldTamaño = new JTextField();
		textFieldTamaño.setBackground(new Color(70, 70, 70));
		textFieldTamaño.setForeground(new Color(255, 255, 255));
		textFieldTamaño.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldTamaño.setText("8");
		textFieldTamaño.setBounds(85, 190, 65, 20);
		panelVectores.add(textFieldTamaño);
		textFieldTamaño.setColumns(10);
		
		lblTamaño = new JLabel("TAMAÑO");
		lblTamaño.setForeground(new Color(255, 255, 255));
		lblTamaño.setBounds(85, 165, 65, 14);
		panelVectores.add(lblTamaño);
		
		textAreaOpercion = new JTextArea();
		textAreaOpercion.setForeground(new Color(255, 255, 255));
		textAreaOpercion.setTabSize(10);
		textAreaOpercion.setBackground(new Color(70, 70, 70));
		textAreaOpercion.setBounds(10, 38, 351, 62);
		panelVectores.add(textAreaOpercion);
		
		textFieldEscalar = new JTextField();
		textFieldEscalar.setBackground(new Color(70, 70, 70));
		textFieldEscalar.setForeground(new Color(255, 255, 255));
		textFieldEscalar.setText("0");
		textFieldEscalar.setHorizontalAlignment(SwingConstants.CENTER);
		textFieldEscalar.setBounds(220, 188, 65, 20);
		panelVectores.add(textFieldEscalar);
		textFieldEscalar.setColumns(10);
		
		lblEscalar = new JLabel("ESCALAR");
		lblEscalar.setForeground(new Color(255, 255, 255));
		lblEscalar.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEscalar.setBounds(201, 163, 65, 14);
		panelVectores.add(lblEscalar);
		
		btnResolverVector = new JButton("=");
		btnResolverVector.setForeground(new Color(242, 242, 242));
		btnResolverVector.setBackground(new Color(34, 180, 85));
		btnResolverVector.setBounds(296, 253, 65, 31);
		panelVectores.add(btnResolverVector);
		
		btnBorrarVectores = new JButton("AC");
		btnBorrarVectores.setForeground(new Color(34, 180, 85));
		btnBorrarVectores.setFocusPainted(false);
		btnBorrarVectores.setBorderPainted(false);
		btnBorrarVectores.setBackground(new Color(70, 70, 70));
		btnBorrarVectores.setBounds(161, 253, 65, 31);
		panelVectores.add(btnBorrarVectores);
		
		//eliminar cuadro azul y borde
		
		btnSumaVectores.setFocusPainted(false);
		btnSumaVectores.setBorderPainted(false);
		btnRestaVectores.setFocusPainted(false);
		btnRestaVectores.setBorderPainted(false);
		btnEscalarXVector.setFocusPainted(false);
		btnEscalarXVector.setBorderPainted(false);
		btnProductoEscalar.setFocusPainted(false);
		btnProductoEscalar.setBorderPainted(false);
		btnProductoVectorial.setFocusPainted(false);
		btnProductoVectorial.setBorderPainted(false);
		btnResolverVector.setFocusPainted(false);
		btnResolverVector.setBorderPainted(false);
				
		btnBorrarVectores.setFocusPainted(false);
		btnBorrarVectores.setBorderPainted(false);
		
		//funcion de cada boton
		
		camposVector = new JTextField[] {
			    textFieldPos1, textFieldPos2, textFieldPos3, textFieldPos4,
			    textFieldPos5, textFieldPos6, textFieldPos7, textFieldPos18
			};
		
		textFieldTamaño.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        actualizarCamposVector();
		    }
		});
		//para abrir la ventana design comentar desde aca

		btnSumaVectores.addActionListener(e -> {
		    guardarVectorU();
		    operacionSeleccionada = "+";
		    mostrarOperacionEnCurso();
		});
		btnRestaVectores.addActionListener(e -> {
		    guardarVectorU();
		    operacionSeleccionada = "-";
		    mostrarOperacionEnCurso();
		});
		btnProductoVectorial.addActionListener(e -> {
		    guardarVectorU();
		    operacionSeleccionada = "x";
		    mostrarOperacionEnCurso();
		});
		btnProductoEscalar.addActionListener(e -> {
		    guardarVectorU();
		    operacionSeleccionada = "⋅";
		    mostrarOperacionEnCurso();
		});
		btnEscalarXVector.addActionListener(e -> {
		    guardarVectorU();
		    operacionSeleccionada = "λv";
		    mostrarOperacionEnCurso();
		});
		btnResolverVector.addActionListener(e -> {
		    try {
		        if (vectorU == null) {
		            JOptionPane.showMessageDialog(null, "Primero ingrese el primer vector y seleccione operación.");
		            return;
		        }
		        int tamaño = Integer.parseInt(textFieldTamaño.getText());
		        double[] vectorV = new double[tamaño];
		        double[] resultadoVector = new double[tamaño];
		        double resultadoEscalar = 0;
		        // Para operaciones que requieren vector V, leer campos, para escalar por vector no
		        if (!operacionSeleccionada.equals("λv")) {
		            for (int i = 0; i < tamaño; i++) {
		                vectorV[i] = Double.parseDouble(camposVector[i].getText());
		            }
		        }
		        switch (operacionSeleccionada) {
		            case "+":
		                for (int i = 0; i < tamaño; i++) {
		                    resultadoVector[i] = vectorU[i] + vectorV[i];
		                }
		                textAreaOpercion.setText(arrayAString(vectorU) + " + " + arrayAString(vectorV));
		                mostrarResultadoVector(resultadoVector, tamaño);
		                vectorU = resultadoVector;
		                break;
		            case "-":
		                for (int i = 0; i < tamaño; i++) {
		                    resultadoVector[i] = vectorU[i] - vectorV[i];
		                }
		                textAreaOpercion.setText(arrayAString(vectorU) + " - " + arrayAString(vectorV));
		                mostrarResultadoVector(resultadoVector, tamaño);
		                vectorU = resultadoVector;
		                break;
		            case "x":
		                if (tamaño != 3) {
		                    JOptionPane.showMessageDialog(null, "Producto vectorial sólo para tamaño 3.");
		                    return;
		                }
		                resultadoVector[0] = vectorU[1]*vectorV[2] - vectorU[2]*vectorV[1];
		                resultadoVector[1] = vectorU[2]*vectorV[0] - vectorU[0]*vectorV[2];
		                resultadoVector[2] = vectorU[0]*vectorV[1] - vectorU[1]*vectorV[0];
		                textAreaOpercion.setText(arrayAString(vectorU) + " × " + arrayAString(vectorV));
		                mostrarResultadoVector(resultadoVector, tamaño);
		                vectorU = resultadoVector;
		                break;
		            case "⋅":
		                for (int i = 0; i < tamaño; i++) {
		                    resultadoEscalar += vectorU[i] * vectorV[i];
		                }
		                textAreaOpercion.setText(arrayAString(vectorU) + " ⋅ " + arrayAString(vectorV) + " = " + resultadoEscalar);
		                textFieldEscalar.setText(String.valueOf(resultadoEscalar));
		                limpiarCamposVector();
		                vectorU = new double[tamaño]; // reset vectorU para evitar errores
		                break;
		            case "λv":
		                double escalar = Double.parseDouble(textFieldEscalar.getText());
		                for (int i = 0; i < tamaño; i++) {
		                    resultadoVector[i] = escalar * vectorU[i];
		                }
		                textAreaOpercion.setText(escalar + " × " + arrayAString(vectorU));
		                mostrarResultadoVector(resultadoVector, tamaño);
		                vectorU = resultadoVector;
		                break;
		            default:
		                JOptionPane.showMessageDialog(null, "Seleccione una operación primero.");
		        }
		    } catch (NumberFormatException ex) {
		        JOptionPane.showMessageDialog(null, "Ingrese números válidos en los campos.");
		    }
		});

//hasta aca
		
		
		btnBorrarVectores.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        // Limpiar todos los campos de texto de vectores
		        for (JTextField campo : camposVector) {
		            campo.setText("");
		        }
		        // Limpiar tamaño, escalar y área de operación
		        textFieldTamaño.setText("8");  // o valor por defecto que quieras
		        textFieldEscalar.setText("0");
		        textAreaOpercion.setText("");
		       
		        // Resetear vector almacenado y operación
		        vectorU = null;
		        operacionSeleccionada = "";
		       
		        // Habilitar todos los campos (en caso de que alguno estuviera deshabilitado)
		        for (JTextField campo : camposVector) {
		            campo.setEnabled(true);
		        }
		    }
		});
		
		//Matrices
		panelMatrices = new JPanel();
		panelMatrices.setBounds(0, 0, 379, 291);
		panelMatrices.setBackground(new Color(0, 0, 0));
		panelMatrices.setLayout(null);
		panelModos.add(panelMatrices, "Matrices");

		// cabecera
		JLabel lblNombreMatriz = new JLabel("NeoCalc");
		lblNombreMatriz.setForeground(new Color(255, 255, 255));
		lblNombreMatriz.setBounds(138, 0, 60, 14);
		panelMatrices.add(lblNombreMatriz);
		JLabel lblModoMatrices = new JLabel("OPERACIONES CON MATRICES");
		lblModoMatrices.setForeground(new Color(255, 255, 255));
		lblModoMatrices.setBounds(10, 25, 195, 14);
		panelMatrices.add(lblModoMatrices);

		// selector de tamaño 2–5
		MSpinnerTamano = new JSpinner(new SpinnerNumberModel(3, MIN_TAM, MAX_TAM, 1));
		MSpinnerTamano.setForeground(new Color(255, 255, 255));
		MSpinnerTamano.setBackground(new Color(34, 180, 85));
		MSpinnerTamano.setBounds(30, 45, 50, 25);
		panelMatrices.add(MSpinnerTamano);
		JLabel lblMTamaño = new JLabel("Tamaño:");
		lblMTamaño.setForeground(new Color(255, 255, 255));
		lblMTamaño.setBounds(90, 45, 60, 25);
		panelMatrices.add(lblMTamaño);

		// campo escalar λ
		JLabel lblMEscalar = new JLabel("λ:");
		lblMEscalar.setForeground(new Color(255, 255, 255));
		lblMEscalar.setBounds(160, 45, 20, 25);
		panelMatrices.add(lblMEscalar);
		MEscalarField = new JTextField("1");
		MEscalarField.setBackground(new Color(34, 180, 85));
		MEscalarField.setForeground(new Color(255, 255, 255));
		MEscalarField.setBounds(180, 45, 50, 25);
		panelMatrices.add(MEscalarField);

		// combo de operaciones
		JComboBox<String> comboMOpMat = new JComboBox<>(new String[]{
		    "Suma","Resta","Multiplicación Escalar","Multiplicación",
		    "Determinante","Transpuesta","Inversa","División"
		});
		comboMOpMat.setBackground(new Color(70, 70, 70));
		comboMOpMat.setForeground(new Color(34, 180, 85));
		comboMOpMat.setBounds(250, 45, 130, 25);
		comboMOpMat.addActionListener(e ->
		    MoperacionSeleccionadaM = (String) comboMOpMat.getSelectedItem()
		);
		panelMatrices.add(comboMOpMat);

		// botón Calcular
		JButton btnMCalcular = new JButton("=");
		btnMCalcular.setForeground(new Color(255, 255, 255));
		btnMCalcular.setBackground(new Color(34, 180, 85));
		btnMCalcular.setBounds(250, 20, 80, 25);
		btnMCalcular.addActionListener(e -> realizarOperacionM());
		panelMatrices.add(btnMCalcular);

		// área de log de operación
		MtextAreaOpMat = new JTextArea();
		MtextAreaOpMat.setForeground(new Color(255, 255, 255));
		MtextAreaOpMat.setBounds(10, 75, 360, 20);
		MtextAreaOpMat.setEditable(false);
		MtextAreaOpMat.setBackground(new Color(70, 70, 70));
		panelMatrices.add(MtextAreaOpMat);

		// inicializo arreglos y campos
		MmatrizA        = new JTextField[MAX_TAM][MAX_TAM];
		MmatrizB        = new JTextField[MAX_TAM][MAX_TAM];
		MmatrizResultado= new JTextField[MAX_TAM][MAX_TAM];
		crearCamposMatricesM();
		actualizarVisibilidadMatricesM();

		// refrescar al cambiar tamaño
		MSpinnerTamano.addChangeListener(e -> actualizarVisibilidadMatricesM());
		
         
		
		//Sistema de ecuaciones
		panelSistema = new JPanel();
		panelSistema.setForeground(new Color(255, 255, 255));
		panelSistema.setBackground(new Color(0, 0, 0));
		panelModos.add(panelSistema, "Sistema");
		panelSistema.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("SISTEMA DE ECUACIONES");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setBounds(10, 22, 194, 14);
		panelSistema.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("NeoCalc");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setBounds(136, 0, 74, 14);
		panelSistema.add(lblNewLabel_3);
		
		VALOR12X2 = new JTextField();
		VALOR12X2.setForeground(new Color(0, 0, 0));
		VALOR12X2.setBackground(new Color(255, 255, 255));
		VALOR12X2.setBounds(10, 75, 30, 30);
		panelSistema.add(VALOR12X2);
		VALOR12X2.setColumns(10);
		
		VALOR22X2 = new JTextField();
		VALOR22X2.setForeground(new Color(0, 0, 0));
		VALOR22X2.setBackground(new Color(255, 255, 255));
		VALOR22X2.setColumns(10);
		VALOR22X2.setBounds(47, 75, 30, 30);
		panelSistema.add(VALOR22X2);
		
		VALORDESPUESDEIGUAL12X2 = new JTextField();
		VALORDESPUESDEIGUAL12X2.setForeground(new Color(0, 0, 0));
		VALORDESPUESDEIGUAL12X2.setBackground(new Color(255, 255, 255));
		VALORDESPUESDEIGUAL12X2.setColumns(10);
		VALORDESPUESDEIGUAL12X2.setBounds(103, 75, 30, 30);
		panelSistema.add(VALORDESPUESDEIGUAL12X2);
		
		JLabel lblNewLabel_4 = new JLabel("=");
		lblNewLabel_4.setForeground(new Color(255, 255, 255));
		lblNewLabel_4.setBackground(new Color(34, 180, 85));
		lblNewLabel_4.setBounds(87, 83, 46, 14);
		panelSistema.add(lblNewLabel_4);
		
		VALOR32X2 = new JTextField();
		VALOR32X2.setForeground(new Color(0, 0, 0));
		VALOR32X2.setBackground(new Color(255, 255, 255));
		VALOR32X2.setColumns(10);
		VALOR32X2.setBounds(10, 116, 30, 30);
		panelSistema.add(VALOR32X2);
		
		VALOR42X2 = new JTextField();
		VALOR42X2.setForeground(new Color(0, 0, 0));
		VALOR42X2.setBackground(new Color(255, 255, 255));
		VALOR42X2.setColumns(10);
		VALOR42X2.setBounds(47, 116, 30, 30);
		panelSistema.add(VALOR42X2);
		
		JLabel lblNewLabel_4_1 = new JLabel("=");
		lblNewLabel_4_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_1.setBackground(new Color(255, 255, 255));
		lblNewLabel_4_1.setBounds(87, 124, 46, 14);
		panelSistema.add(lblNewLabel_4_1);
		
		VALORDESPUESDEIGUAL22X2 = new JTextField();
		VALORDESPUESDEIGUAL22X2.setForeground(new Color(0, 0, 0));
		VALORDESPUESDEIGUAL22X2.setBackground(new Color(255, 255, 255));
		VALORDESPUESDEIGUAL22X2.setColumns(10);
		VALORDESPUESDEIGUAL22X2.setBounds(103, 116, 30, 30);
		panelSistema.add(VALORDESPUESDEIGUAL22X2);
		
		JLabel lblNewLabel_4_1_1 = new JLabel("X");
		lblNewLabel_4_1_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_1_1.setBounds(20, 157, 46, 14);
		panelSistema.add(lblNewLabel_4_1_1);
		
		JLabel lblNewLabel_4_1_1_1 = new JLabel("Y");
		lblNewLabel_4_1_1_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_1_1_1.setBounds(57, 157, 46, 14);
		panelSistema.add(lblNewLabel_4_1_1_1);
		
		JLabel lblNewLabel_4_1_1_2 = new JLabel("2x2");
		lblNewLabel_4_1_1_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_1_1_2.setBounds(47, 47, 46, 14);
		panelSistema.add(lblNewLabel_4_1_1_2);
		
		VALOR13X3 = new JTextField();
		VALOR13X3.setForeground(new Color(0, 0, 0));
		VALOR13X3.setBackground(new Color(255, 255, 255));
		VALOR13X3.setColumns(10);
		VALOR13X3.setBounds(180, 75, 30, 30);
		panelSistema.add(VALOR13X3);
		
		VALOR23X3 = new JTextField();
		VALOR23X3.setForeground(new Color(0, 0, 0));
		VALOR23X3.setBackground(new Color(255, 255, 255));
		VALOR23X3.setColumns(10);
		VALOR23X3.setBounds(220, 75, 30, 30);
		panelSistema.add(VALOR23X3);
		
		VALOR33X3 = new JTextField();
		VALOR33X3.setForeground(new Color(0, 0, 0));
		VALOR33X3.setBackground(new Color(255, 255, 255));
		VALOR33X3.setColumns(10);
		VALOR33X3.setBounds(260, 75, 30, 30);
		panelSistema.add(VALOR33X3);
		
		JLabel lblNewLabel_4_2 = new JLabel("=");
		lblNewLabel_4_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_2.setBackground(new Color(255, 255, 255));
		lblNewLabel_4_2.setBounds(300, 83, 46, 14);
		panelSistema.add(lblNewLabel_4_2);
		
		VALORDESPUESDEIGUAL13X3 = new JTextField();
		VALORDESPUESDEIGUAL13X3.setForeground(new Color(255, 255, 255));
		VALORDESPUESDEIGUAL13X3.setBackground(new Color(255, 255, 255));
		VALORDESPUESDEIGUAL13X3.setColumns(10);
		VALORDESPUESDEIGUAL13X3.setBounds(316, 75, 30, 30);
		panelSistema.add(VALORDESPUESDEIGUAL13X3);
		
		VALORDESPUESDEIGUAL23X3 = new JTextField();
		VALORDESPUESDEIGUAL23X3.setForeground(new Color(0, 0, 0));
		VALORDESPUESDEIGUAL23X3.setBackground(new Color(255, 255, 255));
		VALORDESPUESDEIGUAL23X3.setColumns(10);
		VALORDESPUESDEIGUAL23X3.setBounds(316, 116, 30, 30);
		panelSistema.add(VALORDESPUESDEIGUAL23X3);
		
		VALOR43X3 = new JTextField();
		VALOR43X3.setForeground(new Color(0, 0, 0));
		VALOR43X3.setBackground(new Color(255, 255, 255));
		VALOR43X3.setColumns(10);
		VALOR43X3.setBounds(180, 116, 30, 30);
		panelSistema.add(VALOR43X3);
		
		VALOR53X3 = new JTextField();
		VALOR53X3.setForeground(new Color(0, 0, 0));
		VALOR53X3.setBackground(new Color(255, 255, 255));
		VALOR53X3.setColumns(10);
		VALOR53X3.setBounds(220, 116, 30, 30);
		panelSistema.add(VALOR53X3);
		
		VALOR63X3 = new JTextField();
		VALOR63X3.setForeground(new Color(0, 0, 0));
		VALOR63X3.setBackground(new Color(255, 255, 255));
		VALOR63X3.setColumns(10);
		VALOR63X3.setBounds(260, 116, 30, 30);
		panelSistema.add(VALOR63X3);
		
		JLabel lblNewLabel_4_2_1 = new JLabel("=");
		lblNewLabel_4_2_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_2_1.setBackground(new Color(34, 180, 85));
		lblNewLabel_4_2_1.setBounds(300, 124, 46, 14);
		panelSistema.add(lblNewLabel_4_2_1);
		
		VALORDESPUESDEIGUAL33X3 = new JTextField();
		VALORDESPUESDEIGUAL33X3.setForeground(new Color(0, 0, 0));
		VALORDESPUESDEIGUAL33X3.setBackground(new Color(255, 255, 255));
		VALORDESPUESDEIGUAL33X3.setColumns(10);
		VALORDESPUESDEIGUAL33X3.setBounds(316, 157, 30, 30);
		panelSistema.add(VALORDESPUESDEIGUAL33X3);
		
		VALOR73X3 = new JTextField();
		VALOR73X3.setForeground(new Color(0, 0, 0));
		VALOR73X3.setBackground(new Color(255, 255, 255));
		VALOR73X3.setColumns(10);
		VALOR73X3.setBounds(180, 157, 30, 30);
		panelSistema.add(VALOR73X3);
		
		VALOR83X3 = new JTextField();
		VALOR83X3.setForeground(new Color(0, 0, 0));
		VALOR83X3.setBackground(new Color(255, 255, 255));
		VALOR83X3.setColumns(10);
		VALOR83X3.setBounds(220, 157, 30, 30);
		panelSistema.add(VALOR83X3);
		
		VALOR93X3 = new JTextField();
		VALOR93X3.setForeground(new Color(0, 0, 0));
		VALOR93X3.setBackground(new Color(255, 255, 255));
		VALOR93X3.setColumns(10);
		VALOR93X3.setBounds(260, 157, 30, 30);
		panelSistema.add(VALOR93X3);
		
		JLabel lblNewLabel_4_2_2 = new JLabel("=");
		lblNewLabel_4_2_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_2_2.setBackground(new Color(34, 180, 85));
		lblNewLabel_4_2_2.setBounds(300, 165, 46, 14);
		panelSistema.add(lblNewLabel_4_2_2);
		
		JLabel lblNewLabel_4_1_1_3 = new JLabel("Y");
		lblNewLabel_4_1_1_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_1_1_3.setBounds(230, 198, 46, 14);
		panelSistema.add(lblNewLabel_4_1_1_3);
		
		lblNewLabel_4_1_1_4 = new JLabel("Z");
		lblNewLabel_4_1_1_4.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_1_1_4.setBounds(270, 198, 46, 14);
		panelSistema.add(lblNewLabel_4_1_1_4);
		
		lblNewLabel_4_1_1_5 = new JLabel("X");
		lblNewLabel_4_1_1_5.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_1_1_5.setBounds(190, 198, 46, 14);
		panelSistema.add(lblNewLabel_4_1_1_5);
		
		lblNewLabel_4_1_1_6 = new JLabel("3X3");
		lblNewLabel_4_1_1_6.setForeground(new Color(255, 255, 255));
		lblNewLabel_4_1_1_6.setBounds(230, 47, 46, 14);
		panelSistema.add(lblNewLabel_4_1_1_6);
		
		JLabel resultadox2x2 = new JLabel("X =");
		resultadox2x2.setBackground(new Color(34, 180, 85));
		resultadox2x2.setForeground(new Color(34, 180, 85));
		resultadox2x2.setBounds(10, 198, 67, 30);
		panelSistema.add(resultadox2x2);
		
		JLabel resultadoY = new JLabel("Y =");
		resultadoY.setForeground(new Color(34, 180, 85));
		resultadoY.setBackground(new Color(34, 180, 85));
		resultadoY.setBounds(10, 225, 67, 30);
		panelSistema.add(resultadoY);
		
		JLabel resultadoZ = new JLabel("Z=");
		resultadoZ.setForeground(new Color(34, 180, 85));
		resultadoZ.setBackground(new Color(34, 180, 85));
		resultadoZ.setBounds(10, 250, 67, 30);
		panelSistema.add(resultadoZ);
		
		JButton RESOLVER = new JButton("2x2");
		RESOLVER.setForeground(new Color(34, 180, 85));
		RESOLVER.setBackground(new Color(70, 70, 70));
		RESOLVER.setBounds(10, 175, 89, 23);
		panelSistema.add(RESOLVER);
		RESOLVER3X3 = new JButton("3x3");
		RESOLVER3X3.setForeground(new Color(34, 180, 85));
		RESOLVER3X3.setBackground(new Color(70, 70, 70));
		RESOLVER3X3.setBounds(180, 229, 89, 23);
		panelSistema.add(RESOLVER3X3);
		RESOLVER3X3.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        try {
		            // Leer matriz A
		            double[][] A = {
		                {
		                    Double.parseDouble(VALOR13X3.getText()),
		                    Double.parseDouble(VALOR23X3.getText()),
		                    Double.parseDouble(VALOR33X3.getText())
		                },
		                {
		                    Double.parseDouble(VALOR43X3.getText()),
		                    Double.parseDouble(VALOR53X3.getText()),
		                    Double.parseDouble(VALOR63X3.getText())
		                },
		                {
		                    Double.parseDouble(VALOR73X3.getText()),
		                    Double.parseDouble(VALOR83X3.getText()),
		                    Double.parseDouble(VALOR93X3.getText())
		                }
		            };
		            // Leer resultados (términos independientes)
		            double[] B = {
		                Double.parseDouble(VALORDESPUESDEIGUAL13X3.getText()),
		                Double.parseDouble(VALORDESPUESDEIGUAL23X3.getText()),
		                Double.parseDouble(VALORDESPUESDEIGUAL33X3.getText())
		            };
		            double detA = calcularDeterminante(A);
		            if (detA == 0) {
		                resultadox2x2.setText("X = indef.");
		                resultadoY.setText("Y = indef.");
		                resultadoZ.setText("Z = indef.");
		                return;
		            }
		            // Matrices para Cramer
		            double[][] Ax = {
		                {B[0], A[0][1], A[0][2]},
		                {B[1], A[1][1], A[1][2]},
		                {B[2], A[2][1], A[2][2]}
		            };
		            double[][] Ay = {
		                {A[0][0], B[0], A[0][2]},
		                {A[1][0], B[1], A[1][2]},
		                {A[2][0], B[2], A[2][2]}
		            };
		            double[][] Az = {
		                {A[0][0], A[0][1], B[0]},
		                {A[1][0], A[1][1], B[1]},
		                {A[2][0], A[2][1], B[2]}
		            };
		            double x = calcularDeterminante(Ax) / detA;
		            double y = calcularDeterminante(Ay) / detA;
		            double z = calcularDeterminante(Az) / detA;
		            resultadox2x2.setText("X = " + String.format("%.2f", x));
		            resultadoY.setText("Y = " + String.format("%.2f", y));
		            resultadoZ.setText("Z = " + String.format("%.2f", z));
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "Por favor completá todos los campos con números válidos.");
		        }
		    }
		});
		RESOLVER.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        try {
		            // Sistema 2x2
		            double a1 = Double.parseDouble(VALOR12X2.getText());
		            double b1 = Double.parseDouble(VALOR22X2.getText());
		            double c1 = Double.parseDouble(VALORDESPUESDEIGUAL12X2.getText());
		            double a2 = Double.parseDouble(VALOR32X2.getText());
		            double b2 = Double.parseDouble(VALOR42X2.getText());
		            double c2 = Double.parseDouble(VALORDESPUESDEIGUAL22X2.getText());
		            double det = a1 * b2 - a2 * b1;
		            if (det == 0) {
		                resultadox2x2.setText("X = indef.");
		                resultadoY.setText("Y = indef.");
		                resultadoZ.setText("Z = -");
		            } else {
		                double x = (c1 * b2 - c2 * b1) / det;
		                double y = (a1 * c2 - a2 * c1) / det;
		                resultadox2x2.setText("X = " + String.format("%.2f", x));
		                resultadoY.setText("Y = " + String.format("%.2f", y));
		                resultadoZ.setText("Z = -"); // No se usa en 2x2
		            }
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "Verifica que todos los valores estén completos y sean números.");
		        }
		    }
		});
		// Por defecto el panel normal de operaciones básicas
		cambiarModoYActualizar("Normal");
		frame.setVisible(true);
	    	   
	
			}//aca cierra initialize
	
	//funciones:
	
	//cambiar entre modos
	
   private void cambiarModo(String modo) {
       CardLayout cl = (CardLayout) panelModos.getLayout();
       cl.show(panelModos, modo);
   }
  
   private void cambiarModoYActualizar(String modo) {
       // Cambia el panel visible
       cambiarModo(modo);
       // Habilita todos los botones
       btnNormal.setEnabled(true);
       btnVectores.setEnabled(true);
       btnMatrices.setEnabled(true);
       btnSistema.setEnabled(true);
       // Deshabilita solo el boton del modo activo
       switch (modo) {
           case "Normal":
               btnNormal.setEnabled(false);
               break;
           case "Vectores":
               btnVectores.setEnabled(false);
               break;
           case "Matrices":
               btnMatrices.setEnabled(false);
               break;
           case "Sistema":
               btnSistema.setEnabled(false);
               break;
       }
   }
  
   /*operaciones basicas*/
      
 
   private void actualizarHistorial() {
       StringBuilder texto = new StringBuilder();
       // Mostrar solo las últimas 5 operaciones
       int inicio = Math.max(0, historialOperaciones.size() - 5);
       for (int i = inicio; i < historialOperaciones.size(); i++) {
           texto.append(historialOperaciones.get(i)).append("\n");
       }
       textAreaHistorial.setText(texto.toString());
   }
   private void ingresarNumero(String numero) {
       if (!esperandoSegundoOperando) {
           operando1 += numero;
           ingresoYResultado.setText(operando1);
       } else {
           operando2 += numero;
           ingresoYResultado.setText(operando2);
       }
   }
  
   private void ingresarOperador(String op) {
       if (op.equals("-")) {
           // Si no hay nada en operando1, significa que queremos empezar con un número negativo
           if (operando1.isEmpty()) {
               operando1 = "-";
               ingresoYResultado.setText(operando1);
               return;
           }
           // Si se esta esperando el segundo operando pero  no se ingresó, el - es signo negativo
           if (esperandoSegundoOperando && operando2.isEmpty()) {
               operando2 = "-";
               ingresoYResultado.setText(operando2);
               return;
           }
       }
       // Si ya esta operando1 y no hay operador
       if (!operando1.isEmpty() && operador.isEmpty()) {
           operador = op;
           esperandoSegundoOperando = true;
           operacion.setText(operando1 + operador);
           ingresoYResultado.setText("");
       }
   }
  
   private void calcularResultado() {
       if (operador.isEmpty() || operando1.isEmpty()) {
           return; // falta operador o primer número
       }
       double num1 = Double.parseDouble(operando1);
       double resultado = 0;
       boolean error = false;
       String operacionCompleta = "";
      
       switch (operador) {
           case "+":
           case "-":
           case "×":
           case "÷":
           case "^":
               if (operando2.isEmpty()) return; // ahora sí verificamos operando2 solo si hace falta
               double num2 = Double.parseDouble(operando2);
               switch (operador) {
                   case "+": resultado = num1 + num2; break;
                   case "-": resultado = num1 - num2; break;
                   case "×": resultado = num1 * num2; break;
                   case "÷":
                       if (num2 == 0) error = true;
                       else resultado = num1 / num2;
                       break;
                   case "^": resultado = Math.pow(num1, num2); break;
               }
               operacionCompleta = operando1 + operador + operando2;
               break;
           case "√":
               if (num1 < 0) {
                   error = true;
               } else {
                   resultado = Math.sqrt(num1);
                   operacionCompleta = "√" + operando1;
               }
               break;
           default:
               error = true;
       }
       if (error) {
           ingresoYResultado.setText("Error");
           operacion.setText("");
       } else {
           ingresoYResultado.setText(String.valueOf(resultado));
           operacion.setText(operacionCompleta);
           historialOperaciones.add(operacionCompleta + " = " + resultado);
           actualizarHistorial();
       }
       // Reset
       operando1 = "";
       operando2 = "";
       operador = "";
       esperandoSegundoOperando = false;
   }
  
   private void borrarTodo() {
       operando1 = "";
       operando2 = "";
       operador = "";
       esperandoSegundoOperando = false;
       operacion.setText("");
       ingresoYResultado.setText("");
       // No borrar historial
   }
  
   private void borrarUltimoIngreso() {
       if (esperandoSegundoOperando) {
           if (!operando2.isEmpty()) {
               operando2 = operando2.substring(0, operando2.length() - 1);
               ingresoYResultado.setText(operando2);
           }
       } else {
           if (!operando1.isEmpty()) {
               operando1 = operando1.substring(0, operando1.length() - 1);
               ingresoYResultado.setText(operando1);
           }
       }
   }
  
  
  
   //vectores
  
   private void actualizarCamposVector() {
       try {
           int tamaño = Integer.parseInt(textFieldTamaño.getText());
           if (tamaño < 1 || tamaño > 8) {
               JOptionPane.showMessageDialog(null, "El tamaño debe estar entre 1 y 8.");
               return;
           }
           for (int i = 0; i < camposVector.length; i++) {
               camposVector[i].setEnabled(i < tamaño);
           }
       } catch (NumberFormatException ex) {
           JOptionPane.showMessageDialog(null, "Ingrese un número válido en el campo TAMAÑO.");
       }
   }
  
   private String arrayAString(double[] vector) {
       StringBuilder sb = new StringBuilder();
       sb.append("[");
       for (int i = 0; i < vector.length; i++) {
           sb.append(vector[i]);
           if (i < vector.length - 1) sb.append(", ");
       }
       sb.append("]");
       return sb.toString();
   }
  
   private void guardarVectorU() {
       try {
           int tamaño = Integer.parseInt(textFieldTamaño.getText());
           vectorU = new double[tamaño];
           for (int i = 0; i < tamaño; i++) {
               vectorU[i] = Double.parseDouble(camposVector[i].getText());
           }
           limpiarCamposVector();
       } catch (NumberFormatException ex) {
           JOptionPane.showMessageDialog(null, "Ingrese números válidos para el vector U.");
       }
   }
   // Método para mostrar la operación en curso en el textArea
   private void mostrarOperacionEnCurso() {
       if (vectorU == null) return;
       String op = operacionSeleccionada.equals("λv") ? "λv" : operacionSeleccionada;
       textAreaOpercion.setText(arrayAString(vectorU) + " " + op);
   }
   // Limpiar campos vector (deja vacíos)
   private void limpiarCamposVector() {
       for (JTextField campo : camposVector) {
           campo.setText("");
       }
   }
  
  
   //Sistemas
   private void mostrarResultadoVector(double[] resultado, int tamaño) {
       for (int i = 0; i < tamaño; i++) {
           camposVector[i].setText(String.valueOf(resultado[i]));
       }
       for (int i = tamaño; i < camposVector.length; i++) {
           camposVector[i].setText("");
       }
   }
   private double calcularDeterminante(double[][] m) {
       return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
            - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
            + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
   }
  
   private void crearCamposMatrices() {
       int offsetX = 30, offsetY = 70, size = 40, gap = 5;

       for (int i = 0; i < MAX_TAM; i++) {
           for (int j = 0; j < MAX_TAM; j++) {
               matrizA[i][j] = new JTextField();
               matrizA[i][j].setBounds(offsetX + j * (size + gap), offsetY + i * (size + gap), size, size);
               contentPane.add(matrizA[i][j]);

               matrizB[i][j] = new JTextField();
               matrizB[i][j].setBounds(offsetX + 250 + j * (size + gap), offsetY + i * (size + gap), size, size);
               contentPane.add(matrizB[i][j]);

               matrizResultado[i][j] = new JTextField();
               matrizResultado[i][j].setBounds(offsetX + 500 + j * (size + gap), offsetY + i * (size + gap), size, size);
               matrizResultado[i][j].setEditable(false);
               contentPane.add(matrizResultado[i][j]);
           }
       }
   }

   private void actualizarVisibilidadMatrices() {
       int tam = (int) spinnerTamano.getValue();
       for (int i = 0; i < MAX_TAM; i++) {
           for (int j = 0; j < MAX_TAM; j++) {
               boolean visible = i < tam && j < tam;
               matrizA[i][j].setVisible(visible);
               matrizB[i][j].setVisible(visible);
               matrizResultado[i][j].setVisible(visible);
           }
       }
   }

   private void realizarOperacion() {
       int tam = (int) spinnerTamano.getValue();

       try {
           double[][] A = leerMatriz(matrizA, tam);
           double[][] B = leerMatriz(matrizB, tam);
           double[][] R = new double[tam][tam];
           double escalar = Double.parseDouble(escalarField.getText());

           switch (operacionSeleccionada) {
               case "Suma":
                   for (int i = 0; i < tam; i++)
                       for (int j = 0; j < tam; j++)
                           R[i][j] = A[i][j] + B[i][j];
                   break;
               case "Resta":
                   for (int i = 0; i < tam; i++)
                       for (int j = 0; j < tam; j++)
                           R[i][j] = A[i][j] - B[i][j];
                   break;
               case "Multiplicación Escalar":
                   for (int i = 0; i < tam; i++)
                       for (int j = 0; j < tam; j++)
                           R[i][j] = A[i][j] * escalar;
                   break;
               case "Multiplicación":
                   for (int i = 0; i < tam; i++)
                       for (int j = 0; j < tam; j++)
                           for (int k = 0; k < tam; k++)
                               R[i][j] += A[i][k] * B[k][j];
                   break;
               case "Determinante":
                   double det = calcularDeterminante(A, tam);
                   JOptionPane.showMessageDialog(null, "Determinante: " + det);
                   return;
               case "Transpuesta":
                   for (int i = 0; i < tam; i++)
                       for (int j = 0; j < tam; j++)
                           R[i][j] = A[j][i];
                   break;
               case "Inversa":
                   R = invertirMatriz(A, tam);
                   break;
               case "División":
                   double[][] inversaB = invertirMatriz(B, tam);
                   for (int i = 0; i < tam; i++)
                       for (int j = 0; j < tam; j++)
                           for (int k = 0; k < tam; k++)
                               R[i][j] += A[i][k] * inversaB[k][j];
                   break;
           }

           mostrarMatriz(R, matrizResultado, tam);
       } catch (Exception ex) {
           JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
       }
   }

   private double[][] leerMatriz(JTextField[][] campos, int tam) throws NumberFormatException {
       double[][] m = new double[tam][tam];
       for (int i = 0; i < tam; i++)
           for (int j = 0; j < tam; j++)
               m[i][j] = Double.parseDouble(campos[i][j].getText());
       return m;
   }

   private void mostrarMatriz(double[][] m, JTextField[][] campos, int tam) {
       for (int i = 0; i < tam; i++)
           for (int j = 0; j < tam; j++)
               campos[i][j].setText(String.format("%.2f", m[i][j]));
   }

   private double calcularDeterminante(double[][] matriz, int tam) {
       if (tam == 1) return matriz[0][0];
       if (tam == 2) return matriz[0][0]*matriz[1][1] - matriz[0][1]*matriz[1][0];

       double det = 0;
       for (int col = 0; col < tam; col++) {
           double[][] sub = new double[tam - 1][tam - 1];
           for (int i = 1; i < tam; i++) {
               int subCol = 0;
               for (int j = 0; j < tam; j++) {
                   if (j == col) continue;
                   sub[i - 1][subCol++] = matriz[i][j];
               }
           }
           det += Math.pow(-1, col) * matriz[0][col] * calcularDeterminante(sub, tam - 1);
       }
       return det;
   }

 





//─── Creación de celdas ───
private void crearCamposMatricesM() {
 int offX=30, offY=100, size=35, gap=5;
 for(int i=0;i<MAX_TAM;i++){
   for(int j=0;j<MAX_TAM;j++){
     // A
     MmatrizA[i][j] = new JTextField();
     MmatrizA[i][j].setBounds(offX+j*(size+gap), offY+i*(size+gap), size, size);
     panelMatrices.add(MmatrizA[i][j]);
     // B
     MmatrizB[i][j] = new JTextField();
     MmatrizB[i][j].setBounds(offX+200+j*(size+gap), offY+i*(size+gap), size, size);
     panelMatrices.add(MmatrizB[i][j]);
     // Resultado
     MmatrizResultado[i][j] = new JTextField();
     MmatrizResultado[i][j].setBounds(offX+400+j*(size+gap), offY+i*(size+gap), size, size);
     MmatrizResultado[i][j].setEditable(false);
     panelMatrices.add(MmatrizResultado[i][j]);
   }
 }
}

//visibilidad según N
private void actualizarVisibilidadMatricesM() {
    int n = (int) MSpinnerTamano.getValue();
    int w = panelMatrices.getWidth();
    int h = panelMatrices.getHeight();

    //parametros de margen y control
    int topY     = 120;            // Y donde empiezan las celdas
    int marginX  = 30;            // margen izquierdo
    int marginB  = 20;            // espacio entre bloque A y B
    int bottomM  = 20;            // margen inferior
    int gap      = 5;             // espacio entre celdas

    // calcular tamaño máximo de cada celda para que quepa vertical y horizontalmente —
    int availH   = h - topY - bottomM;
    int availW   = w - marginX*2 - marginB;
    // ancho disponible para A y B juntos = availW
    // ancho por bloque = availW/2
    int cellH = (availH - (n-1)*gap) / n;
    int cellW = ((availW/2) - (n-1)*gap) / n;
    int size  = Math.min(cellH, cellW);

    // offsets de cada bloque
    int offYA = topY;
    int offXA = marginX;
    int offXB = offXA + n*(size+gap) + marginB;

    // Reposicionar/mostrar u ocultar celdas A y B
    for (int i = 0; i < MAX_TAM; i++) {
      for (int j = 0; j < MAX_TAM; j++) {
        boolean v = i < n && j < n;
        // Matriz A
        MmatrizA[i][j].setBounds(
          offXA + j*(size+gap),
          offYA + i*(size+gap),
          size, size
        );
        MmatrizA[i][j].setVisible(v);

        // Matriz B
        MmatrizB[i][j].setBounds(
          offXB + j*(size+gap),
          offYA + i*(size+gap),
          size, size
        );
        MmatrizB[i][j].setVisible(v);

        // Resultado lo mostramos solo tras calcular
        MmatrizResultado[i][j].setVisible(false);
      }
    }

    // actualizo log
    MtextAreaOpMat.setText("Op: " + MoperacionSeleccionadaM + "  (" + n + "×" + n + ")");
    panelMatrices.revalidate();
    panelMatrices.repaint();
}

//ejecuta la operacion
private void realizarOperacionM() {
    int n = (int) MSpinnerTamano.getValue();
    try {
        // 1) Leo A, B y calculo R
        double[][] A = leerMatrizM(MmatrizA, n);
        double[][] B = leerMatrizM(MmatrizB, n);
        double[][] R = new double[n][n];
        double esc = Double.parseDouble(MEscalarField.getText());

        switch (MoperacionSeleccionadaM) {
            case "Suma":
                R = sumarMatrices(A, B, n);
                break;
            case "Resta":
                R = restarMatrices(A, B, n);
                break;
            case "Multiplicación Escalar":
                R = escalarMatriz(esc, A, n);
                break;
            case "Multiplicación":
                R = multiplicarMatrices(A, B, n);
                break;
            case "Determinante":
                JOptionPane.showMessageDialog(frame,
                    "Determinante: " + determinanteMatriz(A, n));
                return;
            case "Transpuesta":
                R = transponerMatriz(A, n);
                break;
            case "Inversa":
                R = invertirMatriz(A, n);
                break;
            case "División":
                R = dividirMatrices(A, B, n);
                break;
        }

        // oculto matrices A y B
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                MmatrizA[i][j].setVisible(false);
                MmatrizB[i][j].setVisible(false);
            }
        }

        // reubico y muestro la matriz resultado
        int offX0 = 30, offY0 = 100, size = 35, gap = 5;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                JTextField res = MmatrizResultado[i][j];
                res.setBounds(
                    offX0 + j * (size + gap),
                    offY0 + i * (size + gap),
                    size,
                    size
                );
                res.setVisible(true);
            }
        }
        mostrarMatrizM(R, n);

        // etiqueta “resultado"
        JLabel lblRes = new JLabel("Resultado");
        lblRes.setBackground(new Color(70, 70, 70));
        lblRes.setForeground(new Color(34, 180, 85));
        lblRes.setBounds(offX0, offY0 - 20, 100, 20);
        panelMatrices.add(lblRes);

        // refresco el panel
        panelMatrices.revalidate();
        panelMatrices.repaint();

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(frame,
            "Error: " + ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}

//lLectura y escritura
private double[][] leerMatrizM(JTextField[][] campos,int n) {
 double[][] m = new double[n][n];
 for(int i=0;i<n;i++)
   for(int j=0;j<n;j++)
     m[i][j] = Double.parseDouble(campos[i][j].getText());
 return m;
}
private void mostrarMatrizM(double[][] m,int n){
 for(int i=0;i<n;i++)
   for(int j=0;j<n;j++)
     MmatrizResultado[i][j].setText(String.format("%.2f", m[i][j]));
}

//operaciones concretas
private double[][] sumarMatrices(double[][] A,double[][] B,int n){
double[][] R=new double[n][n];
for(int i=0;i<n;i++)for(int j=0;j<n;j++) R[i][j]=A[i][j]+B[i][j];
return R;
}
private double[][] restarMatrices(double[][] A,double[][] B,int n){
double[][] R=new double[n][n];
for(int i=0;i<n;i++)for(int j=0;j<n;j++) R[i][j]=A[i][j]-B[i][j];
return R;
}
private double[][] escalarMatriz(double λ,double[][] A,int n){
double[][] R=new double[n][n];
for(int i=0;i<n;i++)for(int j=0;j<n;j++) R[i][j]=λ*A[i][j];
return R;
}
private double[][] multiplicarMatrices(double[][] A,double[][] B,int n){
double[][] R=new double[n][n];
for(int i=0;i<n;i++)for(int j=0;j<n;j++){
 for(int k=0;k<n;k++) R[i][j]+=A[i][k]*B[k][j];
}
return R;
}
private double[][] transponerMatriz(double[][] A,int n){
double[][] R=new double[n][n];
for(int i=0;i<n;i++)for(int j=0;j<n;j++) R[j][i]=A[i][j];
return R;
}
private double determinanteMatriz(double[][] m,int n){
if(n==1) return m[0][0];
if(n==2) return m[0][0]*m[1][1]-m[0][1]*m[1][0];
double det=0;
for(int c=0;c<n;c++){
 double[][] sub=new double[n-1][n-1];
 for(int i=1;i<n;i++){
   for(int j=0,s=0;j<n;j++){
     if(j==c) continue;
     sub[i-1][s++]=m[i][j];
   }
 }
 det+=Math.pow(-1,c)*m[0][c]*determinanteMatriz(sub,n-1);
}
return det;
}
private double[][] invertirMatriz(double[][] m,int n)throws Exception{
double det=determinanteMatriz(m,n);
if(Math.abs(det)<1e-8) throw new Exception("Matriz singular");
double[][] adj=new double[n][n];
for(int i=0;i<n;i++)for(int j=0;j<n;j++){
 double[][] sub=new double[n-1][n-1];
 for(int r=0,rr=0;r<n;r++){
   if(r==i) continue;
   for(int c=0,cc=0;c<n;c++){
     if(c==j) continue;
     sub[rr][cc++]=m[r][c];
   }
   rr++;
 }
 adj[j][i]=Math.pow(-1,i+j)*determinanteMatriz(sub,n-1);
}
double[][] inv=new double[n][n];
for(int i=0;i<n;i++)for(int j=0;j<n;j++) inv[i][j]=adj[i][j]/det;
return inv;
}
private double[][] dividirMatrices(double[][] A,double[][] B,int n)throws Exception{
return multiplicarMatrices(A,invertirMatriz(B,n),n);
}
   }



 



