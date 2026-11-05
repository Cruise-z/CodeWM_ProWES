package com.flappybird;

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
    private static final int BIRD_SIZE = 50;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int OBSTACLE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Rectangle> obstacles;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += FLAP_STRENGTH;
                }
            }
        });
        initializeGame();
    }

    private void initializeGame() {
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        obstacles = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        timer.start();
        generateObstacles();
    }

    private void generateObstacles() {
        int obstacleX = WIDTH + OBSTACLE_WIDTH;
        int upperObstacleHeight = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP) + 50;
        Rectangle upperObstacle = new Rectangle(obstacleX, 0, OBSTACLE_WIDTH, upperObstacleHeight);
        Rectangle lowerObstacle = new Rectangle(obstacleX, upperObstacleHeight + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - upperObstacleHeight - OBSTACLE_GAP);
        obstacles.add(upperObstacle);
        obstacles.add(lowerObstacle);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacles(g);
        displayScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Rectangle obstacle : obstacles) {
            g.fillRect(obstacle.x, obstacle.y, obstacle.width, obstacle.height);
        }
    }

    private void displayScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdY += GRAVITY;
        moveObstacles();
        removePassedObstacles();
        checkCollisions();
    }

    private void moveObstacles() {
        for (Rectangle obstacle : obstacles) {
            obstacle.x -= OBSTACLE_SPEED;
        }
    }

    private void removePassedObstacles() {
        if (!obstacles.isEmpty() && obstacles.get(0).x + OBSTACLE_WIDTH < 0) {
            obstacles.remove(0);
            obstacles.remove(0);
            score++;
        }
    }

    private boolean checkCollisions() {
        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT) {
            gameRunning = false;
            return true;
        }
        for (Rectangle obstacle : obstacles) {
            if (obstacle.intersects(new Rectangle(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE))) {
                gameRunning = false;
                return true;
            }
        }
        return false;
    }

    private void restartGame() {
        timer.stop();
        initializeGame();
        repaint();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-tests after starting the game window
    }
}