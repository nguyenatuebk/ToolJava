/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thirdparty_merchantid;

/**
 *
 * @author Admin
 */

import com.dainv.mbclib.model.PartnerRequest;
import com.google.gson.Gson;
import java.io.ByteArrayOutputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Base64;
import javax.crypto.Cipher;
import org.apache.commons.codec.digest.DigestUtils;

public class CommonUtils {
  public static String createRequest(String checkSum, String func, String merchantId, String version, Object mBCRequest, String key) throws Exception {
    String encData = TripleDes.encrypt((new Gson()).toJson(mBCRequest), key);
    String checkSumHash = convertMd5(func + version + merchantId + encData + checkSum);
    PartnerRequest request = new PartnerRequest();
    request.setChecksum(checkSumHash);
    request.setEncData(encData);
    request.setFunction(func);
    request.setMerchantId(merchantId);
    request.setVersion(version);
    return (new Gson()).toJson(request);
  }
  
  public static String createRequestVoucher(String func, String merchantId, String version, Object mBCRequest, RSAPublicKey pubKey, RSAPrivateKey reqPrivKey) throws Exception {
    String encData = encryptData((new Gson()).toJson(mBCRequest), pubKey);
    String checkSumHash = signData(func + version + merchantId + encData, reqPrivKey);
    PartnerRequest request = new PartnerRequest();
    request.setChecksum(checkSumHash);
    request.setEncData(encData);
    request.setFunction(func);
    request.setMerchantId(merchantId);
    request.setVersion(version);
    return (new Gson()).toJson(request);
  }
  
  public static String encryptData(String data, RSAPublicKey pubKey) {
    try {
      byte[] arrData = data.getBytes();
      int keySize = pubKey.getModulus().bitLength() / 8;
      int maxLength = keySize - 32;
      int dataLength = arrData.length;
      int iterations = dataLength / maxLength;
      Cipher c = Cipher.getInstance("RSA");
      c.init(1, pubKey);
      ByteArrayOutputStream bOutput = new ByteArrayOutputStream();
      for (int i = 0; i <= iterations; i++) {
        byte[] tempBuffer = new byte[(dataLength - maxLength * i > maxLength) ? maxLength : (dataLength - maxLength * i)];
        System.arraycopy(arrData, maxLength * i, tempBuffer, 0, tempBuffer.length);
        byte[] encryptedBytes = c.doFinal(tempBuffer);
        bOutput.write(encryptedBytes, 0, encryptedBytes.length);
      } 
      byte[] arrEncData = bOutput.toByteArray();
      return Base64.getEncoder().encodeToString(arrEncData);
    } catch (Exception ex) {
      return ex.toString();
    } 
  }
  
  public static String signData(String data, PrivateKey privKey) {
    try {
      Signature signature = Signature.getInstance("SHA256withRSA");
      signature.initSign(privKey);
      signature.update(data.getBytes());
      return Base64.getEncoder().encodeToString(signature.sign());
    } catch (InvalidKeyException|NoSuchAlgorithmException|java.security.SignatureException ex) {
      return ex.toString();
    } 
  }
  
  public static String getResponseVoucher(String encData, RSAPrivateKey privKey) {
    try {
      byte[] arrBase64 = Base64.getDecoder().decode(encData);
      int dwKeySize = privKey.getModulus().bitLength();
      int maxLength = dwKeySize / 8;
      int dataLength = arrBase64.length;
      int iterations = dataLength / maxLength;
      Cipher c = Cipher.getInstance("RSA");
      c.init(2, privKey);
      ByteArrayOutputStream bOutput = new ByteArrayOutputStream();
      for (int i = 0; i < iterations; i++) {
        byte[] tempBuffer = new byte[(dataLength - maxLength * i > maxLength) ? maxLength : (dataLength - maxLength * i)];
        System.arraycopy(arrBase64, maxLength * i, tempBuffer, 0, tempBuffer.length);
        byte[] encryptedBytes = c.doFinal(tempBuffer);
        bOutput.write(encryptedBytes, 0, encryptedBytes.length);
      } 
      byte[] arrDecryptData = bOutput.toByteArray();
      String decryptData = new String(arrDecryptData);
      return decryptData;
    } catch (Exception ex) {
      return ex.toString();
    } 
  }
  
  public static String getResponse(String encData, String key) throws Exception {
    return TripleDes.decrypt(encData, key);
  }
  
  public static String convertMd5(String text) throws NoSuchAlgorithmException {
    return DigestUtils.md5Hex(text);
  }
  
    public static void main(String[] args) throws Exception {
//String createRequest(String checkSum, String func, String merchantId, String version, Object mBCRequest, String key)

//Viettech
         String mbcRequest = null;// Load package thì mbcRequest=null
//        String data = createRequest(
//                "MTc3NTAzNTEzNjgzNQ==", // checksum do MBC cung cấp
//                "mb_getAvailablePackages", // tên function mô tả ở từng API
//                "1775035136835", // merchantId do MBC cung cấp
//                "1.0", // version MBC cung cấp
//                mbcRequest, // mbcRequest mô tả trong Decrypt EncData
//                "VhNHrmDvHrYwmIv1/pLFIg==" // key do MBC cung cấp
//        );
        
//        String data = createRequest(
//                "MTYzMDQ4NzgzNzQ2NA==", // checksum do MBC cung cấp
//                "mb_getListMainPackageForShop", // tên function mô tả ở từng API
//                "1630487837464", // merchantId do MBC cung cấp
//                "1.0", // version MBC cung cấp
//                mbcRequest, // mbcRequest mô tả trong Decrypt EncData
//                "3e1JK4YC55yU5l8UvGv01Q==" // key do MBC cung cấp
//        );
        
        
                String data = createRequest(
                "MTc3NjU3MjQ2NDk2Mw==", // checksum do MBC cung cấp
                "mb_checkPartnerOrderStatus", // tên function mô tả ở từng API
                "1776572464963", // merchantId do MBC cung cấp
                "1.0", // version MBC cung cấp
                mbcRequest, // mbcRequest mô tả trong Decrypt EncData
                "73UlH6HoUbzSqd1mJkcSLQ==" // key do MBC cung cấp
        );
        System.out.println(data);
  }
}
