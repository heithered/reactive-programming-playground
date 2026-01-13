package com.heithered.sec04;

import com.heithered.common.Util;
import reactor.core.publisher.Flux;

public class Lec01FluxCreate {

    public static void main(String[] args) {

        Flux.create(fluxSink -> {
                String country;

                do {
                    country = Util.faker().country().name();
                    fluxSink.next(country);
                }
                while (!country.equalsIgnoreCase("Canada"));
                fluxSink.complete();
        })
                .subscribe(Util.subscriber());
    }
}
