import java.awt.*;

public class MyFrame extends Frame{
    MyFrame(){
        setLayout(new FlowLayout());
        add(new Button("Click me"));
        add(new Label("Hello AWT !"));

        setSize(300,200);
        setVisible(true);

    }

    public static void main(String[] args){
        new MyFrame();

    }
}