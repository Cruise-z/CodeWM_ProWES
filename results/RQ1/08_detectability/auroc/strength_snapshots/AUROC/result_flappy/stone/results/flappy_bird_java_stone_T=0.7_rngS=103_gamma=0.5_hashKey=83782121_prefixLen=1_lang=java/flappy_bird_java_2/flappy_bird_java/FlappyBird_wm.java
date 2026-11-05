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
    private int birdX;
    private int birdY;
    private int birdVelocity;
    private int[] pipeX;
    private int[] upperPipeHeight;
    private int[] lowerPipeHeight;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        timer = new Timer(20, this);
        random = new Random();
        initializeGame();
    }

    private void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = new int[3];
        upperPipeHeight = new int[3];
        lowerPipeHeight = new int[3];
        score = 0;
        gameRunning = true;

        for (int i = 0; i < 3; i++) {
            pipeX[i] = WIDTH + i * 200;
            upperPipeHeight[i] = random.nextInt(HEIGHT / 2) + 50;
            lowerPipeHeight[i] = upperPipeHeight[i] + PIPE_GAP;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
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
        g.fillOval(birdX, birdY, 30, 30);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN.darker().darker());
        for (int i = 0; i < 3; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, upperPipeHeight[i]);
            g.fillRect(pipeX[i], lowerPipeHeight[i], PIPE_WIDTH, HEIGHT - lowerPipeHeight[i]);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Press Enter to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (gameRunning) {
            birdVelocity += GRAVITY;
            birdY += birdVelocity;

            for (int i = 0; i < 3; i++) {
                pipeX[i] -= PIPE_SPEED;
                if (pipeX[i] < -PIPE_WIDTH) {
                    pipeX[i] = WIDTH;
                    upperPipeHeight[i] = random.nextInt(HEIGHT / 2) + 50;
                    lowerPipeHeight[i] = upperPipeHeight[i] + PIPE_GAP;
                }

                if (checkCollision(i)) {
                    gameRunning = false;
                }

                if (pipeX[i] == birdX) {
                    score++;
                }
            }

            if (birdY > HEIGHT - GROUND_HEIGHT || birdY < 0) {
                gameRunning = false;
            }
        }
    }

    private boolean checkCollision(int pipeIndex) {
        return (birdX + 30 > pipeX[pipeIndex] && birdX < pipeX[pipeIndex] + PIPE_WIDTH &&
                (birdY < upperPipeHeight[pipeIndex] || birdY + 30 > lowerPipeHeight[pipeIndex]));
    }

    public void startGame() {
        timer.start();
    }

    public void restartGame() {
        initializeGame();
        timer.restart();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdVelocity = FLAP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !gameRunning) {
                restartGame();
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
        game.runTests();
    }
}