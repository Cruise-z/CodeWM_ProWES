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
    private static final int GAP = 150;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int OBSTACLE_INTERVAL = 150;
    private static final int OBSTACLE_SPEED = 5;
    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int velocity;
    private List<Rectangle> obstacles;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        velocity = 0;
        obstacles = new ArrayList<>();
        random = new Random();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocity = JUMP_STRENGTH;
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
    }

    public void startGame() {
        score = 0;
        birdY = HEIGHT / 2;
        velocity = 0;
        obstacles.clear();
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdY += velocity;
        velocity += GRAVITY;

        for (Rectangle obstacle : obstacles) {
            obstacle.x -= OBSTACLE_SPEED;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x <= WIDTH - OBSTACLE_INTERVAL) {
            int topHeight = random.nextInt(HEIGHT - GAP);
            obstacles.add(new Rectangle(WIDTH, 0, OBSTACLE_WIDTH, topHeight));
            obstacles.add(new Rectangle(WIDTH, topHeight + GAP, OBSTACLE_WIDTH, HEIGHT - topHeight - GAP));
        }

        for (Rectangle obstacle : obstacles) {
            if (obstacle.x + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
                score++;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
            restartGame();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            return true;
        }
        for (Rectangle obstacle : obstacles) {
            if (obstacle.intersects(birdY, birdY + BIRD_HEIGHT, BIRD_WIDTH, BIRD_HEIGHT)) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score, "Restart", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here if necessary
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