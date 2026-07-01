import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel imageLabel;

    public RadioButtonDemo() {

        setTitle("Radio Button Demo");
        setSize(700,450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5,1));

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        leftPanel.add(bird);
        leftPanel.add(cat);
        leftPanel.add(dog);
        leftPanel.add(rabbit);
        leftPanel.add(pig);

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        JPanel imagePanel = new JPanel();
        imagePanel.add(imageLabel);

        add(leftPanel, BorderLayout.WEST);
        add(imagePanel, BorderLayout.CENTER);

        bird.setSelected(true);
        displayPet("Bird");

        setVisible(true);
    }

    public void displayPet(String pet){

        ImageIcon icon = null;

        switch(pet){

            case "Bird":
                icon = new ImageIcon("images/bird.png");
                break;

            case "Cat":
                icon = new ImageIcon("images/cat.png");
                break;

            case "Dog":
                icon = new ImageIcon("images/dog.png");
                break;

            case "Rabbit":
                icon = new ImageIcon("images/rabbit.png");
                break;

            case "Pig":
                icon = new ImageIcon("images/pig.png");
                break;
        }

        Image img = icon.getImage().getScaledInstance(300,250,Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(img));

        JOptionPane.showMessageDialog(this,
                "You selected: " + pet,
                "Pet Selected",
                JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==bird)
            displayPet("Bird");

        else if(e.getSource()==cat)
            displayPet("Cat");

        else if(e.getSource()==dog)
            displayPet("Dog");

        else if(e.getSource()==rabbit)
            displayPet("Rabbit");

        else if(e.getSource()==pig)
            displayPet("Pig");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new RadioButtonDemo());

    }

}
