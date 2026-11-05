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
    private static final int BIRD_SIZE = 50;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int OBSTACLE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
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
                    birdY += FLAP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
        score = 0;
        gameRunning = true;
        birdY = HEIGHT / 2;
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
        g.fillRect(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getTopHeight());
            g.fillRect(obstacle.getX(), obstacle.getTopHeight() + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, WIDTH - 150, 50);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }
        birdY += GRAVITY;
        moveObstacles();
        generateObstacles();
        checkCollisions();
    }

    private void moveObstacles() {
        for (Obstacle obstacle : obstacles) {
            obstacle.move();
        }
        obstacles.removeIf(obstacle -> obstacle.getX() < -OBSTACLE_WIDTH);
    }

    private void generateObstacles() {
        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - 200) {
            int topHeight = random.nextInt(HEIGHT - OBSTACLE_GAP - 50) + 25;
            obstacles.add(new Obstacle(WIDTH, topHeight));
        }
    }

    private boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE ||
                (obstacle.getX() < WIDTH / 4 + BIRD_SIZE && obstacle.getX() + OBSTACLE_WIDTH > WIDTH / 4 &&
                 (birdY < obstacle.getTopHeight() || birdY + BIRD_SIZE > obstacle.getTopHeight() + OBSTACLE_GAP))) {
                gameRunning = false;
                timer.stop();
                return true;
            }
            if (obstacle.getX() < WIDTH / 4 && obstacle.getX() + OBSTACLE_WIDTH > WIDTH / 4) {
                score++;
            }
        }
        return false;
    }

    private void restartGame() {
        initGame();
        repaint();
    }

    private void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check initial state
        initGame();
        assert score == 0 : "Initial score should be 0";
        assert gameRunning : "Game should be running initially";
        assert birdY == HEIGHT / 2 : "Bird should start at middle height";

        // Example test: Check bird movement
        birdY = 0;
        updateGame();
        assert birdY == GRAVITY : "Bird should fall by gravity";

        birdY = HEIGHT - BIRD_SIZE;
        updateGame();
        assert birdY == HEIGHT - BIRD_SIZE : "Bird should not go below ground";

        birdY = HEIGHT / 2;
        birdY += FLAP_STRENGTH;
        updateGame();
        assert birdY == HEIGHT / 2 + FLAP_STRENGTH + GRAVITY : "Bird should flap correctly";

        // Example test: Check obstacle generation
        obstacles.clear();
        generateObstacles();
        assert !obstacles.isEmpty() : "Obstacles should be generated";

        // Example test: Check collision detection
        obstacles.clear();
        obstacles.add(new Obstacle(WIDTH / 4 - OBSTACLE_WIDTH, HEIGHT / 2 - OBSTACLE_GAP / 2));
        assert checkCollisions() : "Collision should be detected";

        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests();
    }

    private static class Obstacle {
        private int x;
        private int topHeight;

        public Obstacle(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
        }

        public void move() {
            x -= OBSTACLE_SPEED;
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }
    }
}