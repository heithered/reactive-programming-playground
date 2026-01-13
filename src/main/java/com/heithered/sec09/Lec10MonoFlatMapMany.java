package com.heithered.sec09;

import com.heithered.common.Util;
import com.heithered.sec09.applications.OrderService;
import com.heithered.sec09.applications.UserService;

public class Lec10MonoFlatMapMany {

    public static void main(String[] args) {

        UserService.getUserId("jake")
                .flatMapMany(OrderService::getUserOrders)
                .subscribe(Util.subscriber());


        Util.sleepSeconds(3);

    }
}
