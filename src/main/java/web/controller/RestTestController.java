package web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import web.model.entity.TestEntity;
import web.service.RestTestService;

import java.util.List;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class RestTestController {

    private final RestTestService restTestService;

    // http://3.35.13.60/test/rest
    // 1. 일반 REST
    @GetMapping // [GET] http://localhost:8080/test
    public String test1(){
        return "Hello Rest";
    }

    //
    // 2. DB ( RDS ) REST
    @PostMapping // [POST] http://3.35.13.60/test?content=클라우드테스트
    public List<TestEntity> test2(@RequestParam String content){
        return restTestService.test2( content );
    }

}
