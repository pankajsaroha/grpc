package com.pankaj.grpc;

import io.grpc.stub.StreamObserver;

public class GreetingServiceImpl extends GreetingServiceGrpc.GreetingServiceImplBase{

    @Override
    public void greeting (GreetingServiceOuterClass.HelloRequest request,
                          StreamObserver<GreetingServiceOuterClass.HelloResponse> responseObserver) {
        System.out.println(request);

        GreetingServiceOuterClass.HelloResponse response =
                GreetingServiceOuterClass.HelloResponse.newBuilder()
                        .setGreeting("Hey there, " + request.getName())
                        .build();

        responseObserver.onNext(response);

        responseObserver.onCompleted();
    }
}
