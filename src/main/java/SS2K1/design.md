# Thiết kế RESTful API cho hệ thống quản lý User và Task

## 1. Mô hình dữ liệu

### User
- `id`: số nguyên, khóa chính
- `name`: tên người dùng
- `email`: email người dùng
- `role`: vai trò, ví dụ: `admin`, `member`

### Task
- `id`: số nguyên, khóa chính
- `title`: tiêu đề công việc
- `description`: mô tả công việc
- `status`: trạng thái, ví dụ: `todo`, `in_progress`, `done`
- `priority`: mức độ ưu tiên, ví dụ: `low`, `medium`, `high`
- `userId`: id của người dùng được giao việc

> Quan hệ: Một `Task` thuộc về một `User` thông qua `userId`.

---

## 2. Quy tắc RESTful áp dụng

- Dùng **danh từ số nhiều** cho tên tài nguyên: `/users`, `/tasks`
- Dùng đúng HTTP Method:
  - `GET`: lấy dữ liệu
  - `POST`: tạo mới dữ liệu
  - `PATCH`: cập nhật một phần dữ liệu
  - `DELETE`: xóa dữ liệu
- Không đặt tên endpoint theo kiểu động từ như: `/getAllTasks`, `/createUser`
- Khi có quan hệ giữa tài nguyên, dùng nested resource hợp lý như: `/users/{id}/tasks`

---

## 3. Thiết kế các endpoint

### 3.1. Lấy toàn bộ danh sách người dùng

**Method:** `GET`  
**Endpoint:** `/users`

**Mô tả:** Trả về toàn bộ danh sách người dùng trong hệ thống.

**Response mẫu:**
```json
[
  {
    "id": 1,
    "name": "Nguyen Van A",
    "email": "a@gmail.com",
    "role": "admin"
  },
  {
    "id": 2,
    "name": "Tran Thi B",
    "email": "b@gmail.com",
    "role": "member"
  }
]
```

---

### 3.2. Lấy toàn bộ danh sách công việc

**Method:** `GET`  
**Endpoint:** `/tasks`

**Mô tả:** Trả về toàn bộ danh sách công việc.

**Response mẫu:**
```json
[
  {
    "id": 101,
    "title": "Fix login bug",
    "description": "Sửa lỗi đăng nhập",
    "status": "todo",
    "priority": "high",
    "userId": 1
  }
]
```

---

### 3.3. Tạo mới người dùng

**Method:** `POST`  
**Endpoint:** `/users`

**Mô tả:** Tạo mới một người dùng từ dữ liệu JSON gửi lên bằng `@RequestBody`.

**Request Body mẫu:**
```json
{
  "name": "Le Van C",
  "email": "c@gmail.com",
  "role": "member"
}
```

**Validation gợi ý:**
- `name` không được để trống
- `email` không được để trống, đúng định dạng email
- `role` chỉ nhận các giá trị hợp lệ như `admin`, `member`

**Response mẫu:**
```json
{
  "id": 3,
  "name": "Le Van C",
  "email": "c@gmail.com",
  "role": "member"
}
```

---

### 3.4. Tạo mới công việc

**Method:** `POST`  
**Endpoint:** `/tasks`

**Mô tả:** Tạo mới một công việc. Công việc có thể được gắn sẵn cho một người dùng qua `userId`.

**Request Body mẫu:**
```json
{
  "title": "Write API document",
  "description": "Viết tài liệu API",
  "status": "todo",
  "priority": "high",
  "userId": 1
}
```

**Validation gợi ý:**
- `title` không được để trống
- `status` phải thuộc tập giá trị hợp lệ: `todo`, `in_progress`, `done`
- `priority` phải thuộc tập giá trị hợp lệ: `low`, `medium`, `high`
- `userId` phải tồn tại trong bảng `users`

**Response mẫu:**
```json
{
  "id": 102,
  "title": "Write API document",
  "description": "Viết tài liệu API",
  "status": "todo",
  "priority": "high",
  "userId": 1
}
```

---

### 3.5. Cập nhật trạng thái một công việc

**Method:** `PATCH`  
**Endpoint:** `/tasks/{id}/status`

**Mô tả:** Chỉ cập nhật trường `status` của một công việc.

**Request Body mẫu:**
```json
{
  "status": "done"
}
```

**Validation gợi ý:**
- `id` phải tồn tại
- `status` phải hợp lệ

**Response mẫu:**
```json
{
  "message": "Task status updated successfully"
}
```

---

### 3.6. Cập nhật vai trò của người dùng

**Method:** `PATCH`  
**Endpoint:** `/users/{id}/role`

**Mô tả:** Chỉ cập nhật trường `role` của người dùng.

**Request Body mẫu:**
```json
{
  "role": "admin"
}
```

**Validation gợi ý:**
- `id` phải tồn tại
- `role` phải là giá trị hợp lệ

**Response mẫu:**
```json
{
  "message": "User role updated successfully"
}
```

---

### 3.7. Xóa một công việc

**Method:** `DELETE`  
**Endpoint:** `/tasks/{id}`

**Mô tả:** Xóa công việc theo id.

**Response mẫu:**
```json
{
  "message": "Task deleted successfully"
}
```

---

### 3.8. Xóa một người dùng khỏi hệ thống

**Method:** `DELETE`  
**Endpoint:** `/users/{id}`

**Mô tả:** Xóa người dùng theo id.

**Lưu ý thiết kế:**
- Cần xác định rõ xử lý các task đang thuộc user đó:
  - hoặc xóa luôn task liên quan
  - hoặc gỡ `userId`
  - hoặc không cho xóa nếu user còn task

**Response mẫu:**
```json
{
  "message": "User deleted successfully"
}
```

---

### 3.9. Tìm các công việc có mức độ ưu tiên là `high`

**Method:** `GET`  
**Endpoint:** `/tasks?priority=high`

**Mô tả:** Lọc danh sách công việc theo mức độ ưu tiên.

**Response mẫu:**
```json
[
  {
    "id": 101,
    "title": "Fix login bug",
    "status": "todo",
    "priority": "high",
    "userId": 1
  }
]
```

---

### 3.10. Tìm các công việc có độ ưu tiên là `high` và được giao cho người dùng có id là `1`

**Method:** `GET`  
**Endpoint:** `/tasks?priority=high&userId=1`

**Mô tả:** Kết hợp nhiều query parameter để lọc dữ liệu.

**Response mẫu:**
```json
[
  {
    "id": 101,
    "title": "Fix login bug",
    "status": "todo",
    "priority": "high",
    "userId": 1
  }
]
```

---

### 3.11. Liệt kê toàn bộ công việc của một người dùng

**Method:** `GET`  
**Endpoint:** `/users/{id}/tasks`

**Mô tả:** Trả về tất cả công việc thuộc về một người dùng.

**Response mẫu:**
```json
[
  {
    "id": 101,
    "title": "Fix login bug",
    "status": "todo",
    "priority": "high",
    "userId": 1
  },
  {
    "id": 102,
    "title": "Write API document",
    "status": "done",
    "priority": "medium",
    "userId": 1
  }
]
```

---

### 3.12. Gắn công việc cho người dùng

**Method:** `PATCH`  
**Endpoint:** `/tasks/{id}/user`

**Mô tả:** Gán hoặc thay đổi người phụ trách công việc.

**Request Body mẫu:**
```json
{
  "userId": 2
}
```

**Validation gợi ý:**
- `task id` phải tồn tại
- `userId` phải tồn tại

**Response mẫu:**
```json
{
  "message": "Task assigned to user successfully"
}
```

---

## 4. Tổng hợp endpoint

| STT | Method | Endpoint | Chức năng |
|---|---|---|---|
| 1 | GET | `/users` | Lấy toàn bộ người dùng |
| 2 | GET | `/tasks` | Lấy toàn bộ công việc |
| 3 | POST | `/users` | Tạo mới người dùng |
| 4 | POST | `/tasks` | Tạo mới công việc |
| 5 | PATCH | `/tasks/{id}/status` | Cập nhật trạng thái công việc |
| 6 | PATCH | `/users/{id}/role` | Cập nhật vai trò người dùng |
| 7 | DELETE | `/tasks/{id}` | Xóa công việc |
| 8 | DELETE | `/users/{id}` | Xóa người dùng |
| 9 | GET | `/tasks?priority=high` | Tìm task ưu tiên cao |
| 10 | GET | `/tasks?priority=high&userId=1` | Tìm task ưu tiên cao của user 1 |
| 11 | GET | `/users/{id}/tasks` | Liệt kê task của 1 user |
| 12 | PATCH | `/tasks/{id}/user` | Gắn công việc cho user |

---

## 5. Gợi ý Request DTO dùng với `@RequestBody`

### CreateUserRequest
```json
{
  "name": "string",
  "email": "string",
  "role": "string"
}
```

### CreateTaskRequest
```json
{
  "title": "string",
  "description": "string",
  "status": "string",
  "priority": "string",
  "userId": 0
}
```

### UpdateTaskStatusRequest
```json
{
  "status": "string"
}
```

### UpdateUserRoleRequest
```json
{
  "role": "string"
}
```

### AssignTaskRequest
```json
{
  "userId": 0
}
```

---

## 6. Kết luận

Thiết kế trên tuân thủ đúng phong cách RESTful:
- dùng danh từ số nhiều: `users`, `tasks`
- dùng đúng HTTP Method
- tận dụng query parameter để lọc dữ liệu
- thể hiện rõ quan hệ giữa `User` và `Task` qua `userId`
- phù hợp để triển khai bằng Spring Boot với `@GetMapping`, `@PostMapping`, `@PatchMapping`, `@DeleteMapping` và `@RequestBody`

