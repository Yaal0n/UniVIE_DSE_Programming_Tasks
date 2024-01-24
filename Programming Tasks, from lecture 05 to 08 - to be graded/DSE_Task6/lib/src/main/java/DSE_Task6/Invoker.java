package DSE_Task6;

import cipherService.CipherService.EncryptedMessage;
import cipherService.CipherService.TextMessage;
import cipherService.cipherServiceGrpc.cipherServiceImplBase;
import io.grpc.stub.StreamObserver;

public class Invoker extends cipherServiceImplBase {
	
	@Override
	public void decryptMessage(EncryptedMessage request, StreamObserver<TextMessage> responseObserver) {
		CipherServiceServant servant = new CipherServiceServant();
		System.out.println("Created new servant");
		servant.decryptMessage(request, responseObserver);
		System.out.println("Destroyed servant \n");
	}
	
	@Override
	public void encryptMessage(TextMessage request, StreamObserver<EncryptedMessage> responseObserver) {
		CipherServiceServant servant = new CipherServiceServant();
		System.out.println("Created new servant");
        servant.encryptMessage(request, responseObserver);
        System.out.println("Destroyed servant \n");
	}
	

}
