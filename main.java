import java.util.*;

interface Command { void execute(); void undo(); }

class Light {
    void on() { System.out.println("Свет включен"); }
    void off() { System.out.println("Свет выключен"); }
}

class Door {
    void open() { System.out.println("Дверь открыта"); }
    void close() { System.out.println("Дверь закрыта"); }
}

class Thermostat {
    void increase() { System.out.println("Температура увеличена"); }
    void decrease() { System.out.println("Температура уменьшена"); }
}

class TV {
    void on() { System.out.println("Телевизор включен"); }
    void off() { System.out.println("Телевизор выключен"); }
}

class LightOnCommand implements Command {
    private Light light;
    LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
    public void undo() { light.off(); }
}

class LightOffCommand implements Command {
    private Light light;
    LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
    public void undo() { light.on(); }
}

class DoorOpenCommand implements Command {
    private Door door;
    DoorOpenCommand(Door door) { this.door = door; }
    public void execute() { door.open(); }
    public void undo() { door.close(); }
}

class DoorCloseCommand implements Command {
    private Door door;
    DoorCloseCommand(Door door) { this.door = door; }
    public void execute() { door.close(); }
    public void undo() { door.open(); }
}

class TempUpCommand implements Command {
    private Thermostat thermostat;
    TempUpCommand(Thermostat t) { this.thermostat = t; }
    public void execute() { thermostat.increase(); }
    public void undo() { thermostat.decrease(); }
}

class TempDownCommand implements Command {
    private Thermostat thermostat;
    TempDownCommand(Thermostat t) { this.thermostat = t; }
    public void execute() { thermostat.decrease(); }
    public void undo() { thermostat.increase(); }
}

class TVOnCommand implements Command {
    private TV tv;
    TVOnCommand(TV tv) { this.tv = tv; }
    public void execute() { tv.on(); }
    public void undo() { tv.off(); }
}

class TVOffCommand implements Command {
    private TV tv;
    TVOffCommand(TV tv) { this.tv = tv; }
    public void execute() { tv.off(); }
    public void undo() { tv.on(); }
}

class Invoker {
    private Stack<Command> history = new Stack<>();
    void execute(Command c) {
        c.execute();
        history.push(c);
    }
    void undo() {
        if (!history.isEmpty()) history.pop().undo();
        else System.out.println("Нет команд для отмены");
    }
}

abstract class Beverage {
    final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) addCondiments();
    }
    void boilWater() { System.out.println("Кипятим воду"); }
    abstract void brew();
    void pourInCup() { System.out.println("Наливаем в чашку"); }
    abstract void addCondiments();
    boolean customerWantsCondiments() { return true; }
}

class Tea extends Beverage {
    void brew() { System.out.println("Завариваем чай"); }
    void addCondiments() { System.out.println("Добавляем лимон"); }
}

class Coffee extends Beverage {
    void brew() { System.out.println("Завариваем кофе"); }
    void addCondiments() { System.out.println("Добавляем сахар и молоко"); }
    boolean customerWantsCondiments() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Хотите добавить сахар и молоко (y/n)? ");
        String answer = sc.nextLine();
        return answer.toLowerCase().startsWith("y");
    }
}

interface Mediator {
    void sendMessage(String msg, User user);
    void addUser(User user);
}

class ChatRoom implements Mediator {
    private List<User> users = new ArrayList<>();
    public void addUser(User user) {
        users.add(user);
        System.out.println(user.getName() + " присоединился к чату");
    }
    public void sendMessage(String msg, User sender) {
        for (User u : users) {
            if (u != sender) u.receive(msg, sender);
        }
    }
}

abstract class User {
    protected Mediator mediator;
    protected String name;
    public User(Mediator med, String name) { this.mediator = med; this.name = name; }
    public String getName() { return name; }
    abstract void send(String msg);
    abstract void receive(String msg, User sender);
}

class ChatUser extends User {
    public ChatUser(Mediator med, String name) { super(med, name); }
    void send(String msg) {
        System.out.println(name + " отправляет: " + msg);
        mediator.sendMessage(msg, this);
    }
    void receive(String msg, User sender) {
        System.out.println(name + " получает от " + sender.getName() + ": " + msg);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Паттерн Команда");
        Invoker invoker = new Invoker();
        Light light = new Light();
        Door door = new Door();
        Thermostat t = new Thermostat();
        TV tv = new TV();
        invoker.execute(new LightOnCommand(light));
        invoker.execute(new DoorOpenCommand(door));
        invoker.execute(new TempUpCommand(t));
        invoker.execute(new TVOnCommand(tv));
        invoker.undo();
        invoker.undo();

        System.out.println("Паттерн Шаблонный метод");
        Beverage tea = new Tea();
        tea.prepareRecipe();
        Beverage coffee = new Coffee();
        coffee.prepareRecipe();

        System.out.println("Паттерн Посредник");
        ChatRoom chat = new ChatRoom();
        User u1 = new ChatUser(chat, "Алиса");
        User u2 = new ChatUser(chat, "Боб");
        User u3 = new ChatUser(chat, "Катя");
        chat.addUser(u1);
        chat.addUser(u2);
        chat.addUser(u3);
        u1.send("Привет всем!");
        u2.send("Привет, Алиса!");
    }
}
