interface Button {
    void click();
}

class WindowsButton implements Button {
    public void click() {
        System.out.println("Windows Button clicked.");
    }
}

class MacOSButton implements Button {
    public void click() {
        System.out.println("MacOS Button clicked.");
    }
}

class LinuxButton implements Button {
    public void click() {
        System.out.println("Linux Button clicked.");
    }
}

interface VideoPlayer {
    void play();
}

class WindowsVideoPlayer implements VideoPlayer {
    public void play() {
        System.out.println("Playing video on Windows player.");
    }
}

class MacOSVideoPlayer implements VideoPlayer {
    public void play() {
        System.out.println("Playing video on MacOS player.");
    }
}

class LinuxVideoPlayer implements VideoPlayer {
    public void play() {
        System.out.println("Playing video on Linux player.");
    }
}

interface NavBar {
    void display();
}

class WindowsNavBar implements NavBar {
    public void display() {
        System.out.println("Displaying Windows navigation bar.");
    }
}

class MacOSNavBar implements NavBar {
    public void display() {
        System.out.println("Displaying MacOS navigation bar.");
    }
}

class LinuxNavBar implements NavBar {
    public void display() {
        System.out.println("Displaying Linux navigation bar.");
    }
}

interface GUIFactory {
    Button createButton();
    VideoPlayer createVideoPlayer();
    NavBar createNavBar();
}

class WindowsFactory implements GUIFactory {
    public Button createButton() {
        return new WindowsButton();
    }
    public VideoPlayer createVideoPlayer() {
        return new WindowsVideoPlayer();
    }
    public NavBar createNavBar() {
        return new WindowsNavBar();
    }
}

class MacOSFactory implements GUIFactory {
    public Button createButton() {
        return new MacOSButton();
    }
    public VideoPlayer createVideoPlayer() {
        return new MacOSVideoPlayer();
    }
    public NavBar createNavBar() {
        return new MacOSNavBar();
    }
}

class LinuxFactory implements GUIFactory {
    public Button createButton() {
        return new LinuxButton();
    }
    public VideoPlayer createVideoPlayer() {
        return new LinuxVideoPlayer();
    }
    public NavBar createNavBar() {
        return new LinuxNavBar();
    }
}

class StreamingApp {
    private Button button;
    private VideoPlayer videoPlayer;
    private NavBar navBar;

    public StreamingApp(GUIFactory factory) {
        button = factory.createButton();
        videoPlayer = factory.createVideoPlayer();
        navBar = factory.createNavBar();
    }

    public void render() {
        navBar.display();
        videoPlayer.play();
        button.click();
    }
}

public class Main {
    public static void main(String[] args) {
        String currentOS = "Windows";
        GUIFactory factory;
        StreamingApp app;

        if (currentOS.equals("Windows")) {
            factory = new WindowsFactory();
        } else if (currentOS.equals("MacOS")) {
            factory = new MacOSFactory();
        } else {
            factory = new LinuxFactory();
        }

        app = new StreamingApp(factory);
        app.render();

        System.out.println("--- User switches device to Linux ---");

        currentOS = "Linux";

        if (currentOS.equals("Windows")) {
            factory = new WindowsFactory();
        } else if (currentOS.equals("MacOS")) {
            factory = new MacOSFactory();
        } else {
            factory = new LinuxFactory();
        }

        app = new StreamingApp(factory);
        app.render();
    }
}