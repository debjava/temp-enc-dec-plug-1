package com.ddlab.rnd.util;

import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.HexFormat;
import java.util.List;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class AppUtil {
	
	private static final String ENC_HEADER = "DDLABS";
    private static final String TYPE = "ENC";
    private static final String HEADER_LINE = ENC_HEADER + ":" + TYPE;
    private static final int KEY_LENGTH = 256;
    private static final int ITERATIONS = 65536;
    private static final String CIPHER_ALGO = "AES/GCM/NoPadding";
    private static final String SECRET_KEY_ALGO = "PBKDF2WithHmacSHA256";
    private static final String SECRET_KEY_SPEC = "AES";
    private static final String DEFAULT_PASS = "48617269724e616d614b6562616c616d47617469416e797468614e61737469";
	
	public static String stringToH(String inputTxt) {
        byte[] bytes = inputTxt.getBytes(StandardCharsets.UTF_8);
        String hText = HexFormat.of().formatHex(bytes);
        return hText;
    }
	
	public static String hToString(String inputH) {
		byte[] parsedBytes = HexFormat.of().parseHex(inputH);
        String plainText = new String(parsedBytes, StandardCharsets.UTF_8);
        return plainText;
	}
	
	public static void encFile(File inputFile, String password) throws Exception {
		password = (password == null) ? DEFAULT_PASS : password;
        SecureRandom random = new SecureRandom();

        byte[] salt = new byte[16];
        random.nextBytes(salt);

        SecretKey key = getKey(password, salt);

        byte[] iv = new byte[12];
        random.nextBytes(iv);

        Cipher cipher = Cipher.getInstance(CIPHER_ALGO);
        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(128, iv));

        byte[] fileData = Files.readAllBytes(inputFile.toPath());
        byte[] encrypted = cipher.doFinal(fileData);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        baos.write(salt);
        baos.write(iv);
        baos.write(encrypted);

        String base64Data = Base64.getEncoder().encodeToString(baos.toByteArray());

        // Write header + data
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(inputFile))) {
            writer.write(HEADER_LINE);
            writer.newLine();
            writer.write(base64Data);
        }
    }
	
	public static void decFile(File inputFile, String password) throws Exception {
		password = (password == null) ? DEFAULT_PASS : password;
        List<String> lines = Files.readAllLines(inputFile.toPath());

        if (lines.isEmpty()) {
            throw new RuntimeException("Invalid encrypted file");
        }

        String header = lines.get(0).trim();
        String base64Data = String.join("", lines.subList(1, lines.size()));

        // Validate header
        if (!header.startsWith(ENC_HEADER + ":")) {
            throw new RuntimeException("Unknown file format (missing header)");
        }

        String encType = header.split(":")[1];
		if (encType.equalsIgnoreCase(TYPE))
			toOriginalFile(base64Data, inputFile, password);
		else
			throw new RuntimeException("Unsupported encryption version: " + encType);
        		

//        switch (version) {
//            case "ENC":
//                decryptV1(base64Data, inputFile, password);
//                break;
//            default:
//                throw new RuntimeException("Unsupported encryption version: " + version);
//        }
    }
	
	private static void toOriginalFile(String base64Data, File outputFile, String password) throws Exception {
        byte[] fileBytes = Base64.getDecoder().decode(base64Data);

        byte[] salt = Arrays.copyOfRange(fileBytes, 0, 16);
        byte[] iv = Arrays.copyOfRange(fileBytes, 16, 28);
        byte[] encrypted = Arrays.copyOfRange(fileBytes, 28, fileBytes.length);

        SecretKey key = getKey(password, salt);

        Cipher cipher = Cipher.getInstance(CIPHER_ALGO);
        cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(128, iv));

        byte[] decrypted = cipher.doFinal(encrypted);

        Files.write(outputFile.toPath(), decrypted);
    }
	
	private static SecretKey getKey(String password, byte[] salt) throws Exception {
        SecretKeyFactory factory = SecretKeyFactory.getInstance(SECRET_KEY_ALGO);
        KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
        SecretKey tmp = factory.generateSecret(spec);
        return new SecretKeySpec(tmp.getEncoded(), SECRET_KEY_SPEC);
    }

}
