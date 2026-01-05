package com.kalra.reddisworkflow.controller;

import com.kalra.reddisworkflow.service.LegService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.IntStream;

@RestController
public class LegController {

    private final LegService service;

    int i = 2;

    public LegController(LegService service) {
        this.service = service;
    }

    @GetMapping("/update")
    public List<Integer> updateLegs(@RequestParam String a) {

        List<Integer> list = IntStream.range(1, i).boxed().toList();
        i++;
        return service.updateCache(a, list);
    }

    @GetMapping("/get")
    public List<Integer> getLegs(@RequestParam String a) {
        return service.getLegs(a);

    }
}
