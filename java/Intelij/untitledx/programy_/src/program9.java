import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;

public class program9 {

    static Scanner sc = new Scanner(System.in);
    static File passwordFile = new File("password.txt");

    public static void main(String[] args) throws InterruptedException {

        File notebookFile = new File("file.txt");
        File blockFile = new File("text.txt");


        if (blockFile.exists()) {
            try (Scanner reader = new Scanner(blockFile)) {

                if (reader.hasNextLine() && reader.nextLine().equals("BLOCKED")) {
                    System.out.println("SYSTEM BLOCKED");
                    System.out.println("Contact the administrator");
                    System.out.println("622-464-449");
                    return;
                }

            } catch (FileNotFoundException e) {
                System.out.println("Block file error");
            }
        }


        if (!passwordFile.exists()) {
            try (PrintWriter passwordWriter = new PrintWriter(passwordFile)) {
                passwordWriter.println("P@ssw0rd");
            } catch (FileNotFoundException e) {
                System.out.println("Password file error");
            }
        }


        String actualPassword = "";

        try (Scanner passwordFileSc = new Scanner(passwordFile)) {

            if (passwordFileSc.hasNextLine()) {
                actualPassword = passwordFileSc.nextLine();
            }

        } catch (FileNotFoundException e) {
            System.out.println("Password read error");
        }

        int attempt = 0;
        boolean unlocked = false;


        for (int i = 0; i < 3; i++) {

            attempt++;
            System.out.println("Attempt " + attempt + " of 3");
            System.out.print("Enter password: ");

            String password = sc.nextLine();

            if (password.equals(actualPassword)) {
                System.out.println("Unlocked");
                unlocked = true;
                menu(notebookFile);
                break;
            } else {
                System.out.println("Wrong password");
            }
        }


        if (!unlocked) {
            try (PrintWriter writer = new PrintWriter(blockFile)) {
                writer.println("BLOCKED");
            } catch (IOException e) {
                System.out.println("Error writing file");
            }

            System.out.println("SYSTEM BLOCKED\nContact the administrator\n622-464-449");
        }
    }


    public static void menu(File notebookFile) throws InterruptedException {

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 => write to notebook");
            System.out.println("2 => change password");
            System.out.println("3 => show notebook");
            System.out.println("0 => log out");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    writeToNotebook(notebookFile);
                    break;

                case 2:
                    changePassword(passwordFile);
                    break;

                case 3:
                    readNotebook(notebookFile);
                    break;

                case 0:
                    System.out.println("Logged out");
                    Thread.sleep(200);
                    return;

                default:
                    System.out.println("Wrong option");
            }
        }
    }


    public static void writeToNotebook(File file) throws InterruptedException{

        try {

            if (!file.exists()) {
                file.createNewFile();
            }

            try (PrintWriter writer = new PrintWriter(new FileWriter(file, true))) {

                System.out.println("if you want stop writing write:!@!\npress ENTER to start writing");
                sc.nextLine();



                while(true) {

                    System.out.println("Write:");
                    String text = sc.nextLine();
                    if(text.equals("!@!")){
                        break;
                    }
                    writer.println(text);
                }
                Thread.sleep(300);
                System.out.println("Saved");
            }

        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }


    public static void readNotebook(File file) {

        if (!file.exists()) {
            System.out.println("Notebook is empty");
            return;
        }

        try (Scanner reader = new Scanner(file)) {

            System.out.println("\n===== NOTEBOOK =====");

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            System.out.println("\nPress ENTER to exit");
            sc.nextLine();

        } catch (FileNotFoundException e) {
            System.out.println("Error reading file");
        }
    }

    public static void changePassword(File passwordFile) {

        try {

            Scanner reader = new Scanner(passwordFile);
            String currentPassword = reader.nextLine();
            reader.close();

            System.out.print("Enter current password: ");
            String oldPassword = sc.nextLine();

            if (!oldPassword.equals(currentPassword)) {
                System.out.println("Wrong password");
                return;
            }

            System.out.print("Enter new password: ");
            String newPassword = sc.nextLine();

            System.out.print("Repeat new password: ");
            String repeat = sc.nextLine();

            if (!newPassword.equals(repeat)) {
                System.out.println("Passwords do not match");
                return;
            }

            try (PrintWriter writer = new PrintWriter(passwordFile)) {
                writer.println(newPassword);
            }

            System.out.println("Password changed successfully");

        } catch (FileNotFoundException e) {
            System.out.println("Password file error");
        }
    }
}