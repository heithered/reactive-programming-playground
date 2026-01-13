package com.heithered.sec09;

import com.heithered.common.Util;
import com.heithered.sec09.client.ExternalServiceClient;
import reactor.core.publisher.Flux;

public class Lec13ConcatMap {

    public static void main(String[] args) {

        var client = new ExternalServiceClient();


        Flux.range(1, 10)
                .concatMap(client::getProduct)
                .subscribe(Util.subscriber());

        Util.sleepSeconds(5);
    }
}
