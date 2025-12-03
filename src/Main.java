public class Main {
    public static void main(String[] args) {
        Manh manh1 = new Manh();
        manh1.setName("Mạnh");
        System.out.println(manh1);
        Manh manh2 = manh1; //-> tạo ra  một ô nhớ stack ->  bốc giá trị từ ô nhớ stack của manh1 và lưu vào stack của nó
        manh2.setName("Tiến"); // lấy giá trị địa chỉ ở stack của manh2 . sau đó truy cập vào heap để thay đổi giá trị
        System.out.println(manh2);
        System.out.println(manh1);

        int a = 1; // tạo ra một ô nhớ stack để lưu giá trị 1
        Manh b = new Manh(); //
        /**
         * b1: tạo ra một ô nhớ heap để lưu đối tượng Manh
         * b2: tạo ra một ô nhớ stack để lưu địa chỉ của ô nhớ heap ở b1
         */
        Manh c = b;
        /**
         * Nó không tạo ra ô nhớ head mới nữa
         * Mà nó tạo ra ô nhớ stack c sau đó  lấy giá trị từ
         * ô nhớ stack của b và lưu vào ô nhớ stack của c
         */
    }
}
/**
 * Bộ nhớ stack sẽ lưu địa chỉa của bộ nhớ heap.
 * Đối với kiểu nguyên thủy thì dữ liệu được lưu trữ trực tiếp trong bộ nhớ stack.
 * Đối với kiểu dữ liệu tham chiếu thì dữ liệu được lưu trữ trong bộ nhớ heap
 * Và nó sử dụng bộ nhớ stack để lưu địa chỉ của bộ nhớ heap đó.
 * Bản chất stack của manh1 nó không lưu giá trị trực tiếp mà nó chỉ lưu địa chỉ của đối tượng Manh trong bộ nhớ heap.
 * Khi gán biến manh2 = manh1 thì nó đang gán dữ liệu ở bộ nhớ stack.
 * có nghĩa là nó tạo ra một ô nhớ ở stack để lưu cho manh2 và lấy giá trị từ ô nhớ stack của manh1
 */
