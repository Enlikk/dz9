public class Main {


    //  ПАТТЕРН ФАСАД


    static class TV {
        void on() { System.out.println("TV ON"); }
        void off() { System.out.println("TV OFF"); }
        void setChannel(int ch) { System.out.println("TV channel: " + ch); }
    }

    static class AudioSystem {
        void on() { System.out.println("Audio ON"); }
        void off() { System.out.println("Audio OFF"); }
        void setVolume(int v) { System.out.println("Volume: " + v); }
    }

    static class DVDPlayer {
        void play() { System.out.println("DVD PLAY"); }
        void pause() { System.out.println("DVD PAUSE"); }
        void stop() { System.out.println("DVD STOP"); }
    }

    static class GameConsole {
        void on() { System.out.println("Console ON"); }
        void playGame() { System.out.println("Game START"); }
    }

    // ФАСАД
    static class HomeTheaterFacade {
        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        void watchMovie() {
            System.out.println("\n🎬 Watch Movie:");
            tv.on();
            audio.on();
            audio.setVolume(10);
            dvd.play();
        }

        void playGame() {
            System.out.println("\n🎮 Play Game:");
            tv.on();
            console.on();
            console.playGame();
        }

        void listenMusic() {
            System.out.println("\n🎵 Listen Music:");
            tv.on();
            audio.on();
            audio.setVolume(7);
        }

        void setVolume(int v) {
            audio.setVolume(v);
        }

        void offAll() {
            System.out.println("\n🔴 Turn OFF all:");
            dvd.stop();
            audio.off();
            tv.off();
        }
    }


    // ПАТТЕРН КОМПОНОВЩИК


    interface FileSystemComponent {
        void display(String indent);
        int getSize();
    }

    // 👉 ФАЙЛ
    static class File implements FileSystemComponent {
        String name;
        int size;

        File(String name, int size) {
            this.name = name;
            this.size = size;
        }

        public void display(String indent) {
            System.out.println(indent + "File: " + name + " (" + size + ")");
        }

        public int getSize() {
            return size;
        }
    }

    // ПАПКА
    static class Directory implements FileSystemComponent {
        String name;
        java.util.List<FileSystemComponent> list = new java.util.ArrayList<>();

        Directory(String name) {
            this.name = name;
        }

        void add(FileSystemComponent c) {
            if (!list.contains(c)) list.add(c);
        }

        void remove(FileSystemComponent c) {
            list.remove(c);
        }

        public void display(String indent) {
            System.out.println(indent + "Folder: " + name);
            for (FileSystemComponent c : list) {
                c.display(indent + "  ");
            }
        }

        public int getSize() {
            int total = 0;
            for (FileSystemComponent c : list) {
                total += c.getSize();
            }
            return total;
        }
    }


    //  CLIENT CODE


    public static void main(String[] args) {

        // ===== ФАСАД =====
        HomeTheaterFacade home = new HomeTheaterFacade();

        home.watchMovie();
        home.playGame();
        home.listenMusic();
        home.setVolume(5);
        home.offAll();


        //  КОМПОНОВЩИК
        System.out.println("\n📁 FILE SYSTEM:");

        Directory root = new Directory("Root");

        File file1 = new File("file1.txt", 100);
        File file2 = new File("file2.txt", 200);

        Directory folder1 = new Directory("Folder1");
        Directory folder2 = new Directory("Folder2");

        folder1.add(file1);
        folder2.add(file2);

        root.add(folder1);
        root.add(folder2);

        root.display("");
        System.out.println("Total size: " + root.getSize());
    }
}