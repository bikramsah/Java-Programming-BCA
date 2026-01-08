import javax.swing.*;
import java.io.File;

public class FileChooserExample {
    public static void main(String[] args) {
        // Create a JFileChooser
        JFileChooser fileChooser = new JFileChooser();
        
        // Allow both files and directories to be selected
        fileChooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        
        // Show the dialog for file and directory selection
        int result = fileChooser.showOpenDialog(null);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            // Get the selected file or directory
            File selectedFile = fileChooser.getSelectedFile();
            System.out.println("Selected: " + selectedFile.getAbsolutePath());
        } else {
            System.out.println("No file or directory selected.");
        }
    }
}
