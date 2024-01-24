package DSE_Task6;

import java.util.UUID;

import cipherService.CipherService.EncryptedMessage;
import cipherService.CipherService.TextMessage;
import cipherService.cipherServiceGrpc;
import cipherService.cipherServiceGrpc.cipherServiceBlockingStub;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;


public class CipherClient {

    private final cipherServiceBlockingStub blockingStub;
    private static CipherClient client;

    public CipherClient(ManagedChannel channel) {
        blockingStub = cipherServiceGrpc.newBlockingStub(channel);
    }

    public String encrypt(String text) {
        TextMessage request = TextMessage.newBuilder().setContent(text).build();
        EncryptedMessage response = blockingStub.encryptMessage(request);
        return response.getContent();
    }

    public String decrypt(String encryptedText) {
        EncryptedMessage request = EncryptedMessage.newBuilder().setContent(encryptedText).build();
        TextMessage response = blockingStub.decryptMessage(request);
        return response.getContent();
    }

    public static void main(String[] args) throws Exception {
        String target = "localhost:1234"; // Assuming the server is running on localhost and port 50051
        ManagedChannel channel = ManagedChannelBuilder.forTarget(target)
            .usePlaintext()
            .build();

        try {
            client = new CipherClient(channel);
            
            for(int i = 0; i < 10; i++) {
            	encryptAndDecrypt();	
            }
            
        } finally {
            channel.shutdownNow().awaitTermination(5, java.util.concurrent.TimeUnit.SECONDS);
        }
    }
    
    private static void encryptAndDecrypt() {
    	String randomString = UUID.randomUUID().toString();
        
    	System.out.println("Original Text: " + randomString);

        // Encrypt the text
        String encryptedText = client.encrypt(randomString);
        System.out.println("Encrypted Text: " + encryptedText);

        // Decrypt the text
        String decryptedText = client.decrypt(encryptedText);
        System.out.println("Decrypted Text: " + decryptedText);
        
        System.out.println("Original text equal to decrypted text: " + randomString.equals(decryptedText) + "\n");
    	
    }
}
