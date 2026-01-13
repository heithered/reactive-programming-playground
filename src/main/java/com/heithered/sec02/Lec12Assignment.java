package com.heithered.sec02;

import com.heithered.assignment.FileServiceImpl;
import com.heithered.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Lec12Assignment {

    private static final Logger log = LoggerFactory.getLogger(Lec12Assignment.class);

    public static void main(String[] args) {

        var fileService = new FileServiceImpl();

        fileService.write("file.txt", "This is a text file")
                        .subscribe(Util.subscriber());

        fileService.read("file.txt")
                .subscribe(Util.subscriber());

        fileService.delete("file.txt")
                .subscribe(Util.subscriber());


    }
}
