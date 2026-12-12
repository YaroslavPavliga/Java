module order.threading {
    requires javafaker;
    requires java.sql;
    requires order.storage;
    requires order.processing;

    exports com.shop.threading;
}