import java.util.Random;
import java.util.Scanner;

//    Написать консольную игру “угадай число”. Рандомно генерируем число от 0 до 10.
//    Пользователю дается 3 попытки угадать его. При каждой попытке компьютер должен сообщить,
//    больше или меньше загаданное число.
//    После победы /проигрыша выводится запрос:
//    “Повторить игру еще раз? 1 - да/0 - нет” (1 - повторить, 0 - нет)

public class Main {
    public static void main(String[] args) {
        createGame();
    }

    private static void createGame() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int randomNumber = random.nextInt(11);
        int number;
        System.out.println("\nМы загадали число. Ваша цель его отгадать. У вас будет три попытки, удачи =)");
        byte yesOrNo = 1;
        byte count = 0;
        while (yesOrNo == 1) {
            System.out.print("Введите число: ");
            number = scanner.nextInt();
            count++;
            if (number == randomNumber) {
                System.out.println("Вы выйграли!\nПовторить игру еще раз? 1 - да/0 - нет");
                yesOrNo = scanner.nextByte();
                randomNumber = random.nextInt(11);
                count = 0;
                if (yesOrNo == 1) {
                    System.out.println("Мы загадали число. Ваша цель его отгадать. У вас будет три попытки, удачи =)");
                } else if (yesOrNo == 0) {
                    System.out.println("Game Over");
                }
            }
            else if (count == 3) {
                System.out.println("Вы проиграли =(\nПовторить игру еще раз? 1 - да/0 - нет");
                yesOrNo = scanner.nextByte();
                randomNumber = random.nextInt(11);
                count = 0;
                if (yesOrNo == 1) {
                    System.out.println("Мы загадали число. Ваша цель его отгадать. У вас будет три попытки, удачи =)");
                } else if (yesOrNo == 0) {
                    System.out.println("Game Over");
                }
            }
            else if (randomNumber > number) {
                System.out.println("Загаданное число больше, попробуйте еще раз =)");
            }
            else {
                System.out.println("Загаданное число меньше, попробуйте еще раз =)");

            }
        }
    }
}

