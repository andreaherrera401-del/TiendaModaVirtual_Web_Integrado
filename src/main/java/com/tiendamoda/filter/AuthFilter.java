package com.tiendamoda.filter;

import com.tiendamoda.entity.Usuario;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebFilter(urlPatterns = "/*"
      )
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;
        String uri = request.getRequestURI();
        String contextPath = request.getContextPath();

        System.out.println("Filtro de Seguridad → URI solicitada: " + uri);

        // Permitir acceso público
        if (uri.endsWith("login.jsp") ||
                uri.endsWith("/login")||
                uri.contains("/api/") ||
                uri.endsWith(".css") || uri.endsWith(".js") ||
                uri.endsWith(".png") || uri.endsWith(".jpg") || uri.endsWith(".ico") ||
                uri.equals(contextPath + "/") || uri.equals(contextPath)) {

            System.out.println("Acceso permitido (público): " + uri);
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            System.out.println("SIN SESIÓN → Redirigiendo a login desde: " + uri);
            response.sendRedirect(contextPath + "/login.jsp");
            return;
        }

        // PROTECCIÓN CONTRA ERRORES: Verificar que sea Usuario
        Object userObj = session.getAttribute("user");
        if (!(userObj instanceof Usuario)) {
            System.out.println("ERROR: Objeto en sesión no es Usuario → Forzando logout");
            session.invalidate();
            response.sendRedirect(contextPath + "/login.jsp");
            return;
        }

        Usuario usuario = (Usuario) userObj;
        System.out.println("USUARIO AUTENTICADO: " + usuario.getNombre() +
                " (Rol: " + usuario.getRol() + ") → Acceso a: " + uri);

        chain.doFilter(request, response);
    }
}
