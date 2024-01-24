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
    private final static int messagesAmount = 50;

    public CipherClient(ManagedChannel channel) {
        blockingStub = cipherServiceGrpc.newBlockingStub(channel);
    }

    public String encrypt(String text, boolean usePooling) {
        TextMessage request = TextMessage.newBuilder().setContent(text).build();
        EncryptedMessage response = usePooling
            ? blockingStub.encryptMessagePooling(request)
            : blockingStub.encryptMessageStatic(request);
        return response.getContent();
    }

    public String decrypt(String encryptedText, boolean usePooling) {
        EncryptedMessage request = EncryptedMessage.newBuilder().setContent(encryptedText).build();
        TextMessage response = usePooling
            ? blockingStub.decryptMessagePooling(request)
            : blockingStub.decryptMessageStatic(request);
        return response.getContent();
    }

    public static void main(String[] args) throws Exception {
        String target = "localhost:1234";
        ManagedChannel channel = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        String poolingPerformance;
        String staticPerformance;

        try {
            client = new CipherClient(channel);
            poolingPerformance = testPerformance(true);  
            staticPerformance = testPerformance(false);  
        } finally {
            channel.shutdownNow().awaitTermination(5, java.util.concurrent.TimeUnit.SECONDS);
        }
        System.out.println(poolingPerformance);
        System.out.println(staticPerformance);
    }

    private static String testPerformance(boolean usePooling) {
        String methodType = usePooling ? "Pooling" : "Static";
        

        long startTime = System.nanoTime();
        long startMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

        for (int i = 0; i < messagesAmount; i++) {
            String originalText = UUID.randomUUID().toString();
            System.out.println("Original message: " + originalText);
            
            String encryptedText = client.encrypt(originalText, usePooling);
            System.out.println("Encrypted message: " + encryptedText);
            
            String decryptedText = client.decrypt(encryptedText, usePooling);
            System.out.println("Decrypted message: " + decryptedText);
            
            System.out.println("Original message equals decrypted message: " + originalText.equals(decryptedText) + "\n");
        }

        long endTime = System.nanoTime();
        long endMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

        long duration = (endTime - startTime) / 1_000_000; // Convert to milliseconds
        long memoryUsed = (endMemory - startMemory) / 1_024; // Convert to kilobytes
        
        String result = "Testing " + methodType + " method: \nTime taken: " + duration + " ms \n" + "Memory used: " + memoryUsed + " KB\n";
        
        return result;
    }
}
