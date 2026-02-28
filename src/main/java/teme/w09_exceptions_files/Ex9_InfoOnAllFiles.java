package teme.w09_exceptions_files;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

class Ex9_InfoOnAllFiles {

    public static void main(String[] args) {

        String filePath = "D:\\Workspace\\Cursuri";
        File file = new File(filePath);

        System.out.println("Total number of files is: " + getNumberOfFiles(file) + '\n');

        displayTop5BiggestFiles(file);

    }

    private static void displayTop5BiggestFiles(File file) {
        System.out.println("Top 5 biggest files are: ");
        getFiles(file)
                .stream()
                .sorted((f1, f2) -> (int) (f2.length() - f1.length()))
                .limit(5)
                .forEach(f -> System.out.println("Path: " + f.getAbsolutePath() + " , size: " + f.length()));
    }

    public static long getNumberOfFiles(File directory) {
        long numberOfFiles = 0;
        for (File file : directory.listFiles()) {
            if (file.isFile())
                numberOfFiles++;
            else
                numberOfFiles += getNumberOfFiles(file);
        }
        return numberOfFiles;
    }

    public static List<File> getFiles(File directory) {
        List<File> files = new ArrayList<>();
        for (File file : directory.listFiles()) {
            if (file.isFile())
                files.add(file);
            else
                files.addAll(getFiles(file));
        }
        return files;
    }
}
