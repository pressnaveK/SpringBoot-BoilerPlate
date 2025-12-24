package com.app.user.global.security;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Objects;

@Component
public class RSAKeyProvider {

    private final PrivateKey privateKey;
    private final PublicKey publicKey;

    public RSAKeyProvider() throws Exception {
        this.privateKey = loadPrivateKey();
        this.publicKey = loadPublicKey();
    }

    public PrivateKey getPrivateKey() {
        return privateKey;
    }

    public PublicKey getPublicKey() {
        return publicKey;
    }
    private PrivateKey loadPrivateKey() throws Exception {
        return loadPrivateKey("keys/private.pem");
    }
    private PublicKey loadPublicKey() throws Exception {
        return loadPublicKey("keys/public.pem");
    }

    private PrivateKey loadPrivateKey(String path ) throws Exception {
        String key = new String(
                Objects.requireNonNull(
                        getClass().getClassLoader().getResourceAsStream(path)
                ).readAllBytes(),
                StandardCharsets.UTF_8
        );

        key = key.replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");

        byte[] decoded = Base64.getDecoder().decode(key);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA").generatePrivate(spec);
    }

    private PublicKey loadPublicKey(String path) throws Exception {
        String key = new String(
                Objects.requireNonNull(
                        getClass().getClassLoader().getResourceAsStream(path)
                ).readAllBytes(),
                StandardCharsets.UTF_8
        );

        key = key.replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");

        byte[] decoded = Base64.getDecoder().decode(key);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA").generatePublic(spec);
    }
}
