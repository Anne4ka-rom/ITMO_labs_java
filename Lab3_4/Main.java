package Lab3_4; // объявляем пакет, указываем расположение класса Main в структуре проекта

import Lab3_4.characters.Shorty; // импортируем класс Shorty из пакета characters
import Lab3_4.characters.Shorty.BoxInfo; // импортируем вложенный класс BoxInfo из класса Shorty
import Lab3_4.characters.Trader; // импортируем класс Trader из пакета characters
import Lab3_4.locations.Storage; // импортируем класс Storage из пакета locations
import Lab3_4.locations.Shelf; // импортируем класс Shelf из пакета locations
import Lab3_4.items.Box; // импортируем класс Box из пакета items
import Lab3_4.enums.LocationType; // импортируем перечисление LocationType из пакета enums
import Lab3_4.enums.LightLevel; // импортируем перечисление LightLevel из пакета enums
import Lab3_4.exceptions.StorageException; // импортируем класс исключения StorageException из пакета exceptions
import java.util.*; // импортируем все классы из пакета java.util (ArrayList, List, Random и др.)

public class Main { // объявляем класс Main с главным методом программы
    public static void main(String[] args) { // задаём главный метод программы
         Random random = new Random(); // создаём объект Random для генерации случайных чисел
        
        try { // начинаем блок try для обработки исключений
            LocationType[] locationTypes = LocationType.values(); // получаем все возможные типы локаций
            LocationType randomType = locationTypes[random.nextInt(locationTypes.length)]; // выбираем случайный тип локации
            Storage storage = new Storage(randomType); // создаём склад выбранного типа
            
            Shorty shorty1 = new Shorty("Незнайка", random.nextInt(501), random.nextDouble()); // создаём коротышку Незнайку со случайными деньгами и храбростью
            Shorty shorty2 = new Shorty("Козлик", random.nextInt(501), random.nextDouble()); // создаём коротышку Козлика со случайными деньгами и храбростью
            Trader trader = new Trader("Жулио", 1000, 0.5); // создаём торговца Жулио с фиксированными параметрами
            
            System.out.println("--- Персонажи ---"); // выводим заголовок для информации о персонажах
            System.out.println(shorty1); // выводим информацию о Незнайке
            System.out.println(shorty2); // выводим информацию о Козлике
            System.out.println(trader); // выводим информацию о торговце

            System.out.println("\n=== ИСТОРИЯ О ПРИКЛЮЧЕНИЯХ НА СКЛАДЕ ==="); // выводим заголовок приключения
            
            System.out.println("\n--- Вход на склад ---"); // выводим заголовок для этапа входа на склад
            shorty1.enterStorage(storage); // Незнайка входит на склад
            shorty2.enterStorage(storage); // Козлик входит на склад
            trader.enterStorage(storage); // Жулио входит на склад
            
            List<Shelf> shelves = storage.getShelves(); // получаем список всех полок на складе
            List<BoxInfo> allBoxesWithLocations = new ArrayList<>(); // создаём список для хранения информации о всех ящиках
            
            int boxGlobalIndex = 1;  // создаём счётчик для общего количества ящиков
            for (Shelf shelf : shelves) { // проходимся по всем полкам
                int shelfNumber = shelf.getShelfNumber(); // получаем номер текущей полки
                List<Box> boxes = shelf.getBoxes(); // получаем список ящиков на текущей полке
                
                for (int boxIndex = 0; boxIndex < boxes.size(); boxIndex++) { // проходимся по всем ящикам на полке
                    Box box = boxes.get(boxIndex); // получаем текущий ящик
                    allBoxesWithLocations.add(new BoxInfo( // создаём объект BoxInfo и добавляем в список
                        box, shelfNumber, boxIndex + 1 // передаём ящик, номер полки и номер ящика на полке
                    ));
                    boxGlobalIndex++; // увеличиваем счётчик общего количества ящиков
                }
            }
            
            int totalBoxes = allBoxesWithLocations.size(); // получаем общее количество ящиков
            System.out.println("\nГерои заходят на " + storage + ", на которых лежит суммарно " + totalBoxes + " ящиков");  // выводим информацию о типе склада, количестве полок и общем количестве ящиков
            
            System.out.println("\nРаспределение ящиков по полкам:"); // выводим заголовок для распределения ящиков
            for (Shelf shelf : shelves) { // проходимся по всем полкам
                int shelfNumber = shelf.getShelfNumber(); // получаем номер полки
                int boxesOnShelf = shelf.getBoxes().size(); // получаем количество ящиков на полке
                System.out.println("    На полке " + shelfNumber + " " + boxesOnShelf + " ящиков"); // выводим информацию о полке
            }
            
            System.out.println("\n--- Распределение ящиков между героями ---"); // выводим заголовок для этапа распределения ящиков
            
            double totalCourage = shorty1.getCourage() + shorty2.getCourage(); // вычисляем общую храбрость коротышек
            int boxesForShorty1 = (int) Math.round((shorty1.getCourage() / totalCourage) * totalBoxes); // вычисляем количество ящиков для Незнайки пропорционально храбрости
            int boxesForShorty2 = totalBoxes - boxesForShorty1; // вычисляем количество ящиков для Козлика
            
            boxesForShorty1 = Math.max(1, boxesForShorty1); // если у Незнайки меньше 1 ящика, устанавливаем 1
            boxesForShorty2 = Math.max(1, boxesForShorty2); // если у Козлика меньше 1 ящика, устанавливаем 1
            
            if (boxesForShorty1 + boxesForShorty2 > totalBoxes) { // проверяем: если сумма ящиков больше общего количества
                boxesForShorty2 = totalBoxes - boxesForShorty1; // корректируем количество ящиков для Козлика
            }
            
            System.out.println("\n" + shorty1.getName() + " (храбрость: " + shorty1.getCourage() + ") будет пробовать " + boxesForShorty1 + " ящиков"); // выводим информацию о распределении для Незнайки
            System.out.println("\n" + shorty2.getName() + " (храбрость: " + shorty2.getCourage() + ") будет пробовать " + boxesForShorty2 + " ящиков"); // выводим информацию о распределении для Козлика
            
            Collections.shuffle(allBoxesWithLocations); // перемешиваем список всех ящиков в случайном порядке
            
            List<BoxInfo> shorty1Boxes = new ArrayList<>(); // создаём список ящиков для Незнайки
            List<BoxInfo> shorty2Boxes = new ArrayList<>(); // создаём список ящиков для Козлика
            
            for (int i = 0; i < allBoxesWithLocations.size(); i++) { // пробегаем по всем ящикам
                if (i < boxesForShorty1) { // проверяем: если индекс меньше количества ящиков для Незнайки
                    shorty1Boxes.add(allBoxesWithLocations.get(i)); // добавляем ящик в список Незнайки
                } else if (i < boxesForShorty1 + boxesForShorty2) { // проверяем: если индекс в диапазоне для Козлика
                    shorty2Boxes.add(allBoxesWithLocations.get(i)); // добавляем ящик в список Козлика
                }
            }
            
            System.out.println("\n--- Исследование склада ---"); // выводим заголовок для этапа исследования
            System.out.println("\n" + shorty1.getName() + " исследует склад:"); // выводим информацию о Незнайке
            int spentByShorty1 = shorty1.exploreStorage(shorty1Boxes); // вызываем метод исследования для Незнайки
            
            System.out.println("\n" + shorty2.getName() + " исследует склад:"); // выводим информацию о Козлике
            int spentByShorty2 = shorty2.exploreStorage(shorty2Boxes); // вызываем метод исследования для Козлика
            
            int totalSpent = spentByShorty1 + spentByShorty2; // вычисляем общую потраченную сумму
            System.out.println("\nВсего потрачено: " + totalSpent + " руб."); // выводим общую потраченную сумму
            
            System.out.println("\n--- Оценка покупки ---"); // выводим заголовок для этапа оценки покупок
            trader.evaluatePurchases(shorty1, shorty2, storage); // Жулио оценивает покупки коротышек
            
            System.out.println("\n--- Выход со склада ---"); // выводим заголовок для этапа выхода со склада
            trader.openDoor(); // Жулио открывает дверь
            shorty1.exitStorage(); // Незнайка выходит со склада
            shorty2.exitStorage(); // Козлик выходит со склада
            trader.exitStorage(); // Жулио выходит со склада
            
            LightLevel corridorLight = LightLevel.values()[random.nextInt(LightLevel.values().length)]; // выбираем случайный уровень освещения
            int corridorLength = random.nextInt(20) + 1; // генерируем случайную длину коридора от 1 до 20 метров
            
            System.out.println("\n--- Коридор ---"); // выводим заголовок для этапа прохода по коридору
            shorty1.goThroughCorridor(corridorLength, corridorLight); // Незнайка идёт по коридору
            shorty2.goThroughCorridor(corridorLength, corridorLight); // Козлик идёт по коридору
            trader.goThroughCorridor(corridorLength, corridorLight); // Жулио идёт по коридору
            
            System.out.println("\n--- Лестница ---"); // выводим заголовок для этапа спуска по лестнице
            shorty1.goDownStairs(); // Незнайка спускается по лестнице
            shorty2.goDownStairs(); // Козлик спускается по лестнице
            trader.goDownStairs(); // Жулио спускается по лестнице
            
            System.out.println("\n--- Гараж ---"); // выводим заголовок для этапа входа в гараж
            shorty1.enterGarage(); // Незнайка входит в гараж
            shorty2.enterGarage(); // Козлик входит в гараж
            trader.enterGarage(); // торговец входит в гараж
            
            trader.leaveGarage(); // торговец уезжает из гаража
            
            System.out.println("\n=== КОНЕЦ ИСТОРИИ ==="); // выводим заголовок для конца истории
            System.out.println("\n=== ИТОГИ ==="); // выводим заголовок для итогов
            System.out.println("\n" + shorty1.getName() + ":"); // выводим заголовок для информации о Незнайке
            System.out.println("    Инвентарь: " + (shorty1.isInventoryEmpty() ? "пуст" : shorty1.getInventory())); // выводим инвентарь Незнайки
            System.out.println("    Остаток денег: " + shorty1.getMoney() + " руб."); // выводим остаток денег Незнайки
            System.out.println("    Попробовал открыть ящиков: " + shorty1.getBoxesTried()); // выводим количество попыток открытия ящиков
            System.out.println("    Успешно открыл: " + shorty1.getBoxesOpened()); // выводим количество успешно открытых ящиков
            
            System.out.println("\n" + shorty2.getName() + ":"); // выводим заголовок для информации о Козлике
            System.out.println("    Инвентарь: " + (shorty2.isInventoryEmpty() ? "пуст" : shorty2.getInventory())); // выводим инвентарь Козлика
            System.out.println("    Остаток денег: " + shorty2.getMoney() + " руб."); // выводим остаток денег Козлика
            System.out.println("    Попробовал открыть ящиков: " + shorty2.getBoxesTried()); // выводим количество попыток открытия ящиков
            System.out.println("    Успешно открыл: " + shorty2.getBoxesOpened()); // выводим количество успешно открытых ящиков
            
            System.out.println("\n" + trader.getName() + ":"); // выводим заголовок для информации о торговце
            System.out.println("    Настроение: " + (trader.isHappy() ? "доволен" : "недоволен")); // выводим настроение торговца
            System.out.println("    Получил денег: " + trader.getTotalMoneyReceived() + " руб."); // выводим полученные деньги торговца
            System.out.println("    Всего денег: " + trader.getMoney() + " руб."); // выводим общие деньги торговца
            
            System.out.println("\nВсего на складе было: " + totalBoxes + " ящиков"); // выводим общее количество ящиков на складе
            System.out.println("Всего открыто ящиков: " + (shorty1.getBoxesOpened() + shorty2.getBoxesOpened())); // выводим общее количество открытых ящиков
            
        } catch (StorageException e) { // перехватываем исключение StorageException
            System.err.println("Ошибка склада: " + e.getMessage()); // выводим сообщение о неожиданной ошибке
        } catch (Exception e) { // перехватываем любые другие исключения
            System.err.println("Неожиданная ошибка: " + e.getMessage()); // выводим сообщение о неожиданной ошибке
            e.printStackTrace(); // выводим трассировку стека исключения
        }
    }
}