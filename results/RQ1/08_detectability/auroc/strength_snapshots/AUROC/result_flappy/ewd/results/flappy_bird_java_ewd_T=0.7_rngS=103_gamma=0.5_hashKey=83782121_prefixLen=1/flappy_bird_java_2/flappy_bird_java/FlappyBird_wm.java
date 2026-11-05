package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class FlappyBird extends JPanel implements ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private Random random;
    private int birdX, birdY, birdVelocity;
    private int[] pipeX, pipeY;
    private boolean gameRunning;
    private int score;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    private void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = new int[3];
        pipeY = new int[3];
        random = new Random();
        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] = WIDTH + i * (WIDTH / 2);
            pipeY[i] = random.nextInt(HEIGHT - GROUND_HEIGHT - PIPE_GAP) + PIPE_GAP / 2;
        }
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawGround(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, 30, 30);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN.darker());
        for (int i = 0; i < pipeX.length; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, pipeY[i] - PIPE_GAP / 2);
            g.fillRect(pipeX[i], pipeY[i] + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT - GROUND_HEIGHT - (pipeY[i] + PIPE_GAP / 2));
        }
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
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

        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] -= PIPE_SPEED;
            if (pipeX[i] < -PIPE_WIDTH) {
                pipeX[i] = WIDTH;
                pipeY[i] = random.nextInt(HEIGHT - GROUND_HEIGHT - PIPE_GAP) + PIPE_GAP / 2;
                score++;
            }
            if (checkCollisions(i)) {
                gameRunning = false;
                timer.stop();
            }
        }

        if (birdY + 30 > HEIGHT - GROUND_HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollisions(int pipeIndex) {
        return birdX + 30 > pipeX[pipeIndex] && birdX < pipeX[pipeIndex] + PIPE_WIDTH &&
               (birdY < pipeY[pipeIndex] - PIPE_GAP / 2 || birdY + 30 > pipeY[pipeIndex] + PIPE_GAP / 2);
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    public void updateGame() {
        // Update game state
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Collision detection handled in updateGame
        return !gameRunning;
    }

    public void restartGame() {
        initializeGame();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdVelocity = FLAP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests(); // Run self-tests
    }
}