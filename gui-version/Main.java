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

public class Main {

	JFrame frame;
	private JTextField textField;
	private JTable table;
	private JTable table_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main window = new Main();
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
	public Main() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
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
		
		JButton btnNewButton_2 = new JButton("관리자");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_2.setBounds(12, 9, 74, 23);
		panel_2.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("저장");
		btnNewButton_3.setBounds(98, 9, 65, 23);
		panel_2.add(btnNewButton_3);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{"\uC544\uC774\uB514 ", "\uC218\uC6A9\uC778\uC6D0 ", "\uC0C1\uD0DC "},
				{"1", "8", "\uC0AC\uC6A9 \uAC00\uB2A5 "},
				{"2", "4", "\uC0AC\uC6A9 \uC911 "},
				{"3", "4", "\uC0AC\uC6A9 \uAC00\uB2A5 "},
				{"4", "4", "\uC0AC\uC6A9 \uC911 "},
				{"5", "4", "\uC0AC\uC6A9 \uC911 "},
				{"6", "2", "\uC0AC\uC6A9 \uAC00\uB2A5 "},
				{"7", "2", "\uC0AC\uC6A9 \uAC00\uB2A5 "},
				{"8", "2", "\uC0AC\uC6A9 \uAC00\uB2A5 "},
			},
			new String[] {
				"\uC544\uC774\uB514", "\uC218\uC6A9\uC778\uC6D0", "\uC0C1\uD0DC"
			}
		) {
			Class[] columnTypes = new Class[] {
				String.class, String.class, String.class
			};
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}
		});
		table.setBounds(25, 77, 169, 144);
		panel_1.add(table);
		
		table_1 = new JTable();
		table_1.setModel(new DefaultTableModel(
			new Object[][] {
				{"\uC774\uB984 ", "\uC218\uB7C9 "},
				{"\uB77C\uBA74 ", "0"},
				{"\uB5A1\uBCF6\uC774 ", "0"},
				{"\uB36E\uBC25 ", "1"},
				{"\uC6B0\uB3D9 ", "1"},
				{"\uBCF6\uC74C\uBC25 ", "0"},
				{"\uAE40\uBC25 ", "1"},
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
		table_1.setBounds(231, 77, 169, 112);
		panel_1.add(table_1);
		
		JButton btnNewButton_3_1 = new JButton("주문 저장");
		btnNewButton_3_1.setBounds(263, 198, 109, 23);
		panel_1.add(btnNewButton_3_1);
		
		JButton btnNewButton_3_1_1 = new JButton("계산하기");
		btnNewButton_3_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_3_1_1.setBounds(263, 230, 109, 23);
		panel_1.add(btnNewButton_3_1_1);
	}
}
