package Lab3_4.items; // объявляем пакет, указываем расположение класса Box в структуре проекта

import java.util.Objects; // импортируем класс Objects для использования методов equals и hash

public class Box implements Openable { // объявляем класс Box, который реализует интерфейс Openable
    private boolean isOpen; // создаём приватное поле для хранения состояния ящика (открыт/закрыт)
    private Item item; // создаём приватное поле для хранения предмета внутри ящика
    
    public Box(Item item) { // задаём публичный конструктор класса Box с параметром
        this.isOpen = false; // инициализируем поле isOpen значением false (все ящики изначально закрыты)
        this.item = item; // инициализируем поле item переданным значением
    }
    
    @Override // переопределяем метод интерфейса Openable
    public boolean open() { // реализуем метод open из интерфейса Openable
        if (!isOpen) { // проверяем: если ящик ещё не открыт
            // ящик открывается с вероятностью 50%
            isOpen = new java.util.Random().nextBoolean(); // генерируем случайное булево значение и присваиваем его полю isOpen
            return isOpen; // возвращаем результат открытия (true -- открылся, false -- не открылся)
        }
        return true; // возвращаем true, если ящик уже был открыт
    }
    
    @Override // переопределяем метод интерфейса Openable
    public boolean isOpen() { // реализуем метод isOpen из интерфейса Openable
        return isOpen; // возвращаем значение поля isOpen
    }
    
    public Item getItem() { // создаём геттер для получения предмета из ящика
        return item; // возвращаем значение поля item
    }
    
    @Override // переопределяем метод родительского класса
    public boolean equals(Object obj) { // переопределяем метод equals для сравнения объектов
        if (this == obj) return true; // проверяем: если объект сравнивается сам с собой -- возвращаем true
        if (obj == null || getClass() != obj.getClass()) return false; // проверяем: если объект является null или объект не принадлежит одному и тому же классу -- возвращаем false
        Box box = (Box) obj; // приводим тип Object к Box
        return isOpen == box.isOpen && Objects.equals(item, box.item); // сравниваем поля isOpen и item и возвращаем результат
    }
    
    @Override // переопределяем метод родительского класса
    public int hashCode() { // переопределяем метод hashCode для корректной работы с коллекциями
        return Objects.hash(isOpen, item); // генерируем хеш-код на основе двух полей
    }
    
    @Override // переопределяем метод родительского класса
    public String toString() { // переопределяем метод toString для строкового представления
        return "Ящик [" + (isOpen ? "открыт" : "закрыт") + "] с " + item; // возвращаем строку с состоянием ящика и предметом внутри
    }
}