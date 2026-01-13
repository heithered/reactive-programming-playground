package com.heithered.sec09;

import com.heithered.common.Util;
import com.heithered.sec09.applications.*;
import reactor.core.publisher.Mono;


import java.util.List;

public class Lec16Assignment {

    record UserInformation(Integer userID, String username, Integer balance, List<Order> orders) {
    }

    public static void main(String[] args) {

        UserService.getAllUsers()
                .flatMap(Lec16Assignment::getUserInformation)
                .subscribe(Util.subscriber());

        Util.sleepSeconds(5);

    }

    private static Mono<UserInformation> getUserInformation(User user) {
        return Mono.zip(
                PaymentService.getUserBalance(user.id()),
                OrderService.getUserOrders(user.id()).collectList())
                .map(t -> new UserInformation(
                        user.id(),
                        user.userName(),
                        t.getT1(),
                        t.getT2()
                ));
    }


}
