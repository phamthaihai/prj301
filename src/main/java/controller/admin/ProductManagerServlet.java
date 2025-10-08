/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.admin;

import dal.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Product;

/**
 *
 * @author Admin
 */
@WebServlet("/productManager")
public class ProductManagerServlet extends HttpServlet {

    private ProductDAO productDAO;
    private Gson gson = new Gson();

    public void init() {
        productDAO = new ProductDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        try {
            switch (action) {
                case "delete":
                    int variantIdToDelete = Integer.parseInt(request.getParameter("variantId"));
                    productDAO.deleteProductVariant(variantIdToDelete);
                    response.setStatus(HttpServletResponse.SC_OK);
                    break;
                case "get":
                    int variantIdToGet = Integer.parseInt(request.getParameter("variantId"));
                    Product product = productDAO.getProductVariantById(variantIdToGet);
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().write(gson.toJson(product));
                    break;
                default:
                    List<Product> productList = productDAO.getAllProductsWithVariants();
                    System.out.println("Number of products found: " + productList.size());
                    request.setAttribute("productList", productList);
                    request.getRequestDispatcher("manage-products.jsp").forward(request, response);
                    break;
            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Database error: " + e.getMessage());
        } catch (SQLException ex) {
            Logger.getLogger(ProductManagerServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        try {
            if ("add".equals(action)) {
                int proID =Integer.parseInt(request.getParameter("proID"));
                String proName = request.getParameter("proName");
                String proDescription = request.getParameter("proDescription");
                int categoryId = Integer.parseInt(request.getParameter("categoryId"));
                String imageUrl = request.getParameter("imageUrl");
                int proVarianceId = Integer.parseInt(request.getParameter("proVarianceId"));
                double price = Double.parseDouble(request.getParameter("price"));
                String colorName = request.getParameter("colorName");
                String sizeName = request.getParameter("sizeName");

                Product newProduct = new Product(proID, proName, proDescription, categoryId, imageUrl,proVarianceId, price, colorName, sizeName);
                productDAO.addProduct(newProduct);
                response.setStatus(HttpServletResponse.SC_OK);
            } else if ("update".equals(action)) {
                int proVarianceId = Integer.parseInt(request.getParameter("proVarianceId"));
                String proName = request.getParameter("proName");
                String proDescription = request.getParameter("proDescription");
                int categoryId = Integer.parseInt(request.getParameter("categoryId"));
                String imageUrl = request.getParameter("imageUrl");
                double price = Double.parseDouble(request.getParameter("price"));
                String colorName = request.getParameter("colorName");
                String sizeName = request.getParameter("sizeName");

                // Cập nhật cả product và product_variant
                // Lưu ý: hàm updateProductVariant của bạn chỉ cập nhật price, color và size. 
                // Nếu muốn cập nhật các trường khác như name, description, bạn cần bổ sung vào ProductDAO.
                Product updatedProduct = new Product();
                updatedProduct.setProVarianceId(proVarianceId);
                updatedProduct.setPrice(price);
                updatedProduct.setColorName(colorName);
                updatedProduct.setSizeName(sizeName);

                productDAO.updateProductVariant(updatedProduct);
                response.setStatus(HttpServletResponse.SC_OK);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Database error: " + e.getMessage());
        }
    }
}
