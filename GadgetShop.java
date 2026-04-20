import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GadgetShop extends JFrame implements ActionListener
{
    private ArrayList<Gadget> gadgets = new ArrayList<>();

    // Text fields
    private JTextField modelField, priceField, weightField, sizeField;
    private JTextField creditField, memoryField, phoneField, durationField;
    private JTextField downloadField, displayField;

    // Display area
    private JTextArea output;

    // Buttons
    private JButton addMobileBtn, addMP3Btn, clearBtn, displayAllBtn;
    private JButton callBtn, downloadBtn;

    public GadgetShop()
    {
        super("Gadget Shop");

        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.YELLOW);

        // ---------- TOP BUTTON PANEL ----------
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.YELLOW);
        topPanel.setLayout(new GridLayout(1, 6));

        addMobileBtn = new JButton("Add Mobile");
        addMP3Btn = new JButton("Add MP3");
        clearBtn = new JButton("Clear");
        displayAllBtn = new JButton("Display All");
        callBtn = new JButton("Make Call");
        downloadBtn = new JButton("Download Music");

        JButton[] buttons = { addMobileBtn, addMP3Btn, clearBtn, displayAllBtn, callBtn, downloadBtn };
        for (JButton b : buttons)
        {
            b.setBackground(Color.BLACK);
            b.setForeground(Color.YELLOW);
            b.addActionListener(this);
            topPanel.add(b);
        }

        add(topPanel, BorderLayout.NORTH);

        // ---------- MIDDLE DISPLAY ----------
        output = new JTextArea();
        output.setEditable(false);
        output.setBackground(Color.BLACK);
        output.setForeground(Color.YELLOW);
        add(new JScrollPane(output), BorderLayout.CENTER);

        // ---------- BOTTOM INPUT PANEL ----------
        JPanel bottom = new JPanel();
        bottom.setBackground(Color.YELLOW);
        bottom.setLayout(new GridLayout(10, 2));

        bottom.add(new JLabel("Model:")); modelField = new JTextField(); bottom.add(modelField);
        bottom.add(new JLabel("Price:")); priceField = new JTextField(); bottom.add(priceField);
        bottom.add(new JLabel("Weight:")); weightField = new JTextField(); bottom.add(weightField);
        bottom.add(new JLabel("Size:")); sizeField = new JTextField(); bottom.add(sizeField);
        bottom.add(new JLabel("Credit:")); creditField = new JTextField(); bottom.add(creditField);
        bottom.add(new JLabel("Memory:")); memoryField = new JTextField(); bottom.add(memoryField);
        bottom.add(new JLabel("Phone Number:")); phoneField = new JTextField(); bottom.add(phoneField);
        bottom.add(new JLabel("Duration:")); durationField = new JTextField(); bottom.add(durationField);
        bottom.add(new JLabel("Download Size:")); downloadField = new JTextField(); bottom.add(downloadField);
        bottom.add(new JLabel("Display Number:")); displayField = new JTextField(); bottom.add(displayField);

        add(bottom, BorderLayout.SOUTH);

        setSize(700, 600);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    // ---------- INPUT METHODS (RENAMED TO AVOID COLLISIONS) ----------
    private String getModelInput() { return modelField.getText(); }
    private String getSizeInput() { return sizeField.getText(); }
    private String getPhoneInput() { return phoneField.getText(); }

    private double getPriceInput() { return Double.parseDouble(priceField.getText()); }
    private int getWeightInput() { return Integer.parseInt(weightField.getText()); }
    private int getCreditInput() { return Integer.parseInt(creditField.getText()); }
    private int getMemoryInput() { return Integer.parseInt(memoryField.getText()); }
    private int getDurationInput() { return Integer.parseInt(durationField.getText()); }
    private int getDownloadInput() { return Integer.parseInt(downloadField.getText()); }

    private int getDisplayNumber()
    {
        try
        {
            int num = Integer.parseInt(displayField.getText());
            if (num >= 0 && num < gadgets.size())
                return num;
            else
                JOptionPane.showMessageDialog(this, "Display number out of range.");
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(this, "Display number must be an integer.");
        }
        return -1;
    }

    // ---------- BUTTON HANDLING ----------
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == addMobileBtn)
        {
            gadgets.add(new Mobile(
                getModelInput(),
                getPriceInput(),
                getWeightInput(),
                getSizeInput(),
                getCreditInput()
            ));
            output.append("Mobile added.\n");
        }
        else if (e.getSource() == addMP3Btn)
        {
            gadgets.add(new MP3(
                getModelInput(),
                getPriceInput(),
                getWeightInput(),
                getSizeInput(),
                getMemoryInput()
            ));
            output.append("MP3 added.\n");
        }
        else if (e.getSource() == clearBtn)
        {
            modelField.setText("");
            priceField.setText("");
            weightField.setText("");
            sizeField.setText("");
            creditField.setText("");
            memoryField.setText("");
            phoneField.setText("");
            durationField.setText("");
            downloadField.setText("");
            displayField.setText("");
        }
        else if (e.getSource() == displayAllBtn)
        {
            output.setText("");
            for (int i = 0; i < gadgets.size(); i++)
            {
                output.append("Gadget #" + i + "\n");
                gadgets.get(i).display();
            }
        }
        else if (e.getSource() == callBtn)
        {
            int index = getDisplayNumber();
            if (index != -1 && gadgets.get(index) instanceof Mobile)
            {
                Mobile m = (Mobile) gadgets.get(index);
                m.makeCall(getPhoneInput(), getDurationInput());
            }
        }
        else if (e.getSource() == downloadBtn)
        {
            int index = getDisplayNumber();
            if (index != -1 && gadgets.get(index) instanceof MP3)
            {
                MP3 m = (MP3) gadgets.get(index);
                m.downloadMusic(getDownloadInput());
            }
        }
    }

    public static void main(String[] args)
    {
        new GadgetShop();
    }
}
