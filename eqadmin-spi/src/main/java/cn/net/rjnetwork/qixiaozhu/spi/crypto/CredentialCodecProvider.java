package cn.net.rjnetwork.qixiaozhu.spi.crypto;

/**
 * Public contract for encrypting third-party credentials before they are stored
 * (AI api keys, SMS AK/SK, webhook secrets, channel passwords).
 *
 * <p>Hosts wrap their configured AES key so plugins do not each carry a private
 * {@code AesUtils}/{@code *SecretCryptoService} copy with a different key source,
 * a different mode and no way to read what a sibling plugin wrote.</p>
 *
 * <p>Stored form is {@code ENC(<base64>)}; a value without that envelope is
 * treated as legacy plaintext and returned unchanged, so enabling the key never
 * requires a data migration. When the host has no key configured, encryption
 * degrades to plaintext storage and the value still round-trips — refusing to
 * save is worse than saving unencrypted, and the host logs it once.</p>
 *
 * <p>Implementations must be thread-safe and must never throw on decrypt:
 * a rotated key has to degrade to the stored value, not break the whole page.</p>
 */
public interface CredentialCodecProvider {

    /** Whether the host has an encryption key configured. */
    boolean isEnabled();

    /** Whether the stored value is an {@code ENC(...)} envelope. */
    boolean isEncrypted(String storedValue);

    /** Encrypt before persisting; blank or already-encrypted values are returned as-is. */
    String encrypt(String plainText);

    /** Decrypt after reading; legacy plaintext and decrypt failures return the stored value. */
    String decrypt(String storedValue);

    /**
     * Display value with the secret hidden (head and tail kept so operators can
     * tell which key it is). Never returns the plaintext.
     */
    String mask(String storedValue);

    /** Whether a submitted value is blank or a mask echoed back by the form. */
    boolean isBlankOrMasked(String value);

    /**
     * Save-time resolution: an untouched (blank or masked) submission keeps the
     * stored value, otherwise the submission is encrypted. Without this, a form
     * that re-posts its own mask overwrites the real secret with the mask.
     */
    String resolveForSave(String incomingValue, String storedValue);
}
