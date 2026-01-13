package com.heithered.sec04;

import com.heithered.common.Util;

import java.nio.file.Path;

public class Lec09Assignment {

    public static void main(String[] args) {

        var path = Path.of("src/main/resources/sec04/file.txt");
        var fileReaderService = new FileReaderServiceImpl();
        fileReaderService.read(path)
                .takeUntil(s -> s.equalsIgnoreCase("line1234"))
                .subscribe(Util.subscriber());

    }
}
