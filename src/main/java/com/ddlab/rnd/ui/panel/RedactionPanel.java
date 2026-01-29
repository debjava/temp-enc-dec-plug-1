//package com.ddlab.rnd.ui.panel;
//
//import lombok.Data;
//
//import javax.swing.*;
//import javax.swing.border.TitledBorder;
//import java.awt.*;
//
//@Deprecated
//@Data
//public class RedactionPanel { //extends JPanel {
//
//	private static final long serialVersionUID = 1L;
//	private JTextField passkeyTextFld;
//    private JLabel passKeyLbl;
//    private JCheckBox passkeyCheckBox;
//    private JLabel infoLbl;
//    private JPanel mainPanel;
//
//	/**
//	 * Create the panel.
//	 */
//	public RedactionPanel() {
//        mainPanel = new JPanel();
//		GridBagLayout gridBagLayout = new GridBagLayout();
//		gridBagLayout.columnWidths = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
//		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0};
//		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
//		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
////        mainPanel.setBorder(new LineBorder(new Color(0, 0, 0)));
//        mainPanel.setBorder(new TitledBorder(null, "AI Details", TitledBorder.LEADING, TitledBorder.TOP, null, null));
//        mainPanel.setLayout(gridBagLayout);
//
//		passkeyCheckBox = new JCheckBox("Use Default passkey");
//		GridBagConstraints gbc_chckbxNewCheckBox = new GridBagConstraints();
//		gbc_chckbxNewCheckBox.gridwidth = 3;
//		gbc_chckbxNewCheckBox.anchor = GridBagConstraints.WEST;
//		gbc_chckbxNewCheckBox.insets = new Insets(0, 0, 5, 5);
//		gbc_chckbxNewCheckBox.gridx = 0;
//		gbc_chckbxNewCheckBox.gridy = 0;
//        mainPanel.add(passkeyCheckBox, gbc_chckbxNewCheckBox);
//
//		passKeyLbl = new JLabel("Enter your passkey:");
//		GridBagConstraints gbc_passKeyLbl = new GridBagConstraints();
//		gbc_passKeyLbl.anchor = GridBagConstraints.EAST;
//		gbc_passKeyLbl.insets = new Insets(0, 0, 5, 5);
//		gbc_passKeyLbl.gridx = 0;
//		gbc_passKeyLbl.gridy = 1;
//        mainPanel.add(passKeyLbl, gbc_passKeyLbl);
//
//		passkeyTextFld = new JTextField();
//		GridBagConstraints gbc_textField = new GridBagConstraints();
//		gbc_textField.gridwidth = 8;
//		gbc_textField.insets = new Insets(0, 0, 5, 5);
//		gbc_textField.fill = GridBagConstraints.HORIZONTAL;
//		gbc_textField.gridx = 1;
//		gbc_textField.gridy = 1;
//        mainPanel.add(passkeyTextFld, gbc_textField);
//		passkeyTextFld.setColumns(10);
//
//		JLabel lblNewLabel_1 = new JLabel("Temp Label To Delete 1");
//		GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
//		gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 0);
//		gbc_lblNewLabel_1.gridx = 9;
//		gbc_lblNewLabel_1.gridy = 1;
//        mainPanel.add(lblNewLabel_1, gbc_lblNewLabel_1);
//
//		JLabel infoLbl = new JLabel("Blank Label");
//		GridBagConstraints gbc_infoLbl = new GridBagConstraints();
//		gbc_infoLbl.insets = new Insets(0, 0, 5, 0);
//		gbc_infoLbl.gridwidth = 10;
//		gbc_infoLbl.gridx = 0;
//		gbc_infoLbl.gridy = 3;
//        mainPanel.add(infoLbl, gbc_infoLbl);
//
//		JLabel lblNewLabel_2 = new JLabel("Blank Label 2");
//		GridBagConstraints gbc_lblNewLabel_2 = new GridBagConstraints();
//		gbc_lblNewLabel_2.gridwidth = 10;
//		gbc_lblNewLabel_2.insets = new Insets(0, 0, 0, 5);
//		gbc_lblNewLabel_2.gridx = 0;
//		gbc_lblNewLabel_2.gridy = 5;
//        mainPanel.add(lblNewLabel_2, gbc_lblNewLabel_2);
//
//	}
//
//}
