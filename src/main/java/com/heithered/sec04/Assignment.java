package com.heithered.sec04;

import com.heithered.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

public class Assignment {

    private static final Logger log = LoggerFactory.getLogger(Assignment.class);

    public static void main(String[] args) {

        Flux.<String>generate(synchronousSink -> {

            var country = Util.faker().country().name();
            synchronousSink.next(country);
        })
                .takeUntil(country -> country.equalsIgnoreCase("canada"))
                .subscribe(Util.subscriber());

    }
}
