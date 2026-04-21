/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package thirdparty_merchantid;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class TripleDes {
  public static String encrypt(String data, String key) throws Exception {
    Cipher cipher = Cipher.getInstance("TripleDES");
    MessageDigest md5 = MessageDigest.getInstance("MD5");
    md5.update(key.getBytes(), 0, key.length());
    String keymd5 = (new BigInteger(1, md5.digest())).toString(16).substring(0, 24);
    SecretKeySpec keyspec = new SecretKeySpec(keymd5.getBytes(), "TripleDES");
    cipher.init(1, keyspec);
    byte[] stringBytes = data.getBytes();
    byte[] raw = cipher.doFinal(stringBytes);
    String base64 = Base64.getEncoder().encodeToString(raw);
    return base64;
  }
  
  public static String decrypt(String data, String key) throws Exception {
    Cipher cipher = Cipher.getInstance("TripleDES");
    MessageDigest md5 = MessageDigest.getInstance("MD5");
    md5.update(key.getBytes(), 0, key.length());
    String keymd5 = (new BigInteger(1, md5.digest())).toString(16).substring(0, 24);
    SecretKeySpec keyspec = new SecretKeySpec(keymd5.getBytes(), "TripleDES");
    cipher.init(2, keyspec);
    byte[] raw = Base64.getDecoder().decode(data);
    byte[] stringBytes = cipher.doFinal(raw);
    String result = new String(stringBytes);
    return result;
  }
}
