package DSE_Task6;

import cipherService.CipherService.EncryptedMessage;
import cipherService.CipherService.TextMessage;
import cipherService.cipherServiceGrpc.cipherServiceImplBase;
import io.grpc.stub.StreamObserver;

public class Invoker extends cipherServiceImplBase {
	private final CipherServiceServantPool servantPool = new CipherServiceServantPool();
	private final CipherServiceServant staticServant = new CipherServiceServant();
	
	@Override
	public void decryptMessageStatic(EncryptedMessage request, StreamObserver<TextMessage> responseObserver) {
		staticServant.decryptMessageStatic(request, responseObserver);
	}
	
	@Override
	public void decryptMessagePooling(EncryptedMessage request, StreamObserver<TextMessage> responseObserver) {
		CipherServiceServant servant = servantPool.borrowServant();
	    try {
	    	System.out.println("Borrowed servant for decryption");
	        servant.decryptMessagePooling(request, responseObserver);
	    } finally {
	    	servantPool.returnServant(servant);
	        System.out.println("Returned servant to pool after decryption \n");
	    }
	}
	
	@Override
	public void encryptMessageStatic(TextMessage request, StreamObserver<EncryptedMessage> responseObserver) {
		staticServant.encryptMessageStatic(request, responseObserver);
	}
	
	@Override
	public void encryptMessagePooling(TextMessage request, StreamObserver<EncryptedMessage> responseObserver) {
		CipherServiceServant servant = servantPool.borrowServant();
	    try {
	    	System.out.println("Borrowed servant for encryption");
	        servant.encryptMessagePooling(request, responseObserver);
	    } finally {
	    	servantPool.returnServant(servant);
	        System.out.println("Returned servant to pool after encryption \n");
	    }
	}
	

}
