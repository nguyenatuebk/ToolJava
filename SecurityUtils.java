/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thirdparty_merchantid;

/**
 *
 * @author Admin
 */

//import com.mobicast.gateway.exception.model.JWTParsingException;
//import com.mobicast.gateway.model.Common;
//import com.mobicast.gateway.model.tpay.TPayErrorCode;
//import com.mobicast.gateway.utils.JWTUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.util.Base64Utils;

public class SecurityUtils {
//  private static final Logger log = LogManager.getLogger(com.mobicast.gateway.utils.SecurityUtils.class);
  
  static String SECRET = "secret_key";
  
  static String TOKEN_PREFIX = "Bearer";
  
  public static String encode(String hash) {
    return Base64Utils.encodeToString(hash.getBytes());
  }
  
//  public static Common decode(String jwtToken) {
//    Common common = new Common();
//    String subject = JWTUtils.getSubject(jwtToken);
//    byte[] decode = Base64Utils.decode(subject.getBytes());
//    subject = new String(decode);
//    String[] splitArr1 = subject.split("---");
//    common.setMsisdn(splitArr1[0]);
//    String[] splitArr2 = splitArr1[1].split("&&&");
//    common.setSessionId(splitArr2[0]);
//    String[] splitArr3 = splitArr2[1].split("###");
//    common.setToken(splitArr3[0]);
//    String[] splitArr4 = splitArr3[1].split("@@@");
//    if (splitArr4.length > 1) {
//      common.setCustId(splitArr4[0]);
//      common.setMerchantId(splitArr4[1]);
//    } else {
//      common.setCustId(splitArr3[1]);
//    } 
//    return common;
//  }
  
  public static String encodeKey(String text) throws Exception {
    KeyGenerator keygenerator = KeyGenerator.getInstance("DES");
    SecretKey myDesKey = keygenerator.generateKey();
    Cipher desCipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
    desCipher.init(1, myDesKey);
    byte[] textEncrypted = desCipher.doFinal(text.getBytes());
    return Base64.getEncoder().encodeToString(textEncrypted);
  }
//  
//  public static Common decodeJwtToken(String jwtToken) {
//    try {
//      Jws<Claims> jwtParser = Jwts.parser().setSigningKey(SECRET).parseClaimsJws(jwtToken.replace(TOKEN_PREFIX, ""));
//      String subject = new String(Base64Utils.decode(((Claims)jwtParser.getBody()).getSubject().getBytes()));
//      String[] splitArr1 = subject.split("---");
//      String[] splitArr2 = splitArr1[1].split("&&&");
//      String[] splitArr3 = splitArr2[1].split("###");
//      Common common = new Common();
//      common.setMsisdn(splitArr1[0]);
//      common.setSessionId(splitArr2[0]);
//      common.setToken(splitArr3[0]);
//      common.setCustId(splitArr3[1]);
//      common.setExp(((Claims)jwtParser.getBody()).getExpiration());
//      return common;
//    } catch (JwtException jwtException) {
//      log.error("Error when parsing JWT Token: {}", jwtException.getMessage());
//      throw new JWTParsingException(TPayErrorCode.UNAUTHORIZED.getErrorCode(), TPayErrorCode.UNAUTHORIZED.getErrorMsg());
//    } 
//  }
  
  public static void main(String[] args) throws Exception {
    Long id = Long.valueOf(System.currentTimeMillis());
    String checksum = Base64Utils.encodeToString(id.toString().getBytes());
    String secretKey = encodeKey("GIMASYS_TEST");
    System.out.println(id + " === " + checksum + " === " + secretKey);
  }
}

