package com.heithered.sec03;

import com.heithered.common.Util;
import reactor.core.publisher.Flux;

import java.util.List;

public class Lec04FluxFromStream {

    public static void main(String[] args) {

        var list = List.of(1,2,3,4);
        var stream = list.stream();

        var flux = Flux.fromStream(stream);

        flux.subscribe(Util.subscriber("sub1"));
        flux.subscribe(Util.subscriber("sub2"));

        var flux2 = Flux.fromStream(list::stream);

        flux2.subscribe(Util.subscriber("sub1"));
        flux2.subscribe(Util.subscriber("sub2"));

    }
}
