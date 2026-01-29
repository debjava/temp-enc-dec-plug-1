package com.ddlab.rnd.ui.panel;

import lombok.Data;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@Data
public class RedactNoRedactPanel {

    private JPanel mainPanel;
    private JTextField passkeyTxt;

    private JRadioButton redactRadio;
    private JRadioButton noRedactRadio;
    private ButtonGroup btnGroup;
    private JCheckBox defaultCheckBox;
    private JLabel passkeyLbl;
    private JLabel showInfoLbl;

    private String selectedRadioStr;
    private boolean selectedRadioFlag;


    public RedactNoRedactPanel() {
        mainPanel = new JPanel();
        mainPanel.setBorder(new TitledBorder(null, "Redact/NoRedact", TitledBorder.LEADING, TitledBorder.TOP, null, null));
        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0};
        gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
        gridBagLayout.columnWeights = new double[]{0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
        gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
        mainPanel.setLayout(gridBagLayout);



        redactRadio = new JRadioButton("Redact");
        GridBagConstraints gbc_redactRadio = new GridBagConstraints();
        gbc_redactRadio.insets = new Insets(0, 0, 5, 5);
        gbc_redactRadio.gridx = 0;
        gbc_redactRadio.gridy = 0;
        mainPanel.add(redactRadio, gbc_redactRadio);

        noRedactRadio = new JRadioButton("No Redact");
        GridBagConstraints gbc_noRedactRadio = new GridBagConstraints();
        gbc_noRedactRadio.anchor = GridBagConstraints.WEST;
        gbc_noRedactRadio.insets = new Insets(0, 0, 5, 5);
        gbc_noRedactRadio.gridx = 1;
        gbc_noRedactRadio.gridy = 0;
        mainPanel.add(noRedactRadio, gbc_noRedactRadio);

        btnGroup = new ButtonGroup();
        btnGroup.add(redactRadio);
        btnGroup.add(noRedactRadio);

        ActionListener sliceActionListener = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JRadioButton button = (JRadioButton) e.getSource();
//                System.out.println("Selected option: " + button.getText());
                // You can add logic here to react to the selection
//                boolean selectedFlag = button.isSelected();
//                System.out.println("Selected option: " + selectedFlag);

                selectedRadioStr = button.getText();
                selectedRadioFlag =  button.isSelected();
            }
        };

        redactRadio.addActionListener(sliceActionListener);
        noRedactRadio.addActionListener(sliceActionListener);


        passkeyLbl = new JLabel("Enter passkey:");
        GridBagConstraints gbc_passkeyLbl = new GridBagConstraints();
        gbc_passkeyLbl.anchor = GridBagConstraints.EAST;
        gbc_passkeyLbl.insets = new Insets(0, 0, 5, 5);
        gbc_passkeyLbl.gridx = 0;
        gbc_passkeyLbl.gridy = 1;
        mainPanel.add(passkeyLbl, gbc_passkeyLbl);

        passkeyTxt = new JTextField();
        GridBagConstraints gbc_passkeyTxt = new GridBagConstraints();
        gbc_passkeyTxt.gridwidth = 4;
        gbc_passkeyTxt.insets = new Insets(0, 0, 5, 5);
        gbc_passkeyTxt.fill = GridBagConstraints.HORIZONTAL;
        gbc_passkeyTxt.gridx = 1;
        gbc_passkeyTxt.gridy = 1;
        mainPanel.add(passkeyTxt, gbc_passkeyTxt);
        passkeyTxt.setColumns(10);

        defaultCheckBox = new JCheckBox("Use default");
        GridBagConstraints gbc_defaultCheckBox = new GridBagConstraints();
        gbc_defaultCheckBox.insets = new Insets(0, 0, 5, 5);
        gbc_defaultCheckBox.gridx = 5;
        gbc_defaultCheckBox.gridy = 1;
        mainPanel.add(defaultCheckBox, gbc_defaultCheckBox);

        JLabel deleteLbl1 = new JLabel("Delete Label1");
        GridBagConstraints gbc_deleteLbl1 = new GridBagConstraints();
        gbc_deleteLbl1.insets = new Insets(0, 0, 5, 0);
        gbc_deleteLbl1.gridx = 7;
        gbc_deleteLbl1.gridy = 2;
        mainPanel.add(deleteLbl1, gbc_deleteLbl1);

        JLabel showInfoLbl = new JLabel("Show Information");
        GridBagConstraints gbc_showInfoLbl = new GridBagConstraints();
        gbc_showInfoLbl.gridwidth = 6;
        gbc_showInfoLbl.insets = new Insets(0, 0, 5, 5);
        gbc_showInfoLbl.gridx = 0;
        gbc_showInfoLbl.gridy = 5;
        mainPanel.add(showInfoLbl, gbc_showInfoLbl);





    }
}
