import java.util.*;

public class Main {

    // Encrypt uppercase with positive key
    public static char EncryptTextForUpperCase(char letter, int key) {
        int AsciiValue = (int) letter;
        AsciiValue = AsciiValue - 65;
        AsciiValue = (AsciiValue + key) % 26;
        AsciiValue = AsciiValue + 65;
        return (char) AsciiValue;
    }

    // Encrypt lowercase with positive key
    public static char EncryptedTextForLowerCase(char letter, int key) {
        int AsciiValue = (int) letter;
        AsciiValue = AsciiValue - 97;
        AsciiValue = (AsciiValue + key) % 26;
        AsciiValue = AsciiValue + 97;
        return (char) AsciiValue;
    }

    // Encrypt uppercase with negative key
    public static char EncryptedTextForUpperCaseNegativeKey(char letter, int key) {
        int AsciiValue = (int) letter;
        AsciiValue = AsciiValue - 65;
        AsciiValue = (AsciiValue + key + 26) % 26;
        AsciiValue = AsciiValue + 65;
        return (char) AsciiValue;
    }

    // Encrypt lowercase with negative key
    public static char EncryptedTextForLowerCaseNegativeKey(char letter, int key) {
        int AsciiValue = (int) letter;
        AsciiValue = AsciiValue - 97;
        AsciiValue = (AsciiValue + key + 26) % 26;
        AsciiValue = AsciiValue + 97;
        return (char) AsciiValue;
    }

    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = Input.nextLine();

        System.out.println("Enter the key:");
        int key = Input.nextInt();

        String CipherText = "";

        for (int i = 0; i < str.length(); i++) {
            char chr = str.charAt(i);

            if (chr >= 'A' && chr <= 'Z') {
                if (key < 0) {
                    CipherText += EncryptedTextForUpperCaseNegativeKey(chr, key);
                } else {
                    CipherText += EncryptTextForUpperCase(chr, key);
                }
            } else if (chr >= 'a' && chr <= 'z') {
                if (key < 0) {
                    CipherText += EncryptedTextForLowerCaseNegativeKey(chr, key);
                } else {
                    CipherText += EncryptedTextForLowerCase(chr, key);
                }
            } else {
                // For characters other than letters, keep them unchanged
                CipherText += chr;
            }
        }

        System.out.println("The Encrypted text is : " + CipherText);
    }
}
