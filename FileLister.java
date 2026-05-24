import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileLister {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java FileLister <directory-path>");
            System.exit(1);
        }

        Path directory = Paths.get(args[0]);

        if (!Files.exists(directory)) {
            System.err.println("Directory does not exist: " + directory);
            System.exit(1);
        }

        if (!Files.isDirectory(directory)) {
            System.err.println("Path is not a directory: " + directory);
            System.exit(1);
        }

        File folder = directory.toFile();
        File[] files = folder.listFiles();

        if (files == null || files.length == 0) {
            System.out.println("No files found in directory: " + directory);
            return;
        }

        System.out.printf("%-40s %-15s %12s%n", "File Name", "Extension", "Size (bytes)");
        System.out.println("--------------------------------------------------------------------------------");

        for (File file : files) {
            if (file.isFile()) {
                String fileName = file.getName();
                String extension = getFileExtension(fileName);
                long size = file.length();
                System.out.printf("%-40s %-15s %12d%n", fileName, extension, size);
            }
        }
    }

    private static String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot <= 0 || lastDot == fileName.length() - 1) {
            return "";
        }
        return fileName.substring(lastDot + 1);
    }
}
