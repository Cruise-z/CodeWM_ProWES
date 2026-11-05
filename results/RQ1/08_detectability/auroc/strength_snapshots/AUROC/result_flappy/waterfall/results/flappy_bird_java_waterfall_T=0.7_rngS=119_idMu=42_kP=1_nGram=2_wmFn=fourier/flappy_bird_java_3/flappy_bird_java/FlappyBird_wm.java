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
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_FREQUENCY = 120; // Number of frames between obstacles

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int velocity;
    private List<Obstacle> obstacles;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocity = JUMP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        obstacles = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        for (Obstacle obstacle : obstacles) {
            g.setColor(Color.GREEN);
            g.fillRect(obstacle.getX(), obstacle.getYTop(), OBSTACLE_WIDTH, obstacle.getHeightTop());
            g.fillRect(obstacle.getX(), obstacle.getYBottom(), OBSTACLE_WIDTH, obstacle.getHeightBottom());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 150, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdY += velocity;
        velocity += GRAVITY;

        for (Obstacle obstacle : obstacles) {
            obstacle.setX(obstacle.getX() - 5);
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() <= WIDTH - OBSTACLE_FREQUENCY) {
            addObstacle();
        }

        checkCollisions();

        obstacles.removeIf(obstacle -> obstacle.getX() + OBSTACLE_WIDTH < 0);
    }

    private void addObstacle() {
        int gapPosition = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
        obstacles.add(new Obstacle(WIDTH, gapPosition));
        obstacles.add(new Obstacle(WIDTH, gapPosition + OBSTACLE_HEIGHT + OBSTACLE_GAP));
    }

    private void checkCollisions() {
        if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
            gameRunning = false;
        }

        for (Obstacle obstacle : obstacles) {
            if (obstacle.getX() < WIDTH / 4 + BIRD_WIDTH && obstacle.getX() + OBSTACLE_WIDTH > WIDTH / 4) {
                if (birdY < obstacle.getYTop() + OBSTACLE_HEIGHT || birdY + BIRD_HEIGHT > obstacle.getYBottom()) {
                    gameRunning = false;
                }
            }
        }
    }

    public void restartGame() {
        obstacles.clear();
        initGame();
    }

    public void runTests() {
        // Simple self-test to ensure the game starts and ends correctly
        System.out.println("Running tests...");
        initGame();
        if (gameRunning) {
            System.out.println("Test passed: Game started successfully.");
        } else {
            System.err.println("Test failed: Game did not start.");
        }
        restartGame();
        if (!gameRunning) {
            System.out.println("Test passed: Game restarted successfully.");
        } else {
            System.err.println("Test failed: Game did not restart.");
        }
        System.out.println("All tests completed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.runTests();
    }
}

class Obstacle {
    private int x;
    private int yTop;
    private int yBottom;

    public Obstacle(int x, int yTop) {
        this.x = x;
        this.yTop = yTop;
        this.yBottom = yTop + FlappyBird.OBSTACLE_HEIGHT + FlappyBird.OBSTACLE_GAP;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getYTop() {
        return yTop;
    }

    public int getHeightTop() {
        return FlappyBird.OBSTACLE_HEIGHT;
    }

    public int getYBottom() {
        return yBottom;
    }

    public int getHeightBottom() {
        return FlappyBird.HEIGHT - yBottom;
    }
}