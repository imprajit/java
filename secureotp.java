import java.security.SecureRandom;
import java.util.Random;
public class secureotp {
    public static String generateOTP(int length) {
        String characters = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder otp = new StringBuilder();
        SecureRandom random = new SecureRandom();
        for (int i = 0; i < length; i++) {
            otp.append(characters.charAt(random.nextInt(characters.length())));
        }
        return otp.toString();
    }
    public static void main(String[] args) {
        int otpLength = 10;
        String otp = generateOTP(otpLength);
        System.out.println("Generated OTP: " + otp);
    }
}