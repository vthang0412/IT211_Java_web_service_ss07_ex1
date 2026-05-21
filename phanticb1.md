# Phân tích vấn đề

Việc chèn thủ công logic đo thời gian bằng `System.currentTimeMillis()` vào từng phương thức vi phạm nguyên tắc:

## 1. Single Responsibility Principle (SRP)

Mỗi class nên chỉ có một trách nhiệm duy nhất.

Trong ví dụ:
- `TransactionService` đáng lẽ chỉ xử lý nghiệp vụ thanh toán.
- Nhưng hiện tại class còn đảm nhiệm thêm việc đo hiệu năng và ghi log.

=> Class đang có nhiều trách nhiệm, làm code khó bảo trì.

---

## 2. Code Tangling (Trộn lẫn logic)

Logic nghiệp vụ và logic logging bị trộn lẫn với nhau:
- Khó đọc code
- Khó bảo trì
- Dễ copy/paste lặp mã

---

## 3. Vi phạm nguyên tắc DRY (Don't Repeat Yourself)

Đo thời gian được viết lặp lại ở nhiều phương thức:
```java
long startTime = System.currentTimeMillis();
...
long endTime = System.currentTimeMillis();