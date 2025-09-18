import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class FitnessTrackerApp {
    private JFrame frame;
    private JPanel cardPanel;
    private CardLayout cardLayout;
    
    // Data models
    private int dailySteps = 7892;
    private int caloriesBurned = 1850;
    private int caloriesConsumed = 1200;
    private int exerciseMinutes = 45;
    private List<String> exerciseLog = new ArrayList<>();
    private List<String> foodLog = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new FitnessTrackerApp().initialize();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private void initialize() {
        // Initialize with some sample data
        exerciseLog.add("30 min Running (High Intensity)");
        exerciseLog.add("45 min Weight Training (Medium Intensity)");
        exerciseLog.add("20 min Yoga (Low Intensity)");
        
        foodLog.add("Breakfast: Oatmeal - 300 cal");
        foodLog.add("Lunch: Salad - 450 cal");
        foodLog.add("Dinner: Chicken & Rice - 450 cal");

        // Create main frame
        frame = new JFrame("Fitness Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 650);
        frame.setMinimumSize(new Dimension(800, 600));
        
        // Create card layout for views
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create views
        cardPanel.add(createDashboardView(), "dashboard");
        cardPanel.add(createStepsView(), "steps");
        cardPanel.add(createCaloriesView(), "calories");
        cardPanel.add(createExerciseView(), "exercise");

        // Create navigation panel
        JPanel navPanel = new JPanel(new GridLayout(5, 1, 0, 10));
        navPanel.setPreferredSize(new Dimension(180, 600));
        navPanel.setBackground(new Color(44, 62, 80));
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // App title
        JLabel title = new JLabel("Fitness Tracker");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        navPanel.add(title);

        // Navigation buttons
        addNavButton(navPanel, "Dashboard", "dashboard", "⚡");
        addNavButton(navPanel, "Step Counter", "steps", "👟");
        addNavButton(navPanel, "Calories", "calories", "🍎");
        addNavButton(navPanel, "Exercise Log", "exercise", "💪");

        // Add components to frame
        frame.add(navPanel, BorderLayout.WEST);
        frame.add(cardPanel, BorderLayout.CENTER);
        
        // Center and show frame
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addNavButton(JPanel panel, String text, String cardName, String emoji) {
        JButton button = new JButton("<html><center>" + emoji + "<br>" + text + "</center></html>");
        button.setBackground(new Color(52, 73, 94));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));
        button.setFocusPainted(false);
        button.addActionListener(e -> cardLayout.show(cardPanel, cardName));
        panel.add(button);
    }

    private JPanel createDashboardView() {
        JPanel panel = new JPanel(new BorderLayout(10, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Header
        JLabel header = new JLabel("Your Fitness Summary");
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(header, BorderLayout.NORTH);

        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        statsPanel.add(createStatBox(String.format("%,d", dailySteps), "Steps Today", Color.decode("#3498db")));
        statsPanel.add(createStatBox(String.format("%,d", caloriesBurned), "Calories Burned", Color.decode("#e74c3c")));
        statsPanel.add(createStatBox(exerciseMinutes + " min", "Exercise Today", Color.decode("#2ecc71")));
        statsPanel.add(createStatBox("78%", "Daily Goal", Color.decode("#f39c12")));

        panel.add(statsPanel, BorderLayout.CENTER);

        // Weekly activity chart (simplified)
        JPanel chartPanel = new JPanel(new BorderLayout());
        chartPanel.setBorder(BorderFactory.createTitledBorder("Weekly Activity"));
        
        // Simple bar chart simulation
        JPanel barChart = new JPanel(new GridLayout(1, 7, 5, 0));
        int[] weeklySteps = {6500, 7200, 8900, 5400, 7800, 9200, 6800};
        for (int steps : weeklySteps) {
            JPanel bar = new JPanel(new BorderLayout());
            int height = (int)((steps / 10000.0) * 150);
            JLabel barLabel = new JLabel();
            barLabel.setOpaque(true);
            barLabel.setBackground(Color.decode("#3498db"));
            barLabel.setPreferredSize(new Dimension(40, height));
            
            JLabel stepLabel = new JLabel(String.format("%,d", steps), SwingConstants.CENTER);
            stepLabel.setFont(new Font("Arial", Font.PLAIN, 10));
            
            bar.add(barLabel, BorderLayout.SOUTH);
            bar.add(stepLabel, BorderLayout.NORTH);
            barChart.add(bar);
        }
        
        chartPanel.add(barChart, BorderLayout.CENTER);
        panel.add(chartPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStatBox(String value, String label, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(color);
        panel.add(valueLabel, BorderLayout.CENTER);

        JLabel descLabel = new JLabel(label, SwingConstants.CENTER);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        descLabel.setForeground(Color.GRAY);
        panel.add(descLabel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStepsView() {
        JPanel panel = new JPanel(new BorderLayout(10, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JLabel header = new JLabel("Step Counter");
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(header, BorderLayout.NORTH);

        // Current steps
        JPanel currentPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        currentPanel.add(new JLabel("Today's Steps:"));
        
        JTextField stepsField = new JTextField(String.format("%,d", dailySteps), 10);
        stepsField.setEditable(false);
        stepsField.setFont(new Font("Arial", Font.BOLD, 18));
        stepsField.setHorizontalAlignment(JTextField.CENTER);
        currentPanel.add(stepsField);

        panel.add(currentPanel, BorderLayout.CENTER);

        // Manual entry
        JPanel manualPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        manualPanel.setBorder(BorderFactory.createTitledBorder("Add Steps Manually"));
        
        JTextField manualSteps = new JTextField(10);
        JButton addBtn = new JButton("Add Steps");
        addBtn.setBackground(new Color(46, 204, 113));
        addBtn.setForeground(Color.WHITE);
        addBtn.addActionListener(e -> {
            try {
                int stepsToAdd = Integer.parseInt(manualSteps.getText());
                dailySteps += stepsToAdd;
                stepsField.setText(String.format("%,d", dailySteps));
                manualSteps.setText("");
                JOptionPane.showMessageDialog(frame, stepsToAdd + " steps added!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        manualPanel.add(new JLabel("Steps to add:"));
        manualPanel.add(manualSteps);
        manualPanel.add(addBtn);
        panel.add(manualPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createCaloriesView() {
        JPanel panel = new JPanel(new BorderLayout(10, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JLabel header = new JLabel("Calorie Tracker");
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(header, BorderLayout.NORTH);

        // Stats panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        statsPanel.add(createStatBox(String.format("%,d", caloriesBurned), "Calories Burned", Color.decode("#e74c3c")));
        statsPanel.add(createStatBox(String.format("%,d", caloriesConsumed), "Calories Consumed", Color.decode("#3498db")));
        statsPanel.add(createStatBox(String.format("%,d", (caloriesBurned - caloriesConsumed)), "Net Calories", 
            (caloriesBurned - caloriesConsumed) >= 0 ? Color.decode("#2ecc71") : Color.decode("#e74c3c")));
        panel.add(statsPanel, BorderLayout.NORTH);

        // Food log
        JPanel foodPanel = new JPanel(new BorderLayout());
        foodPanel.setBorder(BorderFactory.createTitledBorder("Food Log"));
        
        DefaultListModel<String> foodListModel = new DefaultListModel<>();
        for (String item : foodLog) {
            foodListModel.addElement(item);
        }
        
        JList<String> foodList = new JList<>(foodListModel);
        foodList.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane foodScroll = new JScrollPane(foodList);
        foodPanel.add(foodScroll, BorderLayout.CENTER);
        
        // Add food entry
        JPanel addFoodPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JTextField foodField = new JTextField(15);
        foodField.setToolTipText("Food item");
        JTextField calField = new JTextField(5);
        calField.setToolTipText("Calories");
        JButton addFoodBtn = new JButton("Add Food");
        addFoodBtn.setBackground(new Color(46, 204, 113));
        addFoodBtn.setForeground(Color.WHITE);
        addFoodBtn.addActionListener(e -> {
            try {
                String food = foodField.getText().trim();
                int calories = Integer.parseInt(calField.getText());
                if (food.isEmpty()) {
                    throw new IllegalArgumentException();
                }
                String entry = food + " - " + calories + " cal";
                foodLog.add(entry);
                foodListModel.addElement(entry);
                caloriesConsumed += calories;
                foodField.setText("");
                calField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid food and calories", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        addFoodPanel.add(new JLabel("Food:"));
        addFoodPanel.add(foodField);
        addFoodPanel.add(new JLabel("Calories:"));
        addFoodPanel.add(calField);
        addFoodPanel.add(addFoodBtn);
        foodPanel.add(addFoodPanel, BorderLayout.SOUTH);
        
        panel.add(foodPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createExerciseView() {
        JPanel panel = new JPanel(new BorderLayout(10, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JLabel header = new JLabel("Exercise Log");
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(header, BorderLayout.NORTH);

        // Exercise form
        JPanel formPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Log New Exercise"));
        
        String[] exercises = {"Running", "Walking", "Cycling", "Swimming", "Weight Training", "Yoga", "Other"};
        JComboBox<String> exerciseType = new JComboBox<>(exercises);
        
        String[] intensities = {"Low", "Medium", "High"};
        JComboBox<String> intensity = new JComboBox<>(intensities);
        
        JPanel durationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JTextField durationField = new JTextField(5);
        durationPanel.add(new JLabel("Duration (minutes):"));
        durationPanel.add(durationField);
        
        JButton logBtn = new JButton("Log Exercise");
        logBtn.setBackground(new Color(46, 204, 113));
        logBtn.setForeground(Color.WHITE);
        logBtn.addActionListener(e -> {
            try {
                String type = (String) exerciseType.getSelectedItem();
                String intensityLevel = (String) intensity.getSelectedItem();
                int duration = Integer.parseInt(durationField.getText());
                
                String entry = duration + " min " + type + " (" + intensityLevel + " Intensity)";
                exerciseLog.add(entry);
                exerciseMinutes += duration;
                caloriesBurned += (duration * 5); // Simple calculation: ~5 cal/min
                
                durationField.setText("");
                JOptionPane.showMessageDialog(frame, "Exercise logged: " + entry);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid duration", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        formPanel.add(new JLabel("Exercise Type:"));
        formPanel.add(exerciseType);
        formPanel.add(durationPanel);
        formPanel.add(new JLabel("Intensity:"));
        formPanel.add(intensity);
        formPanel.add(logBtn);
        
        panel.add(formPanel, BorderLayout.NORTH);

        // Recent exercises
        JPanel recentPanel = new JPanel(new BorderLayout());
        recentPanel.setBorder(BorderFactory.createTitledBorder("Recent Exercises"));
        
        DefaultListModel<String> exerciseListModel = new DefaultListModel<>();
        for (String exercise : exerciseLog) {
            exerciseListModel.addElement(exercise);
        }
        
        JList<String> exerciseList = new JList<>(exerciseListModel);
        exerciseList.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane exerciseScroll = new JScrollPane(exerciseList);
        recentPanel.add(exerciseScroll, BorderLayout.CENTER);
        
        panel.add(recentPanel, BorderLayout.CENTER);

        return panel;
    }
}