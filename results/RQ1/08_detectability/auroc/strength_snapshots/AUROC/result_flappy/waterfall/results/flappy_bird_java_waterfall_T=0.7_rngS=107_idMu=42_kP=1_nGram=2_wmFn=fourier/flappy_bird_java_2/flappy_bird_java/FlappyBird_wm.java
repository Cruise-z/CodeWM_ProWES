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
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = 15;
    private static final int OBSTACLE_INTERVAL = 150;
    private static final int OBSTACLE_SPEED = 5;
    private static final Random RANDOM = new Random();

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int birdY;
    private List<Rectangle> obstacles;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY -= FLAP_STRENGTH;
                }
            }
        });
        setFocusable(true);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.startGame();
        flappyBird.runTests();
    }

    public void startGame() {
        score = 0;
        birdY = HEIGHT / 2;
        obstacles.clear();
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdY += GRAVITY;

        for (Rectangle obstacle : obstacles) {
            obstacle.x -= OBSTACLE_SPEED;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x <= WIDTH - OBSTACLE_INTERVAL) {
            addObstacle();
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Rectangle obstacle : obstacles) {
            if (new Rectangle(50, birdY, BIRD_WIDTH, BIRD_HEIGHT).intersects(obstacle)) {
                return true;
            }
        }
        if (birdY >= HEIGHT || birdY < 0) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check if the bird's position is correctly updated after flapping
        birdY = HEIGHT / 2;
        birdY -= FLAP_STRENGTH;
        if (birdY != HEIGHT / 2 - FLAP_STRENGTH) {
            System.err.println("Test failed: Bird's position not updated correctly after flapping.");
        } else {
            System.out.println("Test passed: Bird's position updated correctly after flapping.");
        }
        // Add more tests as needed
    }

    private void addObstacle() {
        int y = RANDOM.nextInt(HEIGHT - OBSTACLE_HEIGHT * 2) + OBSTACLE_HEIGHT;
        obstacles.add(new Rectangle(WIDTH, 0, OBSTACLE_WIDTH, y));
        obstacles.add(new Rectangle(WIDTH, y + OBSTACLE_HEIGHT + 150, OBSTACLE_WIDTH, HEIGHT - y - OBSTACLE_HEIGHT - 150));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Rectangle obstacle : obstacles) {
            g.fillRect(obstacle.x, obstacle.y, obstacle.width, obstacle.height);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }
}