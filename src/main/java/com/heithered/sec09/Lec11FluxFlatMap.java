package com.heithered.sec09;

import com.heithered.common.Util;
import com.heithered.sec09.applications.OrderService;
import com.heithered.sec09.applications.User;
import com.heithered.sec09.applications.UserService;

public class Lec11FluxFlatMap {

    public static void main(String[] args) {

        UserService.getAllUsers()
                .map(User::id)
                .flatMap(OrderService::getUserOrders)
                .subscribe(Util.subscriber());

        Util.sleepSeconds(5);

    }

}
