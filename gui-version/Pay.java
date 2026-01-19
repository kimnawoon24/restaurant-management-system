package project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JTable;
import java.awt.Scrollbar;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollBar;
import java.awt.Label;
import java.awt.Button;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;

public class Pay {

	JFrame frame;
	private JTextField textField;
	private JTable table;
	private JTextField textField_1;
	private JTextField textField_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoadError1 window = new LoadError1();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Pay() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 * @wbp.parser.entryPoint
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.NORTH);
		panel.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_1 = new JPanel();
		frame.getContentPane().add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(null);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(128, 128, 128));
		panel_2.setBounds(0, 0, 436, 37);
		panel_1.add(panel_2);
		panel_2.setLayout(null);
		
		textField = new JTextField("OO레스토랑");
		textField.setBackground(new Color(128, 128, 128));
		textField.setBounds(350, 10, 74, 21);
		panel_2.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton_2 = new JButton("이전");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_2.setBounds(12, 9, 74, 23);
		panel_2.add(btnNewButton_2);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{"\uAE40\uBC25 | 1\uAC1C ", "4500\uC6D0 "},
				{"\uB36E\uBC25 | 1\uAC1C ", "7000\uC6D0 "},
				{"\uC6B0\uB3D9 | 1\uAC1C ", "7500\uC6D0 "},
			},
			new String[] {
				"New column", "New column"
			}
		) {
			Class[] columnTypes = new Class[] {
				String.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		table.setBounds(122, 89, 209, 48);
		panel_1.add(table);
		
		textField_1 = new JTextField();
		textField_1.setText("테이블 6 주문 내역 ");
		textField_1.setBounds(163, 58, 114, 21);
		panel_1.add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setText("총액   19000원");
		textField_2.setColumns(10);
		textField_2.setBounds(106, 187, 139, 37);
		panel_1.add(textField_2);
		
		JButton btnNewButton = new JButton("계산하기 ");
		btnNewButton.setBounds(264, 194, 91, 23);
		panel_1.add(btnNewButton);
	}
}
