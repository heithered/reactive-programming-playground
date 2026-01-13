package com.heithered.sec10;

import com.heithered.common.Util;
import com.heithered.sec10.assignment.groupby.OrderProcessingService;
import com.heithered.sec10.assignment.groupby.PurchaseOrder;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec06GroupByAssignmentSolution {

    public static void main(String[] args) {

        orderStream()
                .filter(OrderProcessingService.canProcess())
                .groupBy(PurchaseOrder::category)
                .flatMap(groupedFlux -> groupedFlux.transform(OrderProcessingService.getProcessor(groupedFlux.key())))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(60);

    }

    private static Flux<PurchaseOrder> orderStream() {
        return Flux.interval(Duration.ofMillis(200))
                .map(i -> PurchaseOrder.create());
    }
}
