package com.interceptor;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import com.alibaba.fastjson.JSONObject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import com.annotation.IgnoreAuth;
import com.entity.EIException;
import com.entity.TokenEntity;
import com.service.TokenService;
import com.utils.R;

/**
 * 权限(Token)验证
 */
@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    public static final String LOGIN_TOKEN_KEY = "Token";

    @Autowired
    private TokenService tokenService;
    
	@Override

    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {


        String servletPath = request.getServletPath();
        if("/dictionary/page".equals(request.getServletPath())  || "/file/upload".equals(request.getServletPath()) || "/yonghu/register".equals(request.getServletPath()) ){//请求路径是字典表或者文件上传 直接放行
            return true;
        }
        //支持跨域请求
		response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE");
        response.setHeader("Access-Control-Max-Age", "3600");
        response.setHeader("Access-Control-Allow-Credentials", "true");
        response.setHeader("Access-Control-Allow-Headers", "x-requested-with,request-source,Token, Origin,imgType, Content-Type, cache-control,postman-token,Cookie, Accept,authorization");
        response.setHeader("Access-Control-Allow-Origin", request.getHeader("Origin"));

        IgnoreAuth annotation;
        if (handler instanceof HandlerMethod) {
            annotation = ((HandlerMethod) handler).getMethodAnnotation(IgnoreAuth.class);
        } else {
            return true;
        }

        //从header中获取token
        String token = request.getHeader(LOGIN_TOKEN_KEY);
        
        /**
         * 不需要验证权限的方法直接放过
         */
        if(annotation!=null) {
        	return true;
        }
        
        TokenEntity tokenEntity = null;
        if(StringUtils.isNotBlank(token)) {
        	tokenEntity = tokenService.getTokenEntity(token);
        }
        
        if(tokenEntity != null) {
        	request.getSession().setAttribute("userId", tokenEntity.getUserid());
        	request.getSession().setAttribute("role", tokenEntity.getRole());
        	request.getSession().setAttribute("tableName", tokenEntity.getTablename());
        	request.getSession().setAttribute("username", tokenEntity.getUsername());
        	return true;
        }
        
		PrintWriter writer = null;
		response.setCharacterEncoding("UTF-8");
		response.setContentType("application/json; charset=utf-8");
		try {
		    writer = response.getWriter();
		    writer.print(JSONObject.toJSONString(R.error(401, "请先登录")));
		} finally {
		    if(writer != null){
		        writer.close();
		    }
		}
//				throw new EIException("请先登录", 401);
		return false;
    }
}


/**
 * 这段Java代码是一个Spring MVC的拦截器（Interceptor）中的preHandle方法，主要功能是处理请求的预处理逻辑，包括但不限于权限验证、跨域设置等。
 * 下面是选中代码的详细解释：
 * 路径直接放行判断:
 * 检查请求的Servlet路径是否匹配/dictionary/page、/file/upload或/yonghu/register。如果匹配，表示这些请求不需要进行后续的权限验证，直接返回true放行。
 * 跨域设置:
 * 设置一系列响应头以支持跨域请求，包括允许的请求方法、最大缓存时间、是否允许凭据（cookies）、允许的请求头以及允许的源。这里动态获取请求头中的"Origin"作为Access-Control-Allow-Origin的值，实现灵活的跨域配置。
 * 注解权限忽略处理:
 * 检查处理请求的方法上是否标注了@IgnoreAuth注解，如果有，则直接放行，表示该方法不需要权限验证。
 * Token验证逻辑:
 * 从请求头中获取LOGIN_TOKEN_KEY定义的Token。
 * 根据Token查询数据库（通过tokenService.getTokenEntity(token)），获取对应的用户Token实体。
 * 若Token有效（非null），将用户信息存入Session，并放行请求。
 * 未登录处理:
 * 当Token无效或不存在时，向响应中写入JSON格式的错误信息，提示用户“请先登录”，状态码设为401（未授权）。同时，设置了响应的内容类型为JSON，并确保字符编码为UTF-8。
 * 最终返回false，表示请求被拦截，未通过权限验证。
 * 综上，这段代码实现了对特定请求路径的直接放行、跨域请求的支持、基于注解的权限验证豁免、以及基于Token的用户身份验证，确保了应用的权限安全控制与跨域资源的正常访问。
 */