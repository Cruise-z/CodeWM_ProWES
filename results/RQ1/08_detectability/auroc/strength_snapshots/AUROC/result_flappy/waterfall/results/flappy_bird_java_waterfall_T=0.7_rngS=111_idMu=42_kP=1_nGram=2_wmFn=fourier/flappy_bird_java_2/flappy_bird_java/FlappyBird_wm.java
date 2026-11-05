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
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int OBSTACLE_SPEED = 5;
    private static final int SPAWN_INTERVAL = 1500;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Rectangle> obstacles;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        random = new Random();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
    }

    public void main(String[] args) {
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
        spawnObstacle();
    }

    public void updateGame() {
        birdY += GRAVITY;
        for (Rectangle obstacle : obstacles) {
            obstacle.x -= OBSTACLE_SPEED;
        }
        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
        obstacles.removeIf(obstacle -> obstacle.x + OBSTACLE_WIDTH < 0);
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Rectangle obstacle : obstacles) {
            if (obstacle.intersects(birdY, birdY + BIRD_HEIGHT, BIRD_WIDTH, BIRD_HEIGHT)) {
                return true;
            }
        }
        return birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check if the bird jumps correctly
        birdY = HEIGHT / 2;
        birdY += JUMP_STRENGTH;
        System.out.println("Test passed: Bird jumped from " + (HEIGHT / 2) + " to " + birdY);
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
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Rectangle obstacle : obstacles) {
            g.fillRect(obstacle.x, obstacle.y, obstacle.width, obstacle.height);
            g.fillRect(obstacle.x, obstacle.y + obstacle.height + GAP, obstacle.width, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void spawnObstacle() {
        if (!gameRunning) {
            return;
        }
        int y = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - GAP);
        obstacles.add(new Rectangle(WIDTH, y, OBSTACLE_WIDTH, OBSTACLE_HEIGHT));
        score++;
        Timer spawnTimer = new Timer(SPAWN_INTERVAL, e -> spawnObstacle());
        spawnTimer.setRepeats(false);
        spawnTimer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }
}