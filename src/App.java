import java.util.Scanner;

public class App {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(final String[] args) {
        System.out.println("=== Лабораторная работа ===");
        System.out.println("Аблаева Карина");

        boolean exit = false;

        while (!exit) {
            printMenu();

            final int choice = readInt("Выберите задание (0-3): ");

            switch (choice) {
                case 1:
                    demonstratePoints();
                    break;
                case 2:
                    demonstrateLines();
                    break;
                case 3:
                    demonstrateStudents();
                    break;
                case 0:
                    exit = true;
                    break;
                default:
                    System.out.println("Неверный выбор-с!");
                    break;
            }
        }

        SCANNER.close();
        System.out.println("Программа завершена-с!");
    }

    private static void printMenu() {
        System.out.println("\n=== Главное меню ===");
        System.out.println("1 - Работа с точками");
        System.out.println("2 - Работа с линиями");
        System.out.println("3 - Работа со студентами");
        System.out.println("0 - Выход");
    }

    private static void demonstratePoints() {
        System.out.println("\n=== Работа с точками ===");

        final int n = readInt("Сколько точек создать? ");

        if (n <= 0) {
            System.out.println("Количество точек должно быть больше 0!");
            return;
        }

        final Point[] points = new Point[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nТочка " + (i + 1) + ":");
            final int x = readInt("  Введите x: ");
            final int y = readInt("  Введите y: ");
            points[i] = new Point(x, y);
        }

        System.out.println("\nСозданные точки:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + points[i]);
        }

        if (n > 0) {
            System.out.println("\nХотите изменить координаты первой точки? (1 - да, 0 - нет)");
            final int answer = readInt("Ваш выбор: ");

            if (answer == 1) {
                final int newX = readInt("  Новое x: ");
                final int newY = readInt("  Новое y: ");
                points[0].setX(newX);
                points[0].setY(newY);
                System.out.println("Изменённая точка: " + points[0]);
            }
        }
    }

    private static void demonstrateLines() {
        System.out.println("\n=== Работа с линиями ===");

        System.out.println("\n--- Создание первой линии ---");
        final Line line1 = createLineFromUserInput("первой");

        if (line1 == null) {
            return;
        }

        System.out.println("\n--- Создание второй линии ---");
        final Line line2 = createLineFromUserInput("второй");

        if (line2 == null) {
            return;
        }

        final Line line3 = new Line(line1.getStart(), line2.getEnd());

        System.out.println("\n--- Результаты ---");
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линия 3 (начало из линии 1, конец из линии 2): "
            + line3);
        System.out.println("Длина линии 1: " + line1.getLength());
        System.out.println("Длина линии 2: " + line2.getLength());
        System.out.println("Длина линии 3: " + line3.getLength());
    }

    private static Line createLineFromUserInput(final String lineName) {
        System.out.println("Способ создания " + lineName + " линии:");
        System.out.println("  1 - через две точки");
        System.out.println("  2 - через четыре координаты");

        final int method = readInt("Выберите способ (1 или 2): ");

        try {
            if (method == 1) {
                System.out.println("  Введите координаты начала:");
                final int x1 = readInt("    x1: ");
                final int y1 = readInt("    y1: ");
                final Point start = new Point(x1, y1);

                System.out.println("  Введите координаты конца:");
                final int x2 = readInt("    x2: ");
                final int y2 = readInt("    y2: ");
                final Point end = new Point(x2, y2);

                return new Line(start, end);

            } else if (method == 2) {
                System.out.println("  Введите координаты:");
                final int x1 = readInt("    x1: ");
                final int y1 = readInt("    y1: ");
                final int x2 = readInt("    x2: ");
                final int y2 = readInt("    y2: ");

                return new Line(x1, y1, x2, y2);

            } else {
                System.out.println("Неверный способ создания линии!");
                return null;
            }

        } catch (final IllegalArgumentException e) {
            System.out.println("Ошибка при создании линии: " + e.getMessage());
            return null;
        }
    }

    private static void demonstrateStudents() {
        System.out.println("\n=== Работа со студентами ===");

        final int studentCount = readInt("Сколько студентов создать? ");

        if (studentCount <= 0) {
            System.out.println("Количество студентов должно быть больше 0!");
            return;
        }

        final Student[] students = new Student[studentCount];

        for (int i = 0; i < studentCount; i++) {
            System.out.println("\n--- Студент " + (i + 1) + " ---");
            students[i] = createStudentFromUserInput();
        }

        System.out.println("\n=== Список студентов ===");
        for (int i = 0; i < studentCount; i++) {
            System.out.println(students[i]);
        }

        System.out.println("\n=== Демонстрация копирования оценок ===");

        if (studentCount > 0) {
            final int[] originalMarks = students[0].getMarks();
            final int[] copiedMarks = Student.copyMarks(originalMarks);

            System.out.println("Оригинальные оценки: "
                + arrayToString(originalMarks));
            System.out.println("Скопированные оценки: "
                + arrayToString(copiedMarks));

            if (copiedMarks.length > 0) {
                copiedMarks[0] = 999;
                System.out.println("После изменения копии:");
                System.out.println("  Оригинал: " + arrayToString(originalMarks));
                System.out.println("  Копия: " + arrayToString(copiedMarks));
                System.out.println("Оригинал не изменился-с!");
            }
        }
    }

    private static Student createStudentFromUserInput() {
        final String name = readString("  Введите имя студента: ");

        if (name == null || name.trim().isEmpty()) {
            System.out.println("  Имя не может быть пустым! Студент не создан.");
            return null;
        }

        final int markCount = readInt("  Сколько оценок у студента? ");

        if (markCount <= 0) {
            System.out.println("  Оценок должно быть больше 0!");
            return null;
        }

        final int[] marks = new int[markCount];

        for (int i = 0; i < markCount; i++) {
            marks[i] = readInt("    Оценка " + (i + 1) + " (2-5): ");

            while (marks[i] < 2 || marks[i] > 5) {
                System.out.println("  Оценка должна быть от 2 до 5!");
                marks[i] = readInt("    Оценка " + (i + 1) + " (2-5): ");
            }
        }

        return new Student(name, marks);
    }

    private static int readInt(final String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(SCANNER.nextLine());
            } catch (final NumberFormatException e) {
                System.out.println("  Ошибка! Введите целое число.");
            }
        }
    }

    private static String readString(final String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine();
    }

    private static String arrayToString(final int[] arr) {
        if (arr == null || arr.length == 0) {
            return "[]";
        }

        final StringBuilder sb = new StringBuilder("[");

        for (int i = 0; i < arr.length - 1; i++) {
            sb.append(arr[i]).append(", ");
        }

        sb.append(arr[arr.length - 1]).append("]");

        return sb.toString();
    }
}