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

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 50;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final Random RANDOM = new Random();

    private Timer timer;
    private List<Rectangle> obstacles;
    private Rectangle bird;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        bird = new Rectangle(WIDTH / 4, HEIGHT / 2, BIRD_SIZE, BIRD_SIZE);
        obstacles = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests();
    }

    public void startGame() {
        bird = new Rectangle(WIDTH / 4, HEIGHT / 2, BIRD_SIZE, BIRD_SIZE);
        obstacles.clear();
        score = 0;
        gameRunning = true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    public void updateGame() {
        bird.y += GRAVITY;
        for (Rectangle obstacle : obstacles) {
            obstacle.x -= OBSTACLE_SPEED;
        }
        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - OBSTACLE_WIDTH) {
            addObstacle();
        }
        removePassedObstacles();
        checkCollisions();
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        g.setColor(Color.YELLOW);
        g.fillOval(bird.x, bird.y, bird.width, bird.height);

        for (Rectangle obstacle : obstacles) {
            g.setColor(Color.GRAY);
            g.fillRect(obstacle.x, 0, obstacle.width, obstacle.height - OBSTACLE_GAP / 2);
            g.fillRect(obstacle.x, obstacle.height + OBSTACLE_GAP / 2, obstacle.width, HEIGHT - obstacle.height);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString(String.valueOf(score), WIDTH / 2 - 25, 50);

        if (!gameRunning) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 100));
            g.drawString("Game Over", WIDTH / 2 - 250, HEIGHT / 2);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Press Enter to Restart", WIDTH / 2 - 250, HEIGHT / 2 + 100);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public void checkCollisions() {
        if (bird.y > HEIGHT - GROUND_HEIGHT || bird.y < 0) {
            gameRunning = false;
            return;
        }
        for (Rectangle obstacle : obstacles) {
            if (bird.intersects(obstacle)) {
                gameRunning = false;
                return;
            }
        }
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void addObstacle() {
        int height = RANDOM.nextInt(HEIGHT - OBSTACLE_GAP - GROUND_HEIGHT) + OBSTACLE_GAP / 2;
        obstacles.add(new Rectangle(WIDTH, 0, OBSTACLE_WIDTH, height));
        obstacles.add(new Rectangle(WIDTH, height + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - height - OBSTACLE_GAP));
    }

    public void removePassedObstacles() {
        if (!obstacles.isEmpty() && obstacles.get(0).x + obstacles.get(0).width < 0) {
            obstacles.remove(0);
            obstacles.remove(0);
            score++;
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.y += JUMP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !gameRunning) {
                restartGame();
            }
        }
    }

    public void runTests() {
        // Simple test cases for demonstration purposes
        System.out.println("Running tests...");
        assert bird != null : "Bird rectangle should not be null";
        assert obstacles != null : "Obstacles list should not be null";
        assert timer != null : "Timer should not be null";
        assert WIDTH > 0 : "Width should be greater than 0";
        assert HEIGHT > 0 : "Height should be greater than 0";
        assert GROUND_HEIGHT > 0 : "Ground height should be greater than 0";
        assert BIRD_SIZE > 0 : "Bird size should be greater than 0";
        assert OBSTACLE_WIDTH > 0 : "Obstacle width should be greater than 0";
        assert OBSTACLE_GAP > 0 : "Obstacle gap should be greater than 0";
        assert OBSTACLE_SPEED > 0 : "Obstacle speed should be greater than 0";
        assert GRAVITY > 0 : "Gravity should be greater than 0";
        assert JUMP_STRENGTH < 0 : "Jump strength should be negative";
        System.out.println("All tests passed successfully.");
    }
}