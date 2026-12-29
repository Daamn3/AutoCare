
package com.ty.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.ty.entity.user;
import com.ty.entity.Role;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
            HttpServletResponse response, Object handler)
            throws Exception {

        user u = (user) request.getSession().getAttribute("user");

        String path = request.getRequestURI();

        if (u == null) {
            response.sendRedirect("/login");
            return false;
        }

        if (path.startsWith("/admin/") && u.getRole() != Role.ADMIN) {
            response.sendRedirect("/" + u.getRole().name().toLowerCase()
                    + "/dashboard");
            return false;
        }

        if (path.startsWith("/customer/") && u.getRole() != Role.CUSTOMER) {
            response.sendRedirect("/" + u.getRole().name().toLowerCase()
                    + "/dashboard");
            return false;
        }

        if (path.startsWith("/mechanic/") && u.getRole() != Role.MECHANIC) {
            response.sendRedirect("/" + u.getRole().name().toLowerCase()
                    + "/dashboard");
            return false;
        }

        return true;
    }
}
