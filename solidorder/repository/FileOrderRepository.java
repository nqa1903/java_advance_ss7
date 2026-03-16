package solidorder.repository;

import solidorder.model.Order;

public class FileOrderRepository implements OrderRepository {

    public void save(Order order){

        System.out.println("Đã lưu đơn hàng vào file.");

    }
}