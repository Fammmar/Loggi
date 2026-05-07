import java.io.*;
import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;

public class FileIOExample {
    private static final Logger logger = Logger.getLogger(FileIOExample.class.getName());

    public static void main(String[] args) {
        logger.info("Программа запущена");

        try {
            File inputFile = new File("input.txt");

            if (!inputFile.exists()) {
                logger.warning("Файл input.txt не найден в текущей директории!");
                return;
            }

            logger.debug("Открываем файл input.txt для чтения");
            Scanner scanner = new Scanner(inputFile);
            if (scanner.hasNextInt()) {
                int num1 = scanner.nextInt();
                logger.debug("Прочитано первое число: " + num1);

                if (scanner.hasNextInt()) {
                    int num2 = scanner.nextInt();
                    logger.debug("Прочитано второе число: " + num2);
                    scanner.close();

                    int sum = num1 + num2;
                    logger.info("Вычислена сумма: " + sum);

                    logger.debug("Открываем файл output.txt для записи");
                    try (FileWriter fileWriter = new FileWriter("output.txt");
                         BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {
                        bufferedWriter.write("Сумма чисел: " + sum);
                    }
                    logger.info("Результат успешно записан в output.txt");
                } else {
                    logger.severe("Ошибка: в файле input.txt недостаточно чисел (требуется 2 числа)");
                    scanner.close();
                    return;
                }
            } else {
                logger.severe("Ошибка: файл input.txt пуст или не содержит чисел");
                scanner.close();
                return;
            }
        } catch (FileNotFoundException e) {
            logger.log(Level.SEVERE, "Файл не найден", e);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Ошибка ввода‑вывода", e);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Неизвестная ошибка", e);
        }

        logger.info("Завершение работы программы");
    }
}