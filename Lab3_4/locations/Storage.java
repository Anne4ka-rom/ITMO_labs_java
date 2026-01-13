package Lab3_4.locations; // объявляем пакет, указываем расположение класса Storage в структуре проекта

import Lab3_4.enums.LocationType; // импортируем перечисление LocationType из пакета enums
import Lab3_4.items.Item; // импортируем класс Item из пакета items
import Lab3_4.items.Box; // импортируем класс Box из пакета items
import Lab3_4.exceptions.StorageException; // импортируем класс исключения StorageException из пакета exceptions
import java.util.*; // импортируем все классы из пакета java.util (ArrayList, List, Random и др.)

public class Storage { // объявляем класс Storage
    private LocationType type; // создаём приватное поле для хранения типа склада
    private List<Shelf> shelves; // создаём приватное поле для хранения списка полок
    private List<Item> availableItems; // создаём приватное поле для хранения списка доступных предметов
    
    public Storage(LocationType type) { // задаём публичный конструктор класса Storage с параметром
        this.type = type; // инициализируем поле type переданным значением
        this.shelves = new ArrayList<>(); // создаём новый пустой ArrayList для полок
        this.availableItems = generateItemsForType(type); // генерируем предметы для данного типа склада
        generateRandomStorage(); // генерируем случайную структуру склада
    }
    
    private List<Item> generateItemsForType(LocationType type) { // создаём приватный метод для генерации предметов по типу склада
        List<Item> items = new ArrayList<>(); // создаём новый список для предметов
        
        switch (type) { // начинаем оператор switch по типу склада
            case TOYS: // если тип склада -- "склад игрушек"
                items.add(new Item("кукла", 25)); // добавляем куклу ценой 25
                items.add(new Item("мяч", 60)); // добавляем мяч ценой 60
                items.add(new Item("поезд", 120)); // добавляем поезд ценой 120
                break; // выходим из case
            case WEAPONS: // если тип склада -- "склад игрушек"
                items.add(new Item("меч", 30)); // добавляем меч ценой 30
                items.add(new Item("пистолет", 140)); // добавляем пистолет ценой 140
                items.add(new Item("ружьё", 450)); // добавляем ружьё ценой 450
                break; // выходим из case
            case BOOKS: // если тип склада -- "склад книг"
                items.add(new Item("детектив", 200)); // добавляем детектив ценой 200
                items.add(new Item("классика", 110)); // добавляем классику ценой 110
                items.add(new Item("сказки", 80)); // добавляем сказки ценой 80
                break; // выходим из case
        }
        
        Collections.shuffle(items); // перемешиваем список предметов в случайном порядке
        return items; // возвращаем список предметов
    }
    
    private void generateRandomStorage() { // создаём приватный метод для генерации случайной структуры склада
        Random random = new Random(); // создаём объект Random для генерации случайных чисел
        int shelfCount = random.nextInt(4) + 1; // генерируем случайное количество полок от 1 до 4
        
        for (int shelfNum = 1; shelfNum <= shelfCount; shelfNum++) { // начинаем цикл для создания полок
            int boxCount = random.nextInt(12) + 1; // генерируем случайное количество ящиков на полке от 1 до 12
            List<Box> boxes = new ArrayList<>(); // создаём новый список для ящиков
            
            for (int j = 0; j < boxCount; j++) { // начинаем цикл для создания ящиков
                Item randomItem = availableItems.get(random.nextInt(availableItems.size())); // выбираем случайный предмет из доступных
                boxes.add(new Box(randomItem)); // создаём ящик с выбранным предметом и добавляем в список
            }
            
            shelves.add(new Shelf(shelfNum, boxes)); // создаём полку с номером и ящиками, добавляем в список полок 
        }
    }
    
    public Item getCheapestItem() { // создаём метод для получения самого дешёвого предмета
        return availableItems.stream() // создаём поток из списка доступных предметов
                .min(Comparator.comparingInt(Item::price)) // находим предмет с минимальной ценой
                .orElseThrow(() -> new StorageException("Нет доступных товаров")); // если предмет не найден, выбрасываем исключение
    }
    
    public LocationType getType() { // создаём геттер для получения типа склада
        return type; // возвращаем значение поля type
    }
    
    public List<Shelf> getShelves() { // создаём геттер для получения списка полок
        return shelves; // возвращаем значение поля shelves
    }
    
    @Override // переопределяем метод родительского класса
    public String toString() { // переопределяем метод toString для строкового представления
        return "склад " + type.getName() + " с " + shelves.size() + " полками"; // возвращаем строку с типом склада и количеством полок
    }
}