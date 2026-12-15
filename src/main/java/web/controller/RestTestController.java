package web.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ListOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;
import web.model.entity.TestEntity;
import web.service.RestTestService;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RestTestController {

    private final RestTestService restTestService;
    @Autowired private StringRedisTemplate stringRedisTemplate;

    // 1. DB ( RDS ) REST
    @PostMapping("/rds") // [POST] http://3.35.13.60/api/rds?content=클라우드테스트
    public List<TestEntity> test1(@RequestParam String content){
        return restTestService.test1( content );
    }

    // 3. REDIS( 캐싱 ) REST
    @PostMapping("/redis") // [POST] http://3.35.13.60/api/redis?content=클라우드테스트
    public List<String> test2(  String content ){
        ListOperations<String, String> listOps = stringRedisTemplate.opsForList();
        listOps.rightPush("contents", content);
        return listOps.range("contents", 0, -1);
    }

}
