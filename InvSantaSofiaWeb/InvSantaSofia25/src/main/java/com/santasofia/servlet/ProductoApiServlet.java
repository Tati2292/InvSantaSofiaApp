package com.santasofia.servlet;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.santasofia.dao.ProductoDAO;
import com.santasofia.model.Producto;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * API REST JSON para productos:
 *   GET    /api/productos           -> lista (?categoria= opcional)
 *   GET    /api/productos/{id}      -> detalle
 *   POST   /api/productos           -> crea (JSON en body)
 *   PUT    /api/productos/{id}      -> actualiza (JSON en body)
 *   DELETE /api/productos/{id}      -> elimina
 */
@WebServlet(name = "ProductoApiServlet", urlPatterns = {"/api/productos", "/api/productos/*"})
public class ProductoApiServlet extends HttpServlet {

    private final ProductoDAO dao = new ProductoDAO();
    private final Gson gson = new Gson();

    /* -------------------- Utilidades -------------------- */

    private void addCors(HttpServletResponse resp) {
        resp.setHeader("Access-Control-Allow-Origin", "*");
        resp.setHeader("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
    }

    private void writeJson(HttpServletResponse resp, int status, Object data) throws IOException {
        addCors(resp);
        resp.setCharacterEncoding(StandardCharsets.UTF_8.name());
        resp.setContentType("application/json; charset=UTF-8");
        resp.setStatus(status);
        resp.getWriter().write(gson.toJson(data));
    }

    private String readBody(HttpServletRequest req) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = req.getReader()) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
        }
        return sb.toString();
    }

    /** /api/productos/123  -> pathInfo="/123" */
    private Integer pathId(HttpServletRequest req) {
        String path = req.getPathInfo();
        if (path == null || path.equals("/") || path.isEmpty()) return null;
        try { return Integer.parseInt(path.substring(1)); }
        catch (NumberFormatException e) { return null; }
    }

    /* -------------------- Preflight CORS -------------------- */

    @Override protected void doOptions(HttpServletRequest req, HttpServletResponse resp) {
        addCors(resp);
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    /* -------------------- GET -------------------- */

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = pathId(req);
        if (id != null) {
            Producto p = dao.getById(id);  // Asegúrate de tener este método en tu DAO
            if (p == null) {
                writeJson(resp, HttpServletResponse.SC_NOT_FOUND, new Msg("No encontrado"));
            } else {
                writeJson(resp, HttpServletResponse.SC_OK, p);
            }
            return;
        }

        String categoria = req.getParameter("categoria");
        List<Producto> productos = dao.listar(categoria);
        writeJson(resp, HttpServletResponse.SC_OK, productos);
    }

    /* -------------------- POST (crear) -------------------- */

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            Producto p = gson.fromJson(readBody(req), Producto.class);
            boolean ok = dao.crear(p);
            if (!ok) {
                writeJson(resp, HttpServletResponse.SC_BAD_REQUEST, new Msg("No se pudo crear"));
                return;
            }
            // Si tu tabla es autoincremental y tu DAO no llena el id, podrías recargarlo aquí si lo necesitas.
            resp.setHeader("Location", req.getContextPath() + "/api/productos/" + p.getIdProducto());
            writeJson(resp, HttpServletResponse.SC_CREATED, p);
        } catch (JsonSyntaxException ex) {
            writeJson(resp, HttpServletResponse.SC_BAD_REQUEST, new Msg("JSON inválido"));
        }
    }

    /* -------------------- PUT (actualizar) -------------------- */

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = pathId(req);
        if (id == null) {
            writeJson(resp, HttpServletResponse.SC_BAD_REQUEST, new Msg("Falta id en la URL"));
            return;
        }
        try {
            Producto p = gson.fromJson(readBody(req), Producto.class);
            p.setIdProducto(id);
            boolean ok = dao.actualizar(p);
            if (!ok) {
                writeJson(resp, HttpServletResponse.SC_BAD_REQUEST, new Msg("No se pudo actualizar"));
                return;
            }
            writeJson(resp, HttpServletResponse.SC_OK, p);
        } catch (JsonSyntaxException ex) {
            writeJson(resp, HttpServletResponse.SC_BAD_REQUEST, new Msg("JSON inválido"));
        }
    }

    /* -------------------- DELETE (eliminar) -------------------- */

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = pathId(req);
        if (id == null) {
            writeJson(resp, HttpServletResponse.SC_BAD_REQUEST, new Msg("Falta id en la URL"));
            return;
        }
        boolean ok = dao.eliminar(id);
        if (!ok) {
            writeJson(resp, HttpServletResponse.SC_BAD_REQUEST, new Msg("No se pudo eliminar"));
        } else {
            addCors(resp);
            resp.setStatus(HttpServletResponse.SC_NO_CONTENT);  // 204 sin body
        }
    }

    /* -------------------- DTO simple para mensajes -------------------- */

    static class Msg {
        final String message;
        Msg(String m) { this.message = m; }
    }
}
