# Ôn tập: So sánh bài Quản lý nhân sự vs bài Quán cà phê

## 1. Ánh xạ cấu trúc hai bài

| Bài quản lý nhân sự (cũ) | Bài quán cà phê (mới) |
|--------------------------|------------------------|
| `ICapability` → `checkPerformance()` | `IPromotion` → `applyDiscount()` |
| `Staff` (abstract) → `calculateTotalSalary()` | `Drink` (abstract) → `prepare()` |
| `Lecturer` / `AdminStaff` | `Coffee` / `FruitTea` |
| `Staff[]` + `staffIndex` | `ArrayList<Drink>` |
| Menu: Thêm / Hiển thị / Cập nhật / Xóa / Thoát | Menu: Thêm / Hiển thị / Giảm giá / Xóa / Thống kê TB / Thoát |

Hai bài cùng mô hình OOP: **interface + abstract class + 2 class con + menu console**. Khác chủ yếu ở **cách quản lý danh sách** và **mức độ tái sử dụng code**.

---

## 2. Khác biệt quan trọng trong cách quản lý

### 2.1. Cấu trúc dữ liệu lưu trữ

**Bài cũ — mảng cố định:**
```java
Staff[] staff = new Staff[10];
int staffIndex = 0;
```
- Phải tự theo dõi `staffIndex`.
- Giới hạn cứng 10 phần tử (dễ tràn nếu thêm nhiều hơn).
- Xóa phải tự dịch phần tử — dễ sai logic.

**Bài mới — ArrayList:**
```java
ArrayList<Drink> drinks = new ArrayList<>();
```
- Tự co giãn kích thước.
- `drinks.remove(i)` tự dồn phần tử còn lại → **không lệch vị trí**.
- Không cần biến đếm index riêng.

> Đề bài mới nhấn mạnh: *"Sử dụng danh sách để quản lý, đảm bảo khi xóa một món, các vị trí khác không bị ảnh hưởng."* — đây chính là điểm sửa so với bài cũ.

### 2.2. Xóa phần tử

**Bài cũ (lỗi logic):**
```java
for (int i = 0; i < staffIndex; i++) {
    staff[i] = staff[i+1];  // dịch từ đầu mảng, không đúng vị trí cần xóa
}
staffIndex--;
```
- Chỉ kiểm tra ID tồn tại, nhưng **không xóa đúng phần tử có ID đó**.
- Vòng `for` luôn dịch từ `i = 0` → dễ mất dữ liệu / sai danh sách.
- Có nguy cơ `ArrayIndexOutOfBounds` khi `i = staffIndex - 1` và `staff[i+1]` vượt biên.

**Bài mới:**
```java
for (int i = 0; i < drinks.size(); i++) {
    if (drinks.get(i).getId().equals(idDelete)) {
        drinks.remove(i);
        break;
    }
}
```
- Tìm đúng ID → xóa đúng vị trí → danh sách còn lại giữ nguyên thứ tự hợp lệ.

### 2.3. Nhập / hiển thị dữ liệu chung

**Bài cũ:** `inputData`, `displayData`, `upDate` viết **lặp gần như y hệt** trong cả `Lecturer` và `AdminStaff` (chỉ khác field riêng: giờ dạy / bonus).

**Bài mới:** phần chung (`id`, `name`, `price`) gom vào `Drink.inputData()` và `Drink.displayData()`. Class con chỉ lo phần riêng (`prepare()`, `applyDiscount()`).

→ Ít trùng lặp, sửa validation một chỗ là đủ.

### 2.4. Interface và tính đa hình

| | Bài cũ | Bài mới |
|---|--------|---------|
| Interface | `ICapability.checkPerformance()` | `IPromotion.applyDiscount()` |
| Ai implement? | Class con (`Lecturer`, `AdminStaff`) | Class con (`Coffee`, `FruitTea`) |
| Cách gọi trong Main | Gần như chưa dùng interface trong menu | `((IPromotion) drinks.get(i)).applyDiscount(...)` |

Bài mới dùng interface **thực sự trong nghiệp vụ** (áp mã giảm giá cho cả danh sách). Bài cũ có interface nhưng menu chưa tận dụng nhiều (chủ yếu dùng `instanceof` + cast khi hiển thị/cập nhật).

### 2.5. Kiểm tra danh sách trống & thoát chương trình

- **Bài cũ:** chưa kiểm tra mảng rỗng trước khi hiển thị/xóa/cập nhật; case Thoát chỉ `break` khỏi `switch` → vòng `while(true)` vẫn chạy tiếp (thoát chưa đúng).
- **Bài mới:** kiểm tra `isEmpty()` trước các thao tác; thoát bằng `return` khỏi `main`.

---

## 3. Ưu / nhược điểm cách làm bài quản lý nhân sự (rút kinh nghiệm)

### Ưu điểm (nên giữ)

1. **Nắm vững OOP cơ bản**
   - Encapsulation: thuộc tính `private` + getter/setter.
   - Abstract method (`calculateTotalSalary`) buộc class con tự tính lương theo nghiệp vụ riêng.
   - Interface tách “năng lực / hành vi phụ” khỏi class cha.

2. **Validate đầu vào khá chắc**
   - Dùng `do-while` + cờ `isExit`.
   - Kiểm tra rỗng, trùng ID, số âm, `NumberFormatException`.
   - Dùng `sc.nextLine()` + `parse` → tránh lỗi trôi dòng so với `nextInt()`.

3. **Menu phân nhánh rõ**
   - Sub-menu theo loại đối tượng (Giảng viên / Nhân viên).
   - Có chức năng cập nhật từng field — phù hợp nghiệp vụ HR.

4. **Polymorphism qua mảng cha**
   - `Staff[]` chứa cả `Lecturer` và `AdminStaff` — đúng hướng thiết kế đa hình.

### Nhược điểm (cần tránh lần sau)

1. **Code lặp nhiều (DRY kém)**
   - `inputData` / `displayData` / `upDate` gần như copy-paste giữa 2 class con.
   - Sửa 1 rule validate phải sửa 2 nơi → dễ sót, khó bảo trì.
   - **Bài học:** phần thuộc tính chung nên đưa lên abstract class cha.

2. **Quản lý bằng mảng thủ công dễ lỗi**
   - Tự giữ `staffIndex`, tự dịch mảng khi xóa.
   - Logic xóa bài cũ **sai vị trí** — đây là điểm yếu lớn nhất khi quản lý danh sách.
   - **Bài học:** với yêu cầu “xóa không ảnh hưởng vị trí còn lại”, ưu tiên `ArrayList` (hoặc Collection).

3. **Biến / object thừa trong Main**
   ```java
   Staff staffs;                          // không dùng
   Staff staffAdmin = new AdminStaff();   // chỉ để gọi upDate
   Staff staffLecturer = new Lecturer();  // chỉ để gọi upDate
   ```
   - `upDate` là method instance nhưng lại thao tác trên cả mảng truyền vào → thiết kế lệch.
   - **Bài học:** method quản lý danh sách nên đặt ở chỗ hợp lý (class cha / lớp quản lý), hoặc viết static/utility rõ ràng; tránh tạo object “giả” chỉ để gọi method.

4. **Cast / instanceof lặp lại**
   - Hiển thị và cập nhật phụ thuộc mạnh vào `instanceof` + cast.
   - **Bài học:** đẩy hành vi chung lên cha (`displayData`, `inputData`); dùng interface khi cần gọi hành vi đặc thù trên cả danh sách (như `applyDiscount` ở bài mới).

5. **Thiếu kiểm soát biên**
   - Không chặn khi `staffIndex >= 10`.
   - Không chặn thao tác trên danh sách rỗng.
   - Thoát menu chưa kết thúc vòng lặp chính.
   - **Bài học:** luôn nghĩ case biên: rỗng, đầy, không tìm thấy ID, nhập sai kiểu.

6. **Method signature thừa tham số**
   - `displayData(Scanner sc, Staff[] staff, int index)` nhận `Scanner`/`staff` nhưng không dùng.
   - **Bài học:** chỉ truyền thứ thật sự cần → code dễ đọc hơn.

---

## 4. Điểm tối ưu đã áp dụng ở bài quán cà phê

1. **`ArrayList` thay mảng cố định** → thêm/xóa an toàn, không lệch index.
2. **Gom `inputData` / `displayData` vào `Drink`** → giảm lặp giữa `Coffee` và `FruitTea`.
3. **Class con chỉ override phần riêng** (`prepare`, `applyDiscount`) → đúng tinh thần kế thừa.
4. **Dùng interface trong luồng nghiệp vụ** (giảm giá hàng loạt) thay vì khai báo cho đủ.
5. **Kiểm tra `isEmpty()`** trước hiển thị / giảm giá / xóa / thống kê.
6. **Thoát bằng `return`** — kết thúc chương trình rõ ràng.

---

## 5. Checklist rút kinh nghiệm cho bài sau

Khi gặp đề dạng “abstract + interface + 2 class con + menu CRUD”:

- [ ] Phần thuộc tính/validation chung → đặt ở abstract class cha
- [ ] Phần hành vi riêng từng loại → override ở class con
- [ ] Quản lý danh sách động → ưu tiên `ArrayList` nếu đề yêu cầu xóa an toàn
- [ ] Khi xóa: tìm đúng index/ID rồi mới `remove`
- [ ] Kiểm tra danh sách rỗng / đầy trước thao tác
- [ ] Interface phải được **gọi thật** trong menu (không chỉ khai báo)
- [ ] Tránh copy-paste giữa 2 class con; tránh biến không dùng
- [ ] Thoát menu phải thoát được vòng lặp chính (`return` hoặc cờ `running`)

---

## 6. Kết luận ngắn

Bài quản lý nhân sự đã **đúng khung OOP và validate tốt**, nhưng còn yếu ở **tái sử dụng code** và **quản lý danh sách bằng mảng thủ công (đặc biệt logic xóa)**.

Bài quán cà phê giữ phong cách cũ, đồng thời tối ưu đúng chỗ đau: **gom code chung lên cha + dùng `ArrayList` để xóa không lệch vị trí + kiểm soát case biên**.

Đó là hướng nên duy trì: *cùng một kiểu làm bài để người chấm nhận ra phong cách của mình, nhưng mỗi lần làm thì sửa dần các điểm yếu đã biết.*
