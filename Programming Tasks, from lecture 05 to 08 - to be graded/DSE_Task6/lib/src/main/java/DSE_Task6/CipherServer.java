package DSE_Task6;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;

public class CipherServer {
//	private final ELifecycleMgmtType lifecycleType = ELifecycleMgmtType.PerRequest;
    private final int port;
    private final Server server;

    public CipherServer(int port) throws IOException {
        this(ServerBuilder.forPort(port), port);
    }

    public CipherServer(ServerBuilder<?> serverBuilder, int port) {
        this.port = port;
        server = serverBuilder.addService(new Invoker())
                              .build();
    }

    public void start() throws IOException {
        server.start();
        System.out.println("Server started, listening on " + port);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.err.println("*** Shutting down gRPC server since JVM is shutting down");
            CipherServer.this.stop();
            System.err.println("*** Server shut down");
        }));
    }

    public void stop() {
        if (server != null) {
            server.shutdown();
        }
    }

    private void blockUntilShutdown() throws InterruptedException {
        if (server != null) {
            server.awaitTermination();
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        CipherServer server = new CipherServer(1234);
        server.start();
        server.blockUntilShutdown();
    }
}

