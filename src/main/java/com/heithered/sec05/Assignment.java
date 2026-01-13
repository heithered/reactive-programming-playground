package com.heithered.sec05;

import com.heithered.common.Util;
import com.heithered.sec05.client.ExternalServiceClient;
import reactor.core.publisher.Flux;

public class Assignment {

    public static void main(String[] args) {

        var client = new ExternalServiceClient();

        for (int i = 1; i < 5; i++) {
            client.getProductName(i)
                    .subscribe(Util.subscriber());
        }

        Util.sleepSeconds(5);

    }
}
