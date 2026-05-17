import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class ManicureMaster {

    public static void main(String[] args) {
        // 1. Список первых клиентов
        List<String> firstClients = List.of("Anya", "Sveta", "Olya", "Alexandra", "Ruslana", "Olesya", "Vika");

        // 2. Создаём пустую очередь
        Queue<String> queue = new LinkedList<>();

        // 3. Заполняем очередь из списка firstClients
        queue.addAll(firstClients);

        // 4. Цикл разбора очереди
        while (!queue.isEmpty()) {
            String currentClient = queue.poll();
            System.out.println(currentClient + " сделал новый маникюр.");

            // С вероятностью 50% добавляем друга в конец очереди
            if (Math.random() < 0.5) {
                String friend = "a friend of " + currentClient;
                queue.add(friend);
            }
        }

        System.out.println("\nОчередь клиентов закончилась. Рабочий день окончен!");
    }
}