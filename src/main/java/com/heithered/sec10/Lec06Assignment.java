package com.heithered.sec10;

import com.heithered.common.Util;
import com.heithered.sec10.assignment.PurchaseOrder;
import reactor.core.publisher.Flux;
import reactor.core.publisher.GroupedFlux;

import java.time.Duration;

public class Lec06Assignment {

    public static void main(String[] args) {

        eventStream()
                .groupBy(PurchaseOrder::category)
                .flatMap(Lec06Assignment::eventProcessor)
                .subscribe(Util.subscriber());


        Util.sleepSeconds(60);

    }

    private static Flux<PurchaseOrder> eventStream() {
        return Flux.interval(Duration.ofMillis(500))
                .map(i -> new PurchaseOrder(
                        Util.faker().commerce().productName(),
                        Util.faker().commerce().department(),
                        Util.faker().random().nextInt(10, 100)
                ));
    }

    private static Flux<PurchaseOrder> eventProcessor(GroupedFlux<String, PurchaseOrder> groupedFlux) {
        if (groupedFlux.key().contains("Kids")) {
            return groupedFlux.flatMap(purchaseOrder -> Flux.just(
                    new PurchaseOrder(
                            purchaseOrder.item(),
                            purchaseOrder.category(),
                            purchaseOrder.price()),
                    new PurchaseOrder(purchaseOrder.item(),
                            purchaseOrder.category(),
                            0)
            ));
        } else if (groupedFlux.key().contains("Automotive")) {
            return groupedFlux.map(purchaseOrder -> new PurchaseOrder(
                    purchaseOrder.item(),
                    purchaseOrder.category(),
                    purchaseOrder.price() + 100));
        }
        return groupedFlux;
    }

}
