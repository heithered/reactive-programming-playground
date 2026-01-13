package com.heithered.sec05;

import com.heithered.common.Util;
import reactor.core.publisher.Flux;

public class Lec02HandleUnitAssignment {

    public static void main(String[] args) {

        Flux.<String>generate(sink -> sink.next(Util.faker().country().name()))
                .handle((item, sink) -> {
                    sink.next(item);
                    if (item.equalsIgnoreCase("canada")) {
                        sink.complete();
                    }
                })
                .subscribe(Util.subscriber());

    }
}
