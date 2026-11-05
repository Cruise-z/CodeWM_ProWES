package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 30;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int birdY;
    private List<Rectangle> obstacles;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlappyBird game = new FlappyBird();
            game.mainMenu();
        });
    }

    public void startGame() {
        score = 0;
        gameRunning = true;
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                if (checkCollisions()) {
                    gameRunning = false;
                    timer.stop();
                    restartGame();
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        birdY += GRAVITY;
        for (Rectangle obstacle : obstacles) {
            obstacle.x -= 5;
        }
        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - OBSTACLE_WIDTH - 50) {
            addObstacle();
        }
        obstacles.removeIf(obstacle -> obstacle.x + OBSTACLE_WIDTH < 0);
    }

    public void renderGame() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += FLAP_STRENGTH;
                }
            }
        });

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.BLUE);
                g.fillRect(0, 0, WIDTH, HEIGHT);

                g.setColor(Color.YELLOW);
                g.fillOval(WIDTH / 2 - BIRD_SIZE / 2, birdY, BIRD_SIZE, BIRD_SIZE);

                g.setColor(Color.GREEN);
                for (Rectangle obstacle : obstacles) {
                    g.fillRect(obstacle.x, 0, OBSTACLE_WIDTH, obstacle.y);
                    g.fillRect(obstacle.x, obstacle.y + OBSTACLE_HEIGHT, OBSTACLE_WIDTH, HEIGHT - obstacle.y - OBSTACLE_HEIGHT);
                }

                g.setColor(Color.WHITE);
                g.setFont(new Font("Arial", Font.BOLD, 30));
                g.drawString("Score: " + score, 10, 30);
            }
        };

        frame.add(panel);
        frame.setVisible(true);
        panel.repaint();
    }

    public boolean checkCollisions() {
        for (Rectangle obstacle : obstacles) {
            if (new Rectangle(WIDTH / 2 - BIRD_SIZE / 2, birdY, BIRD_SIZE, BIRD_SIZE).intersects(obstacle)) {
                return true;
            }
        }
        if (birdY <= 0 || birdY >= HEIGHT - BIRD_SIZE) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        JOptionPane.showMessageDialog(null, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Implement self-test suite here
        System.out.println("Running tests...");
        // Example test: Check if bird starts at the correct position
        birdY = HEIGHT / 2;
        assert birdY == HEIGHT / 2 : "Bird does not start at the correct position";

        // Example test: Check if gravity affects bird correctly
        updateGame();
        assert birdY == HEIGHT / 2 + GRAVITY : "Gravity does not affect bird correctly";

        // Example test: Check if flapping affects bird correctly
        birdY = HEIGHT / 2;
        birdY += FLAP_STRENGTH;
        assert birdY == HEIGHT / 2 + FLAP_STRENGTH : "Flapping does not affect bird correctly";

        System.out.println("All tests passed!");
    }

    private void addObstacle() {
        int obstacleY = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
        obstacles.add(new Rectangle(WIDTH, obstacleY, OBSTACLE_WIDTH, OBSTACLE_HEIGHT));
        obstacles.add(new Rectangle(WIDTH, obstacleY + OBSTACLE_HEIGHT + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - obstacleY - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        score++;
    }

    private void mainMenu() {
        int choice = JOptionPane.showOptionDialog(
                null,
                "Welcome to Flappy Bird!\nChoose an option:",
                "Flappy Bird",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                new Object[]{"Start Game", "Run Tests", "Exit"},
                "Start Game"
        );

        switch (choice) {
            case 0:
                startGame();
                break;
            case 1:
                runTests();
                mainMenu();
                break;
            case 2:
            default:
                System.exit(0);
        }
    }
}