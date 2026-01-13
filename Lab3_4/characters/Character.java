package Lab3_4.characters; // объявляем пакет, указываем расположение класса Character в структуре проекта

import Lab3_4.items.Item; // имортируем класс Item из пакета items
import Lab3_4.locations.Storage;
import Lab3_4.enums.LightLevel;
import java.util.*; // импортируем все классы из пакета java.util (ArrayList, List и др.)

public abstract class Character { // объявляем абстрактный класс Character
    protected String name; // создаём защищенное поле для хранения имени персонажа
    protected int money; // создаём защищенное поле для хранения количества денег
    protected double courage; // создаём защищенное поле для уровня храбрости (от 0 до 1 включительно)
    protected List<Item> inventory; // создаём защищенный список для инвентаря предметов
    
    public Character(String name, int money, double courage) { // задаём публичный конструктор класса с параметрами
        this.name = name; // инициализируем поле name переданным значением
        this.money = money; // инициализируем поле money переданным значением
        this.courage = Math.max(0, Math.min(1, courage)); // инициализируем courage с ограничением в диапазоне [0, 1]
        this.inventory = new ArrayList<>(); // создаём новый пустой ArrayList для инвенторя
    }
    
    public abstract void performAction(String action); // задаём абстрактный метод -- должен быть реализован в подклассах
    
    public void enterStorage(Storage storage) { // создаём метод для входа на склад
        performAction("заходит на склад " + storage.getType().getName()); // вызываем метод performAction с сообщением о входе на склад
    }
    
    public void exitStorage() { // создаём метод для выхода со склада
        performAction("выходит со склада"); // вызываем метод performAction с сообщением о выходе со склада
    }
    
    public void goThroughCorridor(int length, LightLevel light) { // создаём метод для прохода по коридору с параметрами длины и уровня освещения
        performAction("идет по коридору длиной " + length + "м. Освещение: " + light.getDescription()); // вызываем метод performAction с сообщением о проходе по коридору
    }
    
    public void goDownStairs() { // создаём метод для спуска по лестнице
        performAction("спускается по винтовой лестнице вниз"); // вызываем метод performAction с сообщением о спуске по лестнице
    }
    
    public void enterGarage() { // создаём метод для входа в гараж
        performAction("оказывается в подземном гараже"); // вызываем метод performAction с сообщением о входе в гараж
    }
    
    public int getMoney() { // создаём геттер для поля money
        return money; // возвращаем значение поля money
    }
    
    public String getName() { // создаём геттер для поля name
        return name;  // возвращаем значение поля name
    }
    
    public double getCourage() { // создаём геттер для поля courage
        return courage;  // возвращаем значение поля courage
    }
    
    @Override // переопределяем метод родительского класса (переопределяем метод equals класса Object)
    public boolean equals(Object obj) { // переопределяем метод equals для сравнения объектов
        if (this == obj) return true; // проверяем: если объект сравнивается сам с собой -- возвращаем true
        if (obj == null || getClass() != obj.getClass()) return false; // проверяем: если объект является null или объект не принадлежит одному и тому же классу -- возвращаем false
        Character character = (Character) obj; // приведение типа Object к Character
        return money == character.money && // сравниваем поля money
               Double.compare(character.courage, courage) == 0 && // сравниваем поля courage (с учетом того, что у double есть погрешность)
               Objects.equals(name, character.name); // сравнение поля name (с учетом, что в name может быть значение null, а такого не должно быть)
    }
    
    @Override // переопределяем метод родительского класса
    public int hashCode() { // переопределяем метода hashCode для корректной работы с коллекциями
        return Objects.hash(name, money, courage); // генерируем хеш-кода на основе трех полей
    }
    
    @Override // переопределяем метод родительского класса
    public String toString() { // переопределяем метод toString для строкового представления
        return name + " (деньги: " + money + " руб., храбрость: " + courage + ")"; // форматируем строку с информацией о персонаже
    }
}