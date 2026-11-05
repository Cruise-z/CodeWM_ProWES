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
    private static final int BIRD_WIDTH = 30;
    private static final int BIRD_HEIGHT = 30;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 15;
    private static final int OBSTACLE_SPEED = 5;
    private static final int TEST_DELAY = 1000; // milliseconds

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int birdY;
    private List<Obstacle> obstacles;
    private Random random;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.startGame();
        flappyBird.runTests();
    }

    public FlappyBird() {
        this.score = 0;
        this.gameRunning = false;
        this.birdY = HEIGHT / 2;
        this.obstacles = new ArrayList<>();
        this.random = new Random();
        this.timer = new Timer(20, this);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY -= JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
    }

    public void startGame() {
        this.score = 0;
        this.birdY = HEIGHT / 2;
        this.obstacles.clear();
        this.gameRunning = true;
        this.timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdY += GRAVITY;

        for (Obstacle obstacle : obstacles) {
            obstacle.update();
            if (obstacle.getX() < -OBSTACLE_WIDTH) {
                obstacles.remove(obstacle);
            } else if (obstacle.getX() == BIRD_WIDTH) {
                score++;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - OBSTACLE_WIDTH * 2) {
            addNewObstacle();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY <= 0 || birdY >= HEIGHT - BIRD_HEIGHT ||
                (obstacle.getX() < BIRD_WIDTH + OBSTACLE_WIDTH &&
                 birdY < obstacle.getYTop() + OBSTACLE_HEIGHT ||
                 birdY + BIRD_HEIGHT > obstacle.getYTop() + OBSTACLE_HEIGHT + OBSTACLE_GAP)) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        Timer testTimer = new Timer(TEST_DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runSelfTest();
            }
        });
        testTimer.setRepeats(false);
        testTimer.start();
    }

    private void runSelfTest() {
        System.out.println("Running self-test...");
        // Simple self-test: Check initial conditions
        if (score != 0 || gameRunning) {
            System.err.println("Test failed: Initial conditions are incorrect.");
        } else {
            System.out.println("Test passed: Initial conditions are correct.");
        }
        // Add more tests as needed
    }

    private void addNewObstacle() {
        int yTop = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
        obstacles.add(new Obstacle(WIDTH, yTop));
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
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), obstacle.getYTop(), OBSTACLE_WIDTH, OBSTACLE_HEIGHT);
            g.fillRect(obstacle.getX(), obstacle.getYTop() + OBSTACLE_HEIGHT + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private class Obstacle {
        private int x;
        private int yTop;

        public Obstacle(int x, int yTop) {
            this.x = x;
            this.yTop = yTop;
        }

        public void update() {
            x -= OBSTACLE_SPEED;
        }

        public int getX() {
            return x;
        }

        public int getYTop() {
            return yTop;
        }
    }
}