package api;

import service.MyService;
import db.MyEntity;

public class Main {
    public static void main(String[] args) {
        MyService myService = new MyService();
        System.out.println(myService.getMyEntity()); // Первый объект Entity
        System.out.println(myService.setMyEntity(new MyEntity("second"))); // Второй объект Entity
        System.out.println(myService.getMyEntity()); // Проверка текущего объекта Entity
    }
}