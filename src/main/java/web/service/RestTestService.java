package web.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import web.model.entity.TestEntity;
import web.model.repository.TestEntityRepository;


import java.util.List;

@RequiredArgsConstructor
@Transactional
@Service
public class RestTestService {

    private final TestEntityRepository testEntityRepository;


    // 2. DB ( RDS ) REST
    public List<TestEntity> test2( String content){
        testEntityRepository.save( TestEntity.builder().content( content ).build() );
        return testEntityRepository.findAll();
    }

}
