package com.heithered.sec09;

import com.heithered.common.Util;
import com.heithered.sec09.applications.PaymentService;
import com.heithered.sec09.applications.UserService;

public class Lec09MonoFlatMap {

    public static void main(String[] args) {

        UserService.getUserId("mike")
                .flatMap(PaymentService::getUserBalance)
                .subscribe(Util.subscriber());

    }
}
