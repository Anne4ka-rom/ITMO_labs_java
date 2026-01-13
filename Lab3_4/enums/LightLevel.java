package Lab3_4.enums; // объявляем пакет, указываем расположение перечисления LightLevel в структуре проекта

public enum LightLevel { // объявляем перечисление (enum) LightLevel для уровней освещения
    BRIGHT("ярко"), // объявляем константу BRIGHT со значением "ярко"
    DIM("тускло"), // объявляем константу DIM со значением "тускло"
    DARK("темно"); // объявляем константу DARK со значением "темно"
    
    private final String description; // создаём приватное неизменяемое поле для хранения описания уровня освещения
    
    LightLevel(String description) { // задаём конструктор перечисления с параметром
        this.description = description; // инициализируем поле description переданным значением
    }
    
    public String getDescription() { // создаём геттер для получения описания уровня освещения
        return description; // возвращаем значение поля description
    }
}