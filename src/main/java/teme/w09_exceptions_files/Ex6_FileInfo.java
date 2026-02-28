package teme.w09_exceptions_files;

import java.io.File;

class Ex6_FileInfo {

    public static void main(String[] args) {

        String filePath = "/Dans";
        File file = new File(filePath);

        if (!file.exists()) {
            System.err.println("File not found!");
        } else {
            System.out.println("File exists!");
            System.out.println("File absolute path: " + file.getAbsolutePath());
            System.out.println("File is directory? " + file.isDirectory());
            System.out.println("File size is: " + file.length());
            System.out.println("Last update: " + file.lastModified());
            System.out.println("Is it writable? " + file.canWrite());
        }
    }
}
