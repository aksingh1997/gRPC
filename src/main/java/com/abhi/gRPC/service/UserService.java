package com.abhi.gRPC.service;

import com.abhi.MobilePhone;
import com.abhi.UserId;
import com.abhi.UserProfile;
import com.abhi.UserProfileServiceGrpc;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class UserService extends UserProfileServiceGrpc.UserProfileServiceImplBase {

    // Tip: to bring this override method, just write the method name defined in proto here, intellij will automatically suggest the override method
    @Override
    public void getUserProfile(UserId request, StreamObserver<UserProfile> responseObserver) {
        int userId = request.getId();
        MobilePhone mobile1 = MobilePhone.newBuilder().setMobileBrand("Apple").build();
        MobilePhone mobile2 = MobilePhone.newBuilder().setMobileBrand("Samsung").build();
        UserProfile userProfile = UserProfile.newBuilder().setUserId(userId)
                .setName("Abhi")
                .addMobilePhones(0, mobile1) // List<MobilePhone> is already initialized in grpc implementation, we can simply put values with their index in list.
                .addMobilePhones(1, mobile2)
                .build();
        responseObserver.onNext(userProfile);
        responseObserver.onCompleted();
    }
}
