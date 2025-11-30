package StringQ;

public class AESUtils {
    public static void main(String[] args) {
        String str = "Gaurav Jadhav";
        int secretKey = 12;
        System.out.println("Original data :"+ str);
        String encrypt = encrypt(str,secretKey);
        System.out.println("Encrypted data : "+encrypt);
        String decrypt = dencrypt(encrypt, secretKey);
        System.out.println("Decrypted data : "+decrypt);
    }
    static String encrypt(String data, int secretKey){
        String encryptData = " ";
        for (int i = 0; i < data.length(); i++) {
            char ch = data.charAt(i);
            ch += secretKey;
            encryptData = encryptData + ch;
        }
        return encryptData;
    }

    static String dencrypt(String encryptData, int secretKey){
        String decryptData = " ";
        for (int i = 0; i < encryptData.length(); i++) {
            char ch = encryptData.charAt(i);
            ch -= secretKey;
            decryptData = decryptData + ch;
        }
       return decryptData;
    }
}
