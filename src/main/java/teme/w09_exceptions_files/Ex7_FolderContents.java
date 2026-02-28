package teme.w09_exceptions_files;

import java.io.File;
import java.util.Arrays;

class Ex7_FolderContents {

    public static void main(String[] args) {
        String filePath = "/Dans";
        File file = new File(filePath);

        displayFilesSortedDescendingBySize(file);

        displayFilesSortedByDirectoriesThenFiles(file);

        System.out.println("\nTotal size is: " + getFolderSize(file));
    }

    private static void displayFilesSortedByDirectoriesThenFiles(File file) {
        System.out.println("\n -------------------\nAfter sort: \n");
        Arrays.stream(file.listFiles())
                .sorted((f1, f2) -> compareFiles(f1, f2))
                .forEach(f -> System.out.println("Name: " + f.getName() + ". \n And size is: " + f.length()));
    }

    private static void displayFilesSortedDescendingBySize(File file) {
        Arrays.stream(file.listFiles())
                .sorted((f1, f2) -> (int) (f2.length() - f1.length()))
                .forEach(f -> System.out.println("Name: " + f.getName() + ". And size is: " + f.length()));
    }

    private static int compareFiles(File f1, File f2) {
        if (f1.isDirectory() && !f2.isDirectory()) {
            return -1;
        } else if (!f1.isDirectory() && f2.isDirectory()) {
            return 1;
        } else if (f1.isDirectory() && f2.isDirectory()) {
            return 0;
        } else { //files
            return (int) (f2.length() - f1.length());
        }
    }

    public static long getFolderSize(File directory) {
        long length = 0;
        for (File file : directory.listFiles()) {
            if (file.isFile())
                length += file.length();
            else
                length += getFolderSize(file);
        }
        return length;
    }
}
