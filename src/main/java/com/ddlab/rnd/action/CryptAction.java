package com.ddlab.rnd.action;

import com.ddlab.rnd.ui.dialog.EncDecDialog;
import com.intellij.openapi.actionSystem.ActionUpdateThread;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CryptAction extends AnAction {

    @Override
    public void actionPerformed(@NotNull AnActionEvent anActionEvent) {
        Project project = anActionEvent.getProject();
//        Editor editor = anActionEvent.getData(PlatformDataKeys.EDITOR);
//        System.out.println("Action performed");

        System.out.println("------------ Action -----------------");

//        EncDecDialog dialog = new EncDecDialog(project, true);
//        dialog.show();

        List<File> selectedFileList = new ArrayList<File>();

        VirtualFile[] selectedFiles = anActionEvent.getData(CommonDataKeys.VIRTUAL_FILE_ARRAY);
        if (selectedFiles != null) {
            for (VirtualFile vf : selectedFiles) {
                if (vf.isDirectory()) {
                    return;
                } else {
//                    System.out.println("Selected file Name: "+vf.getName());
//                    System.out.println("Selected file Path: "+vf.getPath());
                    selectedFileList.add( new File(vf.getPath()));
                }
            }
        }

        EncDecDialog dialog = new EncDecDialog(project, true, selectedFileList);
        dialog.show();

//        VirtualFile root = project.getBaseDir();   // or any other known root
//
//        ApplicationManager.getApplication().invokeLater(() -> {
//            // true = async, false = synchronous (blocks until finished)
//            boolean async = true;
//            VfsUtil.markDirtyAndRefresh(
//                    async,          // async
//                    true,           // recursive
//                    true,           // reload children
//                    root            // file/folder to refresh
//            );
//        });

    }

//    @Override
//    public void update(AnActionEvent e) {
//        VirtualFile[] files = e.getData(PlatformDataKeys.VIRTUAL_FILE_ARRAY);
//        e.getPresentation().setEnabled(files != null && files.length > 0);
//    }

//    @Override
//    public void update(AnActionEvent e) {
//        super.update(e);
//        VirtualFile[] files = e.getData(PlatformDataKeys.VIRTUAL_FILE_ARRAY);
//        if (files != null && files.length > 0) {
//            VirtualFile file = files[0];
//            if (file.isDirectory()) {
//                e.getPresentation().setEnabled(false);
//            } else {
//                e.getPresentation().setEnabled(true);
//            }
//        } else {
//            e.getPresentation().setEnabled(false);
//        }
//    }

//    @Override
//    public void actionPerformed(AnActionEvent e) {
//        Project project = e.getProject();
//        if (project != null) {
//            VirtualFile[] files = e.getData(PlatformDataKeys.VIRTUAL_FILE_ARRAY);
//            if (files != null && files.length > 0) {
//                VirtualFile file = files[0];
//                if (file.isFile()) {
//                    // Perform the action
//                }
//            }
//        }
//    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        // safe – returns the first selected file or null
//        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);
//        boolean enable = file != null && !file.isDirectory();   // enable only for regular files
//        e.getPresentation().setEnabledAndVisible(enable);


        // May be working with single file
//        Presentation presentation = e.getPresentation();
//        Project project = e.getProject();
//        VirtualFile selectedFile = e.getData(CommonDataKeys.VIRTUAL_FILE);
//        boolean visible = project != null
//                && selectedFile != null
//                && !selectedFile.isDirectory();
//        presentation.setEnabledAndVisible(visible);


        VirtualFile[] selected = e.getData(CommonDataKeys.VIRTUAL_FILE_ARRAY);
        boolean enable = false;

        if (selected != null && selected.length > 0) {
            // Enable only if *all* selected items are regular files (not directories)
            enable = true;
            for (VirtualFile vf : selected) {
                if (vf.isDirectory()) {
                    enable = false;
                    break;
                }
            }
        }
        e.getPresentation().setEnabledAndVisible(enable);


    }

    @Override
    public @NotNull ActionUpdateThread getActionUpdateThread() {
        return ActionUpdateThread.BGT;
    }


//    /** Called very often (on the UI thread) to decide whether the action should be shown/enabled */
//    @Override
//    public void update(@NotNull AnActionEvent e) {
//        // Disable the action for folders or for a multi‑selection of folders
//        VirtualFile[] selected = e.getData(CommonDataKeys.VIRTUAL_FILE_ARRAY);
//        boolean enable = false;
//
//        if (selected != null && selected.length > 0) {
//            // Enable only if *all* selected items are regular files (not directories)
//            enable = true;
//            for (VirtualFile vf : selected) {
//                if (vf.isDirectory()) {
//                    enable = false;
//                    break;
//                }
//            }
//        }
//
//        // This controls both visibility and enabled‑state.
//        // If you only want to gray‑out the item, use setEnabled(enable) instead.
//        e.getPresentation().setEnabledAndVisible(enable);
//    }

//    @Override
//    public void update(AnActionEvent e) {
//        super.update(e);
//        Project project = e.getProject();
//
////        VirtualFile file = project.getProjectFile();
////        System.out.println(file.getName());
//
////        SelectionModel selectionModel = project.getViewManager().getSelectionManager().getSelectionModel();
////        VirtualFile file = (VirtualFile) selectionModel.getSelectedItem();
////        if (file != null) {
////            // Use the selected file
////        }
//
////        ProjectView projectView = ProjectView.getInstance(project);
////        VirtualFile[] files = projectView.getSelectedFiles();
////        if (files != null && files.length > 0) {
////            VirtualFile file = files[0];
////            // Use the selected file
////        }
//
////        VirtualFile[] files = DataManager.getInstance().getDataContext(project.).getData(PlatformDataKeys.VIRTUAL_FILE_ARRAY);
////        if (files != null && files.length > 0) {
////            VirtualFile file = files[0];
////            // Use the selected file
////            System.out.println("Selected file: " + file.getName());
////        }
//
//
////        if (project != null) {
////            e.getPresentation().setEnabled(true);
////        } else {
////            e.getPresentation().setEnabled(false);
////        }
//    }

}
