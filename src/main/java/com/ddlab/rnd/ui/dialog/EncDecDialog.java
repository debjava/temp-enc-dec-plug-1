package com.ddlab.rnd.ui.dialog;

import com.ddlab.rnd.common.MessageBundle;
import com.ddlab.rnd.ui.panel.RedactNoRedactPanel;
import com.ddlab.rnd.ui.util.CommonUIUtil;
import com.ddlab.rnd.util.AppUtil;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.DialogWrapper;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.VfsUtil;
import com.intellij.openapi.vfs.VirtualFile;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.event.ItemEvent;
import java.io.File;
import java.util.List;

@Slf4j
public class EncDecDialog extends DialogWrapper {

    private JPanel panel;
    //    private RedactionPanel redactionPanel;
    List<File> selectedFileList;
    private Project project;


    private RedactNoRedactPanel redactNoRedactPanel;


    public EncDecDialog(@Nullable Project project, boolean canBeParent, List<File> selectedFileList) {
        super(project, canBeParent);
        setTitle("Encrypt or Decrypt Sensitive File/s");
        this.project = project;
        this.selectedFileList = selectedFileList;
//        setOKActionEnabled(false);
        init();
    }

    @Override
    protected @Nullable JComponent createCenterPanel() {
//        redactionPanel = new RedactionPanel();
//         enableDiableOnValidation();
//        return redactionPanel.getMainPanel();

        redactNoRedactPanel = new RedactNoRedactPanel();
        enableDiableOnValidation();
        return redactNoRedactPanel.getMainPanel();


    }

    @Override
    protected void doOKAction() {
//        boolean redactRadioFlag = redactNoRedactPanel.getRedactRadio().isSelected();
//        System.out.println("redactRadioFlag: " + redactRadioFlag);
//        boolean noRedactRadioFlag = redactNoRedactPanel.getNoRedactRadio().isSelected();
//        System.out.println("noRedactRadioFlag: " + noRedactRadioFlag);

        boolean selectionFlag = redactNoRedactPanel.isSelectedRadioFlag();
        String selectedRadioStr = redactNoRedactPanel.getSelectedRadioStr();

        JCheckBox passkeyCheckBox = redactNoRedactPanel.getDefaultCheckBox();
        JTextField passkeyTextFld = redactNoRedactPanel.getPasskeyTxt();
//        JCheckBox passkeyCheckBox = redactionPanel.getPasskeyCheckBox();
//        JTextField passkeyTextFld = redactionPanel.getPasskeyTextFld();
        String whatPasskey = null;
        boolean defaultPassCheckBox = passkeyCheckBox.isSelected();
        boolean passkeyFld = passkeyTextFld.getText().isEmpty();
        if (!defaultPassCheckBox && passkeyFld) {
            Messages.showErrorDialog("Either you select default or enter a passkey", "Error");
            return;
        }

        if (!selectionFlag) {
            Messages.showErrorDialog("Select either redact or no redact", "Error");
            return;
        }

//        if( !redactRadioFlag || !noRedactRadioFlag ) {
//            Messages.showErrorDialog("Select either redact or no redact", "Error");
//            return;
//        }

        if (passkeyCheckBox.isSelected()) {
            whatPasskey = MessageBundle.message("default.key");
            whatPasskey = AppUtil.hToString(whatPasskey);
        } else {
            whatPasskey = passkeyTextFld.getText();
        }

        System.out.println("What is the passkey: " + whatPasskey);

        try {
            performOperation(selectedRadioStr,whatPasskey);
            CommonUIUtil.showAppSuccessfulMessage("Redacted Successfully");

            VirtualFile root = project.getBaseDir();   // or any other known root

            ApplicationManager.getApplication().invokeLater(() -> {
                // true = async, false = synchronous (blocks until finished)
                boolean async = true;
                VfsUtil.markDirtyAndRefresh(
                        async,          // async
                        true,           // recursive
                        true,           // reload children
                        root            // file/folder to refresh
                );
            });



        } catch (Exception e) {
            log.error("Error while performing operation", e);
            CommonUIUtil.showAppErrorMessage(e.getMessage());
        }

        // Finally perform the operation

//        else {
//            System.out.println("Going to execute the operation ...");
        // Print all the selected files
//            for (File file : selectedFileList) {
//                System.out.println("File & pathto be encrypted : " + file.getAbsolutePath());
//                System.out.println("File Name : " + file.getName());
//            }
        close(1);
//        }


//        saveLastSession();
//        close(1);
//        shareYourCode();
    }

    private void performOperation(String selectedRadioStr, String whatPasskey) throws Exception {
        System.out.println("Selected radio: " + selectedRadioStr);
        System.out.println("What is the passkey: " + whatPasskey);
        for (File file : selectedFileList) {
            System.out.println("File & path to be encrypted : " + file.getAbsolutePath());
            System.out.println("File Name : " + file.getName());
            if(selectedRadioStr.equals("Redact")) {
                AppUtil.encFile(file, whatPasskey);
            } else {
                AppUtil.decFile(file, whatPasskey);
            }

        }
    }

    private void enableDiableOnValidation() {
//        JCheckBox passkeyCheckBox = redactionPanel.getPasskeyCheckBox();
        JCheckBox passkeyCheckBox = redactNoRedactPanel.getDefaultCheckBox();
        passkeyCheckBox.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                redactNoRedactPanel.getPasskeyTxt().setEnabled(false);
                redactNoRedactPanel.getPasskeyLbl().setEnabled(false);


                // Disable passkey lable and text field
//                redactionPanel.getPasskeyTextFld().setEnabled(false);
//                redactionPanel.getPassKeyLbl().setEnabled(false);
//                setOKActionEnabled(true);
            } else {

                redactNoRedactPanel.getPasskeyTxt().setEnabled(true);
                redactNoRedactPanel.getPasskeyLbl().setEnabled(true);

//                redactionPanel.getPasskeyTextFld().setEnabled(true);
//                redactionPanel.getPassKeyLbl().setEnabled(true);
//                setOKActionEnabled(true);
            }
        });

//        JTextField passkeyTextFld = redactionPanel.getPasskeyTextFld();

//        passkeyTextFld.getDocument().addDocumentListener((DocumentListener) e -> {
////            btn.setEnabled(!txt.getText().trim().isEmpty());
//            System.out.println("-------------------");
//        });

//        passkeyTextFld.getDocument().addDocumentListener(
//                (DocumentListener) e -> {
////                    btn.setEnabled(!txt.getText().trim().isEmpty(;))
//                    String passkey = passkeyTextFld.getText();
//
//                });
    }
}
