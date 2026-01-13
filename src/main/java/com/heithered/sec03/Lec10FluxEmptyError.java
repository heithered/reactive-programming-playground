package com.heithered.sec03;

import com.heithered.common.Util;
import reactor.core.publisher.Flux;

public class Lec10FluxEmptyError {

    public static void main(String[] args) {

        Flux.empty()
                .log()
                .subscribe(Util.subscriber());

        Flux.error(new RuntimeException())
                .log()
                .subscribe(Util.subscriber());

    }
}
