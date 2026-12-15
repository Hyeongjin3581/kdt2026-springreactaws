package web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import web.model.entity.TestEntity;
import web.service.RestTestService;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RestTestController {

    private final RestTestService restTestService;

    // 1. DB ( RDS ) REST
    @PostMapping("/rds") // [POST] http://3.35.13.60/api/rds?content=클라우드테스트
    public List<TestEntity> test1(@RequestParam String content){
        return restTestService.test1( content );
    }

}
