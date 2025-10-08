<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Quản lý Sản phẩm</title>
    <style>
        #productFormContainer {
            display: none; /* Ban đầu ẩn form */
            margin-bottom: 20px;
            padding: 20px;
            border: 1px solid #ccc;
        }
    </style>
</head>
<body>
    <h1>Danh sách Sản phẩm</h1>
    
    <button onclick="showAddForm()">Thêm sản phẩm</button>
    
    <div id="productFormContainer">
        <h2 id="formTitle">Thêm Sản phẩm mới</h2>
        <form id="productForm">
            <input type="hidden" name="action" id="formAction"/>
            <input type="hidden" name="proVarianceId" id="proVarianceId"/>
            <table>
                <tr>
                    <td>Tên sản phẩm:</td>
                    <td><input type="text" name="proName" id="proName" required/></td>
                </tr>
                <tr>
                    <td>Mô tả:</td>
                    <td><textarea name="proDescription" id="proDescription"></textarea></td>
                </tr>
                <tr>
    <td>Loại:</td>
    <td>
        <select name="categoryId" id="categoryId" required>
            <option value="" disabled selected>-- Chọn loại --</option>
            <option value="1">Du lịch</option>
            <option value="2">Học sinh</option>
            <option value="3">Công sở</option>
        </select>
    </td>
</tr>
                <tr>
                    <td>Đường dẫn ảnh:</td>
                    <td><input type="url" name="imageUrl" id="imageUrl" required/></td>
                </tr>
                <tr>
                    <td>Giá:</td>
                    <td><input type="number" name="price" id="price" required/></td>
                </tr>
                <tr>
                    <td>Màu sắc:</td>
                    <td><input type="text" name="colorName" id="colorName" required/></td>
                </tr>
                <tr>
                    <td>Kích thước:</td>
                    <td><input type="text" name="sizeName" id="sizeName" required/></td>
                </tr>
                <tr>
                    <td></td>
                    <td>
                        <button type="button" onclick="submitForm()">Lưu</button>
                        <button type="button" onclick="hideForm()">Hủy</button>
                    </td>
                </tr>
            </table>
        </form>
    </div>

    <body>
   
    <table border="1">
        <thead>
            <tr>
                <th>ID Sản phẩm</th>
                <th>Tên sản phẩm</th>
                <th>Loại</th>
                <th>Ảnh</th>
                <th>Giá</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="product" items="${productList}">
                <tr>
                    <td>${product.proId}</td>
                    <td>${product.proName}</td>
                    <td>${product.categoryName}</td>
                    <td><img src="${product.imageUrl}" alt="${product.proName}" style="width: 100px;"></td>
                    <td>${product.price}</td>
                    <td>
                        <button onclick="editProduct(${product.proId})">Sửa</button> |
                        <button onclick="deleteProduct(${product.proId})">Xóa</button>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <script>
        const formContainer = document.getElementById('productFormContainer');
        const formTitle = document.getElementById('formTitle');
        const productForm = document.getElementById('productForm');
        
        function showAddForm() {
            formTitle.innerText = 'Thêm Sản phẩm mới';
            document.getElementById('formAction').value = 'add';
            productForm.reset();
            formContainer.style.display = 'block';
        }
        
        function hideForm() {
            formContainer.style.display = 'none';
        }
        
        async function editProduct(proVarianceId) {
            const response = await fetch('productManager?action=get&variantId=' + proVarianceId);
            const product = await response.json();
            
            formTitle.innerText = 'Sửa Sản phẩm';
            document.getElementById('formAction').value = 'update';
            document.getElementById('proVarianceId').value = product.proVarianceId;
            document.getElementById('proName').value = product.proName;
            document.getElementById('proDescription').value = product.proDescription;
            document.getElementById('categoryId').value = product.categoryId;
            document.getElementById('imageUrl').value = product.imageUrl;
            document.getElementById('price').value = product.price;
            document.getElementById('colorName').value = product.colorName;
            document.getElementById('sizeName').value = product.sizeName;
            
            formContainer.style.display = 'block';
        }
        
        async function submitForm() {
            const formData = new FormData(productForm);
            const action = formData.get('action');
            
            const response = await fetch('productManager', {
                method: 'POST',
                body: new URLSearchParams(formData)
            });
            
            if (response.ok) {
                location.reload(); 
            } else {
                alert('Có lỗi xảy ra!');
            }
        }
        
        async function deleteProduct(proVarianceId) {
            if (confirm('Bạn có chắc chắn muốn xóa biến thể này?')) {
                const response = await fetch('productManager?action=delete&variantId=' + proVarianceId);
                if (response.ok) {
                    location.reload();
                } else {
                    alert('Lỗi khi xóa!');
                }
            }
        }
    </script>
</body>
</html>
