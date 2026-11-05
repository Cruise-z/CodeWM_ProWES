package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 50;
    private static final int PIPE_WIDTH = 100;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;

    private JFrame frame;
    private Timer timer;
    private Random random;
    private int birdX, birdY, birdVelocity;
    private int pipeX, pipeY, pipeVelocity;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        initializeGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    private void initializeGame() {
        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeY = random.nextInt(HEIGHT - PIPE_GAP);
        pipeVelocity = -5;
        score = 0;
        gameRunning = true;

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });

        frame.getContentPane().add(new GamePanel());
        frame.setVisible(true);

        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                if (checkCollisions()) {
                    restartGame();
                }
            }
        });
        timer.start();
    }

    private void startGame() {
        if (!gameRunning) {
            gameRunning = true;
            timer.restart();
        }
    }

    private void updateGame() {
        if (gameRunning) {
            birdVelocity += GRAVITY;
            birdY += birdVelocity;

            pipeX += pipeVelocity;

            if (pipeX <= -PIPE_WIDTH) {
                pipeX = WIDTH;
                pipeY = random.nextInt(HEIGHT - PIPE_GAP);
                score++;
            }
        }
    }

    private void renderGame() {
        frame.repaint();
    }

    private boolean checkCollisions() {
        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT) {
            return true;
        }

        if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + PIPE_WIDTH) {
            if (birdY < pipeY || birdY + BIRD_SIZE > pipeY + PIPE_GAP) {
                return true;
            }
        }

        return false;
    }

    private void restartGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeY = random.nextInt(HEIGHT - PIPE_GAP);
        score = 0;
        gameRunning = false;
        timer.stop();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    private class GamePanel extends JPanel {
        public GamePanel() {
            setBackground(Color.CYAN);
            setFocusable(true);
            requestFocus();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawBird(g);
            drawPipes(g);
            drawScore(g);
        }

        private void drawBird(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
        }

        private void drawPipes(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(pipeX, 0, PIPE_WIDTH, pipeY);
            g.fillRect(pipeX, pipeY + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeY - PIPE_GAP);
        }

        private void drawScore(Graphics g) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Score: " + score, 10, 30);
        }
    }
}