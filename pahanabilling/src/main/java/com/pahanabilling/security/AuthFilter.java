package com.pahanabilling.security;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {
    @Override public void init(FilterConfig filterConfig) {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String path = req.getRequestURI();
        boolean publicPath = path.endsWith("/login") || path.endsWith("/index.jsp") || path.contains("/assets/");
        HttpSession session = req.getSession(false);
        boolean loggedIn = session != null && session.getAttribute("user") != null;
        if (publicPath || loggedIn) chain.doFilter(request, response);
        else resp.sendRedirect(req.getContextPath() + "/login");
    }

    @Override public void destroy() {}
}