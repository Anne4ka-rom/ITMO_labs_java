package Lab3_4.characters; // объявляем пакет, указываем расположение класса Shorty в структуре проекта

import Lab3_4.items.Box; // импортируем класс Box из пакета items
import Lab3_4.items.Item; // импортируем класс Item из пакета items
import Lab3_4.exceptions.PurchaseException; // импортируем класс исключения PurchaseException
import java.util.*; // импортируем все классы из пакета java.util (ArrayList, List, Random и др.)

public class Shorty extends Character { // объявляем класс Shorty, который наследуется от абстрактного класса Character
    private int boxesOpened; // создаём приватное поле для хранения количества открытых ящиков
    private int boxesTried; // создаём приватное поле для хранения количества попыток открытия ящиков
    
    public static class BoxInfo { // объявляем вложенный статический класс BoxInfo для передачи информации о ящиках
        public final Box box; // создаём публичное неизменяемое поле для хранения объекта ящика
        public final int shelfNumber; // создаём публичное неизменяемое поле для хранения номера полки
        public final int boxNumberOnShelf; // создаём публичное неизменяемое поле для хранения номера ящика на полке
        
        public BoxInfo(Box box, int shelfNumber, int boxNumberOnShelf) { // задаём конструктор класса BoxInfo с параметрами
            this.box = box; // инициализируем поле box переданным значением
            this.shelfNumber = shelfNumber; // инициализируем поле shelfNumber переданным значением
            this.boxNumberOnShelf = boxNumberOnShelf; // инициализируем поле boxNumberOnShelf переданным значением
        }
    }
    
    public Shorty(String name, int money, double courage) { // задаём публичный конструктор класса Shorty с параметрами
        super(name, money, courage); // вызываем конструктор родительского класса Character
        this.boxesOpened = 0; // инициализируем поле boxesOpened нулевым значением
        this.boxesTried = 0; // инициализируем поле boxesTried нулевым значением
    }
    
    @Override // переопределяем метод родительского класса
    public void performAction(String action) {// реализуем абстрактный метод performAction из класса Character 
        System.out.println(name + " " + action); // выводим в консоль имя персонажа и выполняемое действие
    }
    
    public boolean canAfford(int price) { // создаём метод для проверки возможности покупки по цене
        return money >= price; // возвращаем true, если денег достаточно для покупки
    }
    
    public void pay(int amount) throws PurchaseException { // создаём метод оплаты, который может выбросить исключение PurchaseException
        if (amount < 0) { // проверяем: если сумма оплаты отрицательная
            throw new PurchaseException("Сумма не может быть отрицательной");
        }
        if (money < amount) { // проверяем: если денег меньше, чем сумма оплаты
            throw new PurchaseException("Недостаточно денег"); // выбрасываем исключение
        }
        money -= amount; // вычитаем сумму оплаты за товары из денег персонажа
    }
    
    public void addItem(Item item) { // создаём метод для добавления предмета в инвентарь
        inventory.add(item); // добавляем предмет в список inventory (инвентарь)
    }
    
    public boolean isInventoryEmpty() { // создаём метод для проверки пустоты инвентаря
        return inventory.isEmpty(); // возвращаем true, если список inventory пуст
    }
    
    public List<Item> getInventory() { // создаём метод для получения инвентаря
        return new ArrayList<>(inventory); // возвращаем копию списка inventory (защита от изменений)
    }
    
    public int exploreStorage(List<BoxInfo> boxesToTryList) { // создаём метод для исследования склада
        performAction("подходит к ящикам на складе"); // вызываем метод performAction с сообщением о подходе к ящикам
        Random random = new Random(); // создаём объект Random для генерации случайных чисел
        int totalSpent = 0; // создаём переменную для хранения общей потраченной суммы денег
        
        if (boxesToTryList.isEmpty()) { // проверяем: если список ящиков пустой
            performAction("не нашел ни одного ящика на складе!"); // выводим сообщение об отсутствии ящиков
            return 0; // возвращаем 0, так как ничего не было потрачено
        }
        
        performAction("собирается попробовать открыть " + boxesToTryList.size() + " ящиков"); // выводим сообщение о количестве ящиков для попытки открытия
        
        for (BoxInfo boxInfo : boxesToTryList) { // проходимся по всем элементам списка boxesToTryList
            Box box = boxInfo.box; // получаем объект ящика из текущего элемента BoxInfo
            boxesTried++; // увеличиваем счетчик попыток открытия ящиков
            
            performAction("пытается открыть ящик " + boxInfo.boxNumberOnShelf + " на полке " + boxInfo.shelfNumber + "..."); // выводим сообщение о попытке открытия конкретного ящика
            
            if (box.open()) { // проверяем: если метод open ящика вернул true (ящик открылся)
                performAction("успешно открыл ящик!"); // выводим сообщение об успешном открытии
                boxesOpened++; // увеличиваем счетчик успешно открытых ящиков
                totalSpent += tryTakeItemFromBox(box, random); // пытаемся взять предмет из ящика и добавляем цену покупки к общей сумме купленных товаров
            } else { // если ящик не открылся
                performAction("не смог открыть ящик. Он оказался закрыт."); // выводим сообщение о неудачной попытке открытия
            }
        }
        
        return totalSpent; // возвращаем общую сумму, потраченную на покупку предметов из ящиков
    }
    
    private int tryTakeItemFromBox(Box box, Random random) { // создаём приватный метод для попытки взять предмет из ящика
        Item item = box.getItem(); // получаем предмет из ящика
        
        if (random.nextDouble() <= courage) { // проверяем: если случайное число от 0 до 1 меньше или равно уровню храбрости
            if (canAfford(item.price())) { // проверяем: если персонаж может позволить себе предмет по цене
                try { // начинаем блок try для обработки возможного исключения
                    pay(item.price()); // вызываем метод pay для оплаты предмета
                    addItem(item); // добавляем предмет в инвентарь персонажа
                    performAction("берет " + item + ". Осталось денег: " + money + " руб."); // выводим сообщение о взятии предмета
                    return item.price(); // возвращаем цену предмета как потраченную сумму
                } catch (PurchaseException e) { // перехватываем исключение PurchaseException
                    performAction("не смог купить " + item + ": " + e.getMessage()); // выводим сообщение об ошибке покупки
                }
            } else { // если персонаж не может позволить себе предмет
                performAction("хочет взять " + item + ", но не хватает денег (нужно: " + item.price() + ", есть: " + money + ")"); // выводим сообщение о недостатке денег
            }
        } else { // если персонаж испугался и не решился взять предмет
            performAction("боится взять " + item + " из ящика"); // выводим сообщение о страхе взять предмет
        }
        return 0; // возвращаем 0, так как предмет не был взят и деньги не потрачены
    }
    
    public boolean decideToBuy(Item item) { // создаём метод для принятия решения о покупке у торговца
        Random random = new Random(); // создаём новый объект Random для генерации случайных чисел
        // вычисляем фактор решения на основе храбрости и случайности
        double decisionFactor = courage * 0.7 + random.nextDouble() * 0.3; // 70% зависит от храбрости, 30% от случайности
        return decisionFactor > 0.5; // возвращаем true, если фактор решения больше 0.5, иначе false
    }
    
    public int getBoxesOpened() { // создаем геттер для поля boxesOpened
        return boxesOpened; // возвращаем количество открытых ящиков
    }
    
    public int getBoxesTried() { // создаем геттер для поля boxesTried
        return boxesTried; // возвращаем количество попыток открытия ящиков
    }
}