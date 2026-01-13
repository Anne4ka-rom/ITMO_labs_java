package Lab3_4.exceptions; // объявляем пакет, указываем расположение класса PurchaseException в структуре проекта

public class PurchaseException extends Exception { // объявляем класс PurchaseException, который наследуется от класса Exception
    public PurchaseException(String message) { // задаём публичный конструктор класса с параметром сообщения
        super(message); // вызываем конструктор родительского класса Exception, передавая ему сообщение
    }
    
    @Override // переопределяем метод родительского класса
    public String getMessage() { // переопределяем метод для получения сообщения об ошибке
        return "Ошибка покупки: " + super.getMessage(); // возвращаем сообщение с добавлением префикса "Ошибка покупки: "
    }
}