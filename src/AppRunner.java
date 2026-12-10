import enums.ActionLetter;
import model.*;
import util.UniversalArray;
import util.UniversalArrayImpl;

import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();
    private final PaymentAcceptor paymentAcceptor;
    private static boolean isExit = false;

    private AppRunner() {
        products.addAll(new Product[]{
                new Water(ActionLetter.B, 20),
                new CocaCola(ActionLetter.C, 50),
                new Soda(ActionLetter.D, 30),
                new Snickers(ActionLetter.E, 80),
                new Mars(ActionLetter.F, 80),
                new Pistachios(ActionLetter.G, 130)
        });
        paymentAcceptor = selectPaymentMethod();
    }

    public static void run() {
        AppRunner app = new AppRunner();
        while (!isExit) {
            app.startSimulation();
        }
    }

    private PaymentAcceptor selectPaymentMethod() {
        while (true) {
            try {
                print("Выберите способ оплаты:");
                print(" 1 - Монетоприемник (Баланс: 50)");
                print(" 2 - Купюроприемник (Баланс: 200)");
                String input = new Scanner(System.in).nextLine();
                if (input == null) {
                    continue;
                }
                String choice = input.trim();
                if (choice.equals("1")) {
                    return new CoinAcceptor(50);
                } else if (choice.equals("2")) {
                    return new CashAcceptor(200);
                } else {
                    print("Неверный выбор. Пожалуйста, введите 1 или 2.");
                }
            } catch (Exception e) {
                print("Ошибка ввода. Попробуйте еще раз.");
            }
        }
    }

    private void startSimulation() {
        print("В автомате доступны:");
        showProducts(products);

        print("Текущий баланс: " + paymentAcceptor.getAmount());

        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        allowProducts.addAll(getAllowedProducts().toArray());
        chooseAction(allowProducts);
    }

    private UniversalArray<Product> getAllowedProducts() {
        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        for (int i = 0; i < products.size(); i++) {
            if (paymentAcceptor.getAmount() >= products.get(i).getPrice()) {
                allowProducts.add(products.get(i));
            }
        }
        return allowProducts;
    }

    private void chooseAction(UniversalArray<Product> products) {
        showActions(products);
        print(" h - Выйти");
        String actionInput = fromConsole();
        if (actionInput == null || actionInput.trim().isEmpty()) {
            chooseAction(products);
            return;
        }
        String action = actionInput.trim().substring(0, 1);
        try {
            boolean processed = false;
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getActionLetter().equals(ActionLetter.valueOf(action.toUpperCase()))) {
                    paymentAcceptor.setAmount(paymentAcceptor.getAmount() - products.get(i).getPrice());
                    print("Вы купили " + products.get(i).getName());
                    processed = true;
                    break;
                }
            }
            if (!processed) {
                if ("h".equalsIgnoreCase(action)) {
                    isExit = true;
                } else {
                    print("Недопустимая буква. Попробуйте еще раз.");
                    chooseAction(products);
                }
            }
        } catch (Exception e) {
            print("Недопустимая буква. Попробуйте еще раз.");
            chooseAction(products);
        }
    }

    private void showActions(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(String.format(" %s - %s", products.get(i).getActionLetter().getValue(), products.get(i).getName()));
        }
    }

    private String fromConsole() {
        while (true) {
            try {
                Scanner scanner = new Scanner(System.in);
                String line = scanner.nextLine();
                if (line != null) {
                    return line;
                }
            } catch (Exception e) {
                print("Ошибка ввода. Повторите попытку.");
            }
        }
    }

    private void showProducts(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(products.get(i).toString());
        }
    }

    private void print(String msg) {
        System.out.println(msg);
    }
}
