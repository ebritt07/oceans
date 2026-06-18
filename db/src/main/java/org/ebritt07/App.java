package org.ebritt07;

import software.amazon.dynamodb.services.local.main.ServerRunner;
import software.amazon.dynamodb.services.local.server.DynamoDBProxyServer;

public class App {
    static String PORT = "9001";
    public static void main(String[] args) throws Exception {
        String[] localArgs = {"-inMemory", "-port", PORT};
        System.out.println("starting dynamo locally");
        DynamoDBProxyServer server = ServerRunner.createServerFromCommandLineArgs(localArgs);
        server.start();
        System.out.println("started!");
    }
}
