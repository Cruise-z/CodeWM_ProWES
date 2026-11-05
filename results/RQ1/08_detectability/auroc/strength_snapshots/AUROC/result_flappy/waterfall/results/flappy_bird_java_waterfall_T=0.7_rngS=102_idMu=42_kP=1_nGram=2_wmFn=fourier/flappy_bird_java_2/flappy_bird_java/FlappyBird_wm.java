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
    private static final int GROUND_HEIGHT = 50;
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 15;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_INTERVAL = 150;
    private static final int FPS = 60;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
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
                    birdVelocity = -JUMP_STRENGTH;
                }
            }
        });
        resetGame();
    }

    private void resetGame() {
        score = 0;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles = new ArrayList<>();
        random = new Random();
        gameRunning = true;
        timer = new Timer(1000 / FPS, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval((WIDTH - BIRD_WIDTH) / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        for (Obstacle obstacle : obstacles) {
            g.setColor(Color.ORANGE);
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getTopHeight());
            g.fillRect(obstacle.getX(), obstacle.getTopHeight() + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", (WIDTH - 200) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_HEIGHT || birdY <= 0) {
            gameRunning = false;
        }

        for (Obstacle obstacle : obstacles) {
            obstacle.setX(obstacle.getX() - 5);

            if (obstacle.getX() + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
                score++;
            }

            if (checkCollision(obstacle)) {
                gameRunning = false;
            }
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - OBSTACLE_INTERVAL) {
            addObstacle();
        }
    }

    private void addObstacle() {
        int topHeight = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
        obstacles.add(new Obstacle(WIDTH, topHeight));
    }

    private boolean checkCollision(Obstacle obstacle) {
        int birdCenterX = WIDTH / 2 + BIRD_WIDTH / 2;
        int birdCenterY = birdY + BIRD_HEIGHT / 2;

        if (birdCenterX > obstacle.getX() && birdCenterX < obstacle.getX() + OBSTACLE_WIDTH) {
            return birdCenterY < obstacle.getTopHeight() || birdCenterY > obstacle.getTopHeight() + OBSTACLE_GAP;
        }
        return false;
    }

    public void startGame() {
        resetGame();
    }

    public void updateGame() {
        // Update game state
    }

    public void renderGame() {
        // Render the game components
    }

    public boolean checkCollisions() {
        // Check for collisions
        return !gameRunning;
    }

    public void restartGame() {
        resetGame();
    }

    public void runTests() {
        // Run self-test suite
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        flappyBird.startGame();
    }
}

class Obstacle {
    private int x;
    private int topHeight;

    public Obstacle(int x, int topHeight) {
        this.x = x;
        this.topHeight = topHeight;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getTopHeight() {
        return topHeight;
    }
}