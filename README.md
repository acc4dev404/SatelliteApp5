# Реализация рефакторинга с использованием паттернов Factory и Builder

## Обзор изменений

В данной версии проекта проведен рефакторинг с использованием порождающих паттернов GoF (Factory и Builder) для отделения конструирования объектов от бизнес-логики и упрощения расширения семейства спутников.

---

## Что было добавлено

### 1. **Пакет `constants` для централизованного хранения констант**

#### 📁 `src/main/java/ru/bmstu/constants/EnergySystemConstants.java`
```java
package ru.bmstu.constants;

public final class EnergySystemConstants {
    public static final double LOW_BATTERY_THRESHOLD = 0.2;
    public static final double MAX_BATTERY = 1.0;
    public static final double MIN_BATTERY = 0.0;
    public static final double DEFAULT_BATTERY_LEVEL = 0.5;
    
    private EnergySystemConstants() {}
}
```

#### 📁 `src/main/java/ru/bmstu/constants/SatelliteConstants.java`
```java
package ru.bmstu.constants;

public final class SatelliteConstants {
    public static final double COMMUNICATION_ENERGY_CONSUMPTION = 0.05;
    public static final double IMAGING_ENERGY_CONSUMPTION = 0.08;
    public static final double DEFAULT_COMMUNICATION_BANDWIDTH = 100.0;
    public static final double DEFAULT_IMAGING_RESOLUTION = 1.0;
    public static final double MIN_BANDWIDTH = 10.0;
    public static final double MAX_BANDWIDTH = 10000.0;
    public static final double MIN_RESOLUTION = 0.1;
    public static final double MAX_RESOLUTION = 100.0;
    
    private SatelliteConstants() {}
}
```

### 2. **Паттерн Builder для EnergySystem**

#### 📁 `src/main/java/ru/bmstu/EnergySystem.java` (обновленный)
- Создание EnergySystem через `EnergySystem.builder().batteryLevel(0.8).build()`
- Валидация значений с использованием констант
- Значение по умолчанию для уровня заряда (0.5)
- Методы `consume()` и `hasSufficientPower()` для управления энергией

```java
// Пример использования
EnergySystem energy = EnergySystem.builder()
        .batteryLevel(0.9)
        .build();
```

### 3. **Паттерн Factory для создания спутников**

#### 📁 `src/main/java/ru/bmstu/factories/SatelliteFactory.java` (интерфейс)
```java
public interface SatelliteFactory {
    Satellite createSatellite(String name, double batteryLevel);
}
```

#### 📁 `src/main/java/ru/bmstu/factories/CommunicationSatelliteFactory.java`
- Фабрика для создания спутников связи
- Валидация параметра bandwidth
- Конструктор с параметром и без (значение по умолчанию)

#### 📁 `src/main/java/ru/bmstu/factories/ImagingSatelliteFactory.java`
- Фабрика для создания спутников ДЗЗ
- Валидация параметра resolution
- Конструктор с параметром и без (значение по умолчанию)

#### 📁 `src/main/java/ru/bmstu/factories/SatelliteFactoryProvider.java`
- Фабрика для предоставления нужной фабрики по типу спутника
- Поддержка Enum `SatelliteType`

```java
// Пример использования фабрик
SatelliteFactory commFactory = new CommunicationSatelliteFactory(500);
Satellite commSat = commFactory.createSatellite("Связь-1", 0.85);

SatelliteFactory imgFactory = new ImagingSatelliteFactory(2.5);
Satellite imgSat = imgFactory.createSatellite("ДЗЗ-1", 0.9);

// Использование провайдера
SatelliteFactory factory = SatelliteFactoryProvider.getFactory(
    SatelliteFactoryProvider.SatelliteType.COMMUNICATION, 500.0);
```

### 4. **Новые тестовые классы**

#### 📁 `src/test/java/ru/bmstu/factories/SatelliteFactoryTest.java`
- Тестирование создания спутников через фабрики
- Проверка параметров по умолчанию
- Проверка валидации граничных значений
- Тестирование SatelliteFactoryProvider

#### 📁 `src/test/java/ru/bmstu/EnergySystemBuilderTest.java`
- Тестирование создания EnergySystem через Builder
- Проверка значений по умолчанию
- Проверка валидации (ограничение min/max)
- Тестирование методов consume() и hasSufficientPower()

---

## Что было изменено

### 1. **EnergySystem.java**
- **Было**: Прямое создание через конструктор `new EnergySystem(batteryLevel)`
- **Стало**: Создание через Builder с валидацией и значениями по умолчанию
- Добавлено использование констант из `EnergySystemConstants`

### 2. **Satellite.java**
- **Было**: Прямое создание EnergySystem через `new EnergySystem(batteryLevel)`
- **Стало**: Создание EnergySystem через Builder
- Добавлен второй конструктор для инъекции готового EnergySystem

### 3. **CommunicationSatellite.java и ImagingSatellite.java**
- Добавлено использование констант из `SatelliteConstants` для энергопотребления
- Добавлены конструкторы с EnergySystem

### 4. **SatelliteConstellation.java**
- Сохранен публичный конструктор для обратной совместимости
- Добавлен приватный конструктор для Builder
- Добавлен встроенный Builder класс (опционально)

### 5. **SpaceOperationCenterService.java**
- Оптимизирован метод `showConstellationStatus()` - теперь `getSatellites()` вызывается один раз

### 6. **SpaceOperationCenterServiceMockTest.java**
- Исправлен тест `showConstellationStatus_ShouldShowStatus()` - теперь ожидает 2 вызова `getSatellites()`
- Добавлена настройка мока для возврата списка спутников

---

## 📁 Новая структура проекта

```
src/main/java/ru/bmstu/
├── constants/
│   ├── EnergySystemConstants.java
│   └── SatelliteConstants.java
├── factories/
│   ├── SatelliteFactory.java
│   ├── CommunicationSatelliteFactory.java
│   ├── ImagingSatelliteFactory.java
│   └── SatelliteFactoryProvider.java
├── repository/
│   └── ConstellationRepository.java
├── services/
│   └── SpaceOperationCenterService.java
├── EnergySystem.java (с Builder)
├── Satellite.java
├── CommunicationSatellite.java
├── ImagingSatellite.java
├── SatelliteState.java
├── SatelliteConstellation.java
└── Main.java

src/test/java/ru/bmstu/
├── factories/
│   └── SatelliteFactoryTest.java
├── repository/
│   ├── ConstellationRepositoryUnitTest.java
│   ├── ConstellationRepositoryMockTest.java
│   └── ConstellationRepositoryIntegrationTest.java
├── services/
│   └── SpaceOperationCenterServiceMockTest.java
└── EnergySystemBuilderTest.java
```

---

## Реализованные паттерны

### 1. **Factory Method (Фабричный метод)**
- **Интерфейс**: `SatelliteFactory`
- **Конкретные фабрики**: `CommunicationSatelliteFactory`, `ImagingSatelliteFactory`
- **Назначение**: Создание спутников без привязки к конкретным классам

### 2. **Builder (Строитель)**
- **Класс**: `EnergySystem.EnergySystemBuilder`
- **Назначение**: Пошаговое создание EnergySystem с валидацией и значениями по умолчанию

### 3. **Simple Factory (Простая фабрика) - опционально**
- **Класс**: `SatelliteFactoryProvider`
- **Назначение**: Централизованное предоставление фабрик по типу спутника

---

## Покрытие тестами

| Тестовый класс | Количество тестов | Что проверяет |
|----------------|-------------------|---------------|
| `SatelliteFactoryTest.java` | 5 | Создание спутников через фабрики, значения по умолчанию, валидацию |
| `EnergySystemBuilderTest.java` | 6 | Создание EnergySystem, значения по умолчанию, consume, hasSufficientPower |
| `ConstellationRepositoryUnitTest.java` | 8 | CRUD операции репозитория |
| `ConstellationRepositoryMockTest.java` | 6 | Вызовы методов репозитория |
| `ConstellationRepositoryIntegrationTest.java` | 4 | Полный жизненный цикл в Spring-контексте |
| `SpaceOperationCenterServiceMockTest.java` | 5 | Вызовы методов сервиса |

![Тесты](assets/Screenshot_1.png "Тесты")
![Тесты](assets/Screenshot_2.png "Тесты")
![Тесты](assets/Screenshot_3.png "Тесты")
![Тесты](assets/Screenshot_4.png "Тесты")
![Тесты](assets/Screenshot_5.png "Тесты")

**Всего тестов: 34**

---

## Команды для запуска

```powershell
# Сборка проекта
.\gradlew.bat clean build

# Запуск всех тестов
.\gradlew.bat test

# Запуск с генерацией отчета JaCoCo
.\gradlew.bat test jacocoTestReport

# Запуск конкретного тестового класса
.\gradlew.bat test --tests ru.bmstu.factories.SatelliteFactoryTest

# Запуск с подробным выводом
.\gradlew.bat test --info
```

---

## Отчеты

| Отчет | Путь |
|-------|------|
| Результаты тестов | `build/reports/tests/test/index.html` |
| Покрытие JaCoCo | `build/reports/jacoco/test/html/index.html` |

![Отчеты](assets/Screenshot_6.png "Отчеты")
![Отчеты](assets/Screenshot_7.png "Отчеты")
---

## Преимущества новой архитектуры

1. **Отделение конструирования от бизнес-логики** - создание объектов вынесено в фабрики
2. **Упрощение расширения** - легко добавить новый тип спутника, создав новую фабрику
3. **Гибкость настройки** - Builder позволяет создавать объекты с различными параметрами
4. **Централизованное управление константами** - все константы в одном месте
5. **Валидация на этапе создания** - фабрики и builder проверяют корректность параметров
6. **Тестируемость** - легко создавать тестовые объекты с заданными параметрами
7. **Производительность** - оптимизирован метод `showConstellationStatus()` (один вызов `getSatellites()`)

---

## Примечания

1. **Lombok** используется для генерации геттеров и toString
2. **JaCoCo** генерирует отчеты о покрытии кода тестами
3. **Обратная совместимость** сохранена - старый код продолжает работать
4. **Все тесты проходят** - проверено в Mockito и Spring-контексте