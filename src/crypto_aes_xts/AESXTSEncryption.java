package crypto_aes_xts;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.KXTSBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.SecureRandom;

public class AESXTSEncryption {
    public static void main(String[] args)  throws InterruptedException{
        try {
            // Rastgele anahtar ve tweak oluşturma
            byte[] masterKey = new byte[32]; // 256-bit anahtar
            byte[] tweak = new byte[16];    // 128-bit tweak
            SecureRandom secureRandom = new SecureRandom();
            secureRandom.nextBytes(masterKey);
            secureRandom.nextBytes(tweak);
            
            // Keyleri yazdır
            printKey(masterKey);
            printKey(tweak);
            
            // Dosya şifreleme ve çözme
            encryptFile("carlsen.png", "encrypted.enc", masterKey, tweak);
            System.out.println("Başarıyla Şifrelendi!");
            decryptFile("encrypted.enc", "decrypted.png", masterKey, tweak);
            System.out.println("Başarıyla Çözüldü!");

            System.out.println("------------------------------------------\n> Şifreleme ve çözme işlemleri tamamlandı.");
            
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void encryptFile(String inputFile, String outputFile, byte[] key, byte[] tweak) throws Exception {
        processFile(true, inputFile, outputFile, key, tweak);
    }

    public static void decryptFile(String inputFile, String outputFile, byte[] key, byte[] tweak) throws Exception {
        processFile(false, inputFile, outputFile, key, tweak);
    }

    private static void processFile(boolean forEncryption, String inputFile, String outputFile, byte[] key, byte[] tweak) throws Exception {

        BlockCipher engine = new AESEngine(); // AES motoru
        KXTSBlockCipher xtsCipher = new KXTSBlockCipher(engine); // XTS modunda AES kullanımı

        // Parametreleri ayarla
        ParametersWithIV params = new ParametersWithIV(new KeyParameter(key), tweak); // Anahtar ve tweak parametrelerini ayarla
        xtsCipher.init(forEncryption, params); // Şifreleme veya çözme için başlat

        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            byte[] inputBuffer = new byte[16]; // AES blok boyutu (16 byte)
            byte[] outputBuffer = new byte[16];
            int bytesRead;

            while ((bytesRead = fis.read(inputBuffer)) != -1) {
                // Blok boyutunun altında okuma yapılırsa kalan kısmı sıfırla
                if (bytesRead < 16) {
                    for (int i = bytesRead; i < 16; i++) {
                        inputBuffer[i] = 0;
                    }
                }

                // Veriyi şifrele veya çöz // Blokları işleyip şifrele veya çöz
                int processedBytes = xtsCipher.processBytes(inputBuffer, 0, 16, outputBuffer, 0);
                fos.write(outputBuffer, 0, processedBytes);
            }

            // Finalize işlemini gerçekleştir
            int finalBytes = xtsCipher.doFinal(outputBuffer, 0);
            fos.write(outputBuffer, 0, finalBytes);
        }
    }

    private static void printKey(byte[] key) throws Exception{
    	
    	if(key.length == 32) {
    		System.out.print(" Master Key: ");
    	}else {
    		System.out.print(" Tweak Key: ");
    	}
    	
    	for(var e : key) {
    		System.out.print(e);
    	}
    	System.out.println();
    }


}
