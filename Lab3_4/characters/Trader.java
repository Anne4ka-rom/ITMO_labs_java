package Lab3_4.characters; // объявляем пакет, указываем расположение класса Trader в структуре проекта

import Lab3_4.locations.Storage; // импортируем класс Storage из пакета locations
import Lab3_4.enums.TransportType; // импортируем перечисление TransportType из пакета enums
import Lab3_4.items.Item; // импортируем класс Item из пакета items
import Lab3_4.exceptions.PurchaseException; // импортируем класс исключения PurchaseException
import java.util.*; // импортируем все классы из пакета java.util (ArrayList, Random, Arrays и др.)

public class Trader extends Character { // объявляем класс Trader, который наследуется от абстрактного класса Character
    private boolean isHappy; // создаём приватное поле для хранения состояния настроения торговца
    private int totalMoneyReceived; // создаём приватное поле для хранения общей суммы полученных денег
    
    public Trader(String name, int money, double courage) { // задаём публичный конструктор класса Trader с параметрами
        super(name, money, courage); // вызываем конструктор родительского класса Character
        this.isHappy = false; // инициализируем поле isHappy значением false (торговец изначально не счастлив)
        this.totalMoneyReceived = 0; // инициализируем поле totalMoneyReceived нулевым значением
    }
    
    @Override // переопределяем метод родительского класса
    public void performAction(String action) { // реализуем абстрактный метод performAction из класса Character
        System.out.println(name + " " + action); // выводим в консоль имя торговца и выполняемое действие
    }

    public void receiveMoney(int amount) { // создаём метод для получения денег
        if (amount > 0) { // проверяем: если сумма положительная
            money += amount; // добавляем сумму к деньгам торговца (поле из родительского класса)
            totalMoneyReceived += amount; // добавляем сумму купленных товара к общей полученной торговцом сумме
        }
    }
    
    public void openDoor() { // создаём метод для открытия двери
        if (isHappy) { // проверяем: если торговец счастлив
            performAction("радостно жмёт на кнопку и дверь открывается"); // выводим сообщение о радостном нажатии на кнопку и открытии двери
        } else { // если торговец не счастлив
            performAction("грустно жмёт на кнопку и дверь открывается"); // выводим сообщение о грустном нажатии на кнопку и открытии двери
        }
    }
    
    public void evaluatePurchases(Shorty shorty1, Shorty shorty2, Storage storage) { // создаём метод для оценки покупок коротышек
        int totalReceived = 0; // создаём переменную для хранения общей суммы полученных денег
        
        performAction("осматривает инвентарь " + shorty1.getName()); // выводим сообщение об осмотре инвентаря первого коротышки
        totalReceived += processShortyPurchase(shorty1, storage); // вызываем метод processShortyPurchase и добавляем результат к общей сумме
        
        performAction("осматривает инвентарь " + shorty2.getName()); // выводим сообщение об осмотре инвентаря второго коротышки
        totalReceived += processShortyPurchase(shorty2, storage); // вызываем метод processShortyPurchase и добавляем результат к общей сумме
        
        totalMoneyReceived += totalReceived; // добавляем полученную сумму к общей сумме полученных денег торговца
        
        isHappy = totalReceived > 0; // если полученная сумма больше 0, торговец становится счастливым
        
        performAction("получил всего " + totalReceived + " руб. от покупок"); // выводим сообщение о общей полученной сумме
    }
    
    private int processShortyPurchase(Shorty shorty, Storage storage) { // создаём приватный метод для обработки покупок одного коротышки
        int moneyReceived = 0; // создаём переменную для хранения суммы полученных денег от текущего коротышки
        
        if (shorty.isInventoryEmpty()) { // проверяем: если инвентарь коротышки пустой
            performAction("видит, что инвентарь " + shorty.getName() + " пуст"); // выводим сообщение о пустом инвентаре
            Item cheapestItem = storage.getCheapestItem(); // получаем самый дешёвый предмет со склада
            
            if (shorty.canAfford(cheapestItem.price())) { // проверяем: может ли коротышка позволить себе самый дешёвый предмет
                Random random = new Random(); // создаём объект Random для генерации случайных чисел
                boolean agreesToBuy = random.nextBoolean(); // генерируем случайное булево значение (true/false с вероятностью 50%)
                
                if (agreesToBuy) { // проверяем: если коротышка согласился купить
                    try { // начинаем блок try для обработки возможного исключения
                        int price = cheapestItem.price(); // получаем цену самого дешёвого предмета
                        shorty.pay(price); // вызываем метод pay у коротышки для оплаты предмета
                        moneyReceived = price; // запоминаем полученную сумму
                        receiveMoney(price); // торговец получает деньги (вызываем метод из этого же класса)
                        shorty.addItem(cheapestItem); // добавляем предмет в инвентарь коротышки
                        performAction("предлагает и " + shorty.getName() + " соглашается купить " + cheapestItem + " за " + price + " руб."); // выводим сообщение об успешной продаже
                    } catch (PurchaseException e) { // перехватываем исключение PurchaseException
                        performAction("не может продать " + cheapestItem + " " + shorty.getName() + ": " + e.getMessage()); // выводим сообщение об ошибке продажи
                    }
                } else { // если коротышка отказался покупать
                    performAction("предлагает " + cheapestItem + " за " + cheapestItem.price() + " руб., но " + shorty.getName() + " отказывается покупать"); // выводим сообщение об отказе от покупки
                }
            } else {  // если у коротышки не хватает денег даже на самый дешёвый предмет
                performAction("грустно смотрит на " + shorty.getName() + " - даже на " + cheapestItem + " не хватает денег"); // выводим сообщение о недостатке денег
            }
        } else { // если инвентарь коротышки не пустой (коротышка уже что-то купил)
            for (Item item : shorty.getInventory()) { // начинаем цикл по всем предметам в инвентаре коротышки
                moneyReceived += item.price(); // добавляем цену каждого предмета к общей полученной сумме
            }
            receiveMoney(moneyReceived); // торговец получает все деньги (вызываем метод из этого же класса)
            performAction("видит, что " + shorty.getName() + " купил " + shorty.getInventory().size() + " предмет на сумму " + moneyReceived + " руб."); // выводим сообщение о покупках коротышки
        }
        
        return moneyReceived; // возвращаем сумму денег, полученную от текущего коротышки
    }
    
    public void leaveGarage() { // создаём метод для отъезда из гаража
        Random random = new Random(); // создаём объект Random для генерации случайных чисел
        TransportType[] allTransports = TransportType.values(); // получаем массив всех возможных типов транспорта
        
        int vehicleCount = random.nextInt(4) + 1; // генерируем случайное количество транспортных средств от 1 до 4
        
        performAction("видит " + vehicleCount + " транспортных средства"); // выводим сообщение о количестве транспортных средств
        
        List<TransportType> shuffledTransports = new ArrayList<>(Arrays.asList(allTransports)); // создаём список из всех типов транспорта
        Collections.shuffle(shuffledTransports); // перемешиваем список в случайном порядке
        
        for (int i = 0; i < vehicleCount && i < shuffledTransports.size(); i++) { // начинаем цикл для вывода информации о транспортах
            TransportType transport = shuffledTransports.get(i); // получаем тип транспорта из перемешанного списка
            System.out.println("В гараже стоит " + transport.getName()); // выводим информацию о транспорте в консоль
        }
        
        TransportType chosenTransport = shuffledTransports.get(random.nextInt(Math.min(vehicleCount, shuffledTransports.size()))); // выбираем случайный транспорт из списка
        
        if (isHappy) { // проверяем: если торговец счастлив
            performAction("благодарит за покупку и уезжает на " + chosenTransport.getName()); // выводим сообщение о благодарности и отъезде
        } else { // если торговец не счастлив
            performAction("грустно прощается и уезжает на " + chosenTransport.getName()); // выводим сообщение о грустном прощании и отъезде
        }
    }
    
    public boolean isHappy() { // создаём геттер для поля isHappy
        return isHappy; // возвращаем значение поля isHappy
    }
    
    public int getTotalMoneyReceived() { // создаём геттер для поля totalMoneyReceived
        return totalMoneyReceived; // возвращаем значение поля totalMoneyReceived
    }
}