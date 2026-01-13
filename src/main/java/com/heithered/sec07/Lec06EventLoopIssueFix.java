package com.heithered.sec07;

import com.heithered.common.Util;
import com.heithered.sec07.client.ExternalServiceClient;
import reactor.core.scheduler.Schedulers;

public class Lec06EventLoopIssueFix {

    public static void main(String[] args) {

        var client =  new ExternalServiceClient();

        for (int i = 0; i < 5; i++) {
            client.getProductName(i)
                    .map(Lec06EventLoopIssueFix::process)
                    .subscribe(Util.subscriber());
        }

        Util.sleepSeconds(20);

    }

    private static String process(String input) {
        Util.sleepSeconds(1);
        return input + "-processed";
    }

}
