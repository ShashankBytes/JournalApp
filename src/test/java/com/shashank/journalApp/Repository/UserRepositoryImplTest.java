package com.shashank.journalApp.Repository;

import com.shashank.journalApp.journalRepositary.UserRepositoryImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestComponent;

@SpringBootTest
public class UserRepositoryImplTest {
    @Autowired
    private UserRepositoryImpl userRepositoryImpl;

    @Test
    public void testUserRepoImpl(){
        userRepositoryImpl.findUserForSA();
    }
}
