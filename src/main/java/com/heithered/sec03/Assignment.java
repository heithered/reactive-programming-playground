package com.heithered.sec03;

import com.heithered.common.Util;
import com.heithered.sec03.assignment.StockPriceObserver;
import com.heithered.sec03.client.ExternalServiceClient;

public class Assignment {

    public static void main(String[] args) {

        var client = new ExternalServiceClient();
        var subscriber = new StockPriceObserver();

        client.getPriceChanges()
                        .subscribe(subscriber);

        Util.sleepSeconds(20);
    }
}
