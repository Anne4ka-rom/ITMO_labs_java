package Lab3_4.items; // объявляем пакет, указываем расположение класса Item в структуре проекта

import java.util.Objects; // импортируем класс Objects для использования методов equals и hash

public record Item(String name, int price) { // объявляем класс Item как record с полями name и price
    @Override // переопределяем метод родительского класса
    public boolean equals(Object obj) { // переопределяем метод equals для сравнения объектов
        if (this == obj) return true; // проверяем: если объект сравнивается сам с собой -- возвращаем true
        if (obj == null || getClass() != obj.getClass()) return false; // проверяем: если объект является null или объект не принадлежит одному и тому же классу -- возвращаем false
        Item item = (Item) obj; // приводим тип Object к Item
        return price == item.price && Objects.equals(name, item.name); // сравниваем поля price и name и возвращаем результат
    }
    
    @Override // переопределяем метод родительского класса
    public int hashCode() { // переопределяем метод hashCode для корректной работы с коллекциями
        return Objects.hash(name, price); // генерируем хеш-код на основе двух полей
    }
    
    @Override // переопределяем метод родительского класса
    public String toString() { // переопределяем метод toString для строкового представления
        return name + " (" + price + " руб.)"; // возвращаем строку с именем и ценой предмета
    }
}