package DSE_Task6;

import cipherService.CipherService.EncryptedMessage;
import cipherService.CipherService.TextMessage;
import cipherService.cipherServiceGrpc.cipherServiceImplBase;
import io.grpc.stub.StreamObserver;

public class CipherServiceServant extends cipherServiceImplBase{
	@Override
	public void decryptMessage(EncryptedMessage request, StreamObserver<TextMessage> responseObserver) {
		System.out.println("Invoked servant");
		String decryptedContent = rot13(request.getContent());
        TextMessage response = TextMessage.newBuilder()
                .setContent(decryptedContent)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
	}
	
	@Override
	public void encryptMessage(TextMessage request, StreamObserver<EncryptedMessage> responseObserver) {
		System.out.println("Invoked servant");
		String encryptedContent = rot13(request.getContent());
        EncryptedMessage response = EncryptedMessage.newBuilder()
                .setContent(encryptedContent)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
	}
	
    private static String rot13(String input) {
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                // Rotate lowercase letters
                c = (char) (((c - 'a' + 13) % 26) + 'a');
            } else if (c >= 'A' && c <= 'Z') {
                // Rotate uppercase letters
                c = (char) (((c - 'A' + 13) % 26) + 'A');
            } else if (c >= '0' && c <= '9') {
                // Rotate digits (ROT5)
                c = (char) (((c - '0' + 5) % 10) + '0');
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
