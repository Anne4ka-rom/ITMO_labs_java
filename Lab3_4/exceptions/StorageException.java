package Lab3_4.exceptions; // объявляем пакет, указываем расположение класса StorageException в структуре проекта

public class StorageException extends RuntimeException { // объявляем класс StorageException, который наследуется от класса RuntimeException
    public StorageException(String message) { // задаём публичный конструктор класса с параметром сообщения
        super(message); // вызываем конструктор родительского класса RuntimeException, передавая ему сообщение
    }
}