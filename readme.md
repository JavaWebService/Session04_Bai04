Phần 1 – Phân tích lỗi

Junior dev viết:

@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) {
...
}

Đoạn khai báo trên có một số lỗi logic và thiết kế API.

1. Lỗi thứ nhất: Dùng sai HTTP Method

Junior dev dùng:

@PostMapping("/products/{productId}")

Điều này không phù hợp vì POST thường dùng để tạo mới tài nguyên.

Trong bài này, yêu cầu là:

PUT /api/v1/products/{productId}

Nghĩa là cập nhật toàn bộ thông tin sản phẩm theo productId.

Vì vậy, phải dùng:

@PutMapping("/{productId}")

hoặc:

@PutMapping("/api/v1/products/{productId}")

Nếu đã có @RequestMapping("/api/v1/products") ở cấp controller thì chỉ cần:

@PutMapping("/{productId}")
2. Lỗi thứ hai: Endpoint chưa đúng chuẩn yêu cầu

Junior dev viết:

/products/{productId}

Trong khi đề bài yêu cầu endpoint chuẩn là:

/api/v1/products/{productId}

Vì vậy controller nên có dạng:

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
...
}

Sau đó các endpoint bên trong sẽ là:

@PutMapping("/{productId}")
@DeleteMapping("/{productId}")
3. Lỗi thứ ba: Kiểu trả về Product không xử lý tốt lỗi 404

Junior dev viết:

public Product updateProduct(...)

Cách này chỉ tiện khi cập nhật thành công. Nhưng nếu productId không tồn tại, API cần trả về lỗi phù hợp, ví dụ:

404 Not Found

kèm response JSON:

{
"message": "Không tìm thấy sản phẩm có productId = P999"
}

Vì vậy nên dùng:

public ResponseEntity<?> updateProduct(...)

để có thể linh hoạt trả về cả thành công và lỗi.

4. Lỗi thứ tư: PUT là cập nhật toàn bộ, cần thay thế đầy đủ dữ liệu

Với PUT, client nên gửi đầy đủ thông tin sản phẩm trong body, ví dụ:

{
"name": "Laptop Dell Inspiron",
"price": 15000000,
"quantity": 10
}

Server sẽ dùng productId trên URL để xác định sản phẩm cần cập nhật, sau đó thay thế toàn bộ thông tin sản phẩm bằng dữ liệu mới.

PHẦN 2. THỰC THI

1.Thiết kế endpoint

| Chức năng                 | HTTP Method | Endpoint                       | Thành công | Lỗi có thể xảy ra                    |
| ------------------------- | ----------- | ------------------------------ | ---------- | ------------------------------------ |
| Cập nhật toàn bộ sản phẩm | PUT         | `/api/v1/products/{productId}` | `200 OK`   | `404 Not Found` nếu ID không tồn tại |
| Xóa sản phẩm              | DELETE      | `/api/v1/products/{productId}` | `200 OK`   | `404 Not Found` nếu ID không tồn tại |
