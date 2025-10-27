package com.sky.interceptor;

import com.sky.constant.JwtClaimsConstant;
import com.sky.context.BaseContext;
import com.sky.properties.JwtProperties;
import com.sky.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * jwtトークン検証のインターセプター
 */
@Component
@Slf4j
public class JwtTokenAdminInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtProperties jwtProperties;

    /**
     * jwtを検証
     *
     * @param request
     * @param response
     * @param handler
     * @return
     * @throws Exception
     */
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //現在インターセプトされているのがControllerのメソッドかその他のリソースかを判断
        if (!(handler instanceof HandlerMethod)) {
            //現在インターセプトされているのは動的メソッドではないため、そのまま通過
            return true;
        }

        //1、リクエストヘッダーからトークンを取得
        String token = request.getHeader(jwtProperties.getAdminTokenName());

        //2、トークンを検証
        try {
            log.info("jwt検証:{}", token);
            Claims claims = JwtUtil.parseJWT(jwtProperties.getAdminSecretKey(), token);
            Long empId = Long.valueOf(claims.get(JwtClaimsConstant.EMP_ID).toString());
            log.info("現在の従業員ID：", empId);
            BaseContext.setCurrentId(empId);
            //3、通過、通過させる
            return true;
        } catch (Exception ex) {
            //4、通過しない、401ステータスコードを返す
            response.setStatus(401);
            return false;
        }
    }
}
