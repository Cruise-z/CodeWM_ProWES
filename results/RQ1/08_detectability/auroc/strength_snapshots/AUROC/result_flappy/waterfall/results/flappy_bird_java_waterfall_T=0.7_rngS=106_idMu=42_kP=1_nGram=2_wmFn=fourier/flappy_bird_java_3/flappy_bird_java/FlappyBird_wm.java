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
    private static final int GRAVITY = 1;
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_INTERVAL = 150;
    private static final Random RANDOM = new Random();

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
    private List<Rectangle> obstacles;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles = new ArrayList<>();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = -15;
                }
            }
        });
        setFocusable(true);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.startGame();
    }

    public void startGame() {
        score = 0;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles.clear();
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            gameRunning = false;
            timer.stop();
        }

        for (Rectangle obstacle : obstacles) {
            obstacle.x -= 5;
            if (obstacle.x + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
            } else if (obstacle.intersects(birdY, birdY + BIRD_HEIGHT)) {
                gameRunning = false;
                timer.stop();
            }
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - OBSTACLE_INTERVAL) {
            addObstacle();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Rectangle obstacle : obstacles) {
            if (obstacle.intersects(birdY, birdY + BIRD_HEIGHT)) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Self-test suite can be added here if necessary
    }

    private void addObstacle() {
        int y = RANDOM.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
        obstacles.add(new Rectangle(WIDTH, y, OBSTACLE_WIDTH, OBSTACLE_HEIGHT));
        obstacles.add(new Rectangle(WIDTH, y + OBSTACLE_HEIGHT + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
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
        g.fillRect(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);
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