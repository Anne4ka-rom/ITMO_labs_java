package Lab3_4.locations; // объявляем пакет, указываем расположение класса Shelf в структуре проекта

import Lab3_4.items.Box; // импортируем класс Box из пакета items
import java.util.List; // импортируем интерфейс List из пакета java.util

public class Shelf { // объявляем класс Shelf
    private int shelfNumber; // создаём приватное поле для хранения номера полки
    private List<Box> boxes; // создаём приватное поле для хранения списка ящиков на полке
    
    public Shelf(int shelfNumber, List<Box> boxes) { // задаём публичный конструктор класса Shelf с параметрами
        this.shelfNumber = shelfNumber; // инициализируем поле shelfNumber переданным значением
        this.boxes = boxes; // инициализируем поле boxes переданным значением
    }
    
    public List<Box> getBoxes() { // создаём геттер для получения списка ящиков
        return boxes; // возвращаем значение поля boxes
    }
    
    public int getShelfNumber() { // создаём геттер для получения номера полки
        return shelfNumber; // возвращаем значение поля shelfNumber
    }
    
    @Override // переопределяем метод родительского класса
    public String toString() { // переопределяем метод toString для строкового представления
        return "Полка " + shelfNumber + " с " + boxes.size() + " ящиками"; // возвращаем строку с номером полки и количеством ящиков
    }
}