package com.gzu.ctts;

import com.gzu.ctts.common.jwt.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CttsApplicationTests {

    @Autowired
    private JwtUtil jwtUtil;

    @Test
    void contextLoads() {
    }

    @Test
    void testJwtUtil() {
        String token = jwtUtil.generateToken(1L, "stu01", "user");
        System.out.println(token);
    }

    //eyJhbGciOiJIUzM4NCJ9.eyJyb2xlIjoidXNlciIsInVzZXJJZCI6MSwidXNlcm5hbWUiOiJzdHUwMSIsInN1YiI6InN0dTAxIiwiaWF0IjoxNzk2MjEyNzgxLCJleHAiOjE3OTYyMTk5ODF9.Em1F2KNZHlhwUrUX279pwGXL9ZTlv1DBdC1R2X0mAIHEFugDpJv48QGSdzsXUwL0

    @Test
    void testJwtUtilParse() {
        String token = "eyJhbGciOiJIUzM4NCJ9.eyJyb2xlIjoiYWRtaW4iLCJ1c2VySWQiOjEsInVzZXJuYW1lIjoic3R1MDEiLCJzdWIiOiJzdHUwMSIsImlhdCI6MTc5NjIxMjc4MSwiZXhwIjoxNzk2MjE5OTgxfQ.Em1F2KNZHlhwUrUX279pwGXL9ZTlv1DBdC1R2X0mAIHEFugDpJv48QGSdzsXUwL0";
        System.out.println(jwtUtil.validateToken(token));
    }
}
