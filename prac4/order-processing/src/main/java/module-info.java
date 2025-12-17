module order.processing {
    exports org.example.orders.model;
    exports org.example.orders.processor;
    exports org.example.orders.exception;

    requires static lombok;
    requires javafaker;
    requires java.sql;
}


