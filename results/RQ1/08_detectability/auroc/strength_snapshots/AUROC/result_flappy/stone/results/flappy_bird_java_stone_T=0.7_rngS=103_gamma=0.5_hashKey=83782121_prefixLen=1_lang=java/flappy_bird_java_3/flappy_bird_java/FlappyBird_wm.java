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
        initializeGame();
    }

    private void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        gameRunning = true;
        pipeX = new int[3];
        upperPipeHeight = new int[3];
        lowerPipeHeight = new int[3];
        random = new Random();

        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] = WIDTH + i * 250;
            upperPipeHeight[i] = random.nextInt(HEIGHT - PIPE_GAP - GROUND_HEIGHT) + 50;
            lowerPipeHeight[i] = upperPipeHeight[i] + PIPE_GAP;
        }

        timer = new Timer(20, this);
        timer.start();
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
        g.fillOval(birdX, birdY, 50, 50);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN.darker().darker());
        for (int i = 0; i < pipeX.length; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, upperPipeHeight[i]);
            g.fillRect(pipeX[i], lowerPipeHeight[i], PIPE_WIDTH, HEIGHT - lowerPipeHeight[i]);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, WIDTH / 2 - 50, 50);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over!", WIDTH / 2 - 125, HEIGHT / 2);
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
                upperPipeHeight[i] = random.nextInt(HEIGHT - PIPE_GAP - GROUND_HEIGHT) + 50;
                lowerPipeHeight[i] = upperPipeHeight[i] + PIPE_GAP;
            }
            if (checkCollisions(i)) {
                gameRunning = false;
                timer.stop();
            }
            if (birdX > pipeX[i] && birdX < pipeX[i] + PIPE_SPEED) {
                score++;
            }
        }

        if (birdY > HEIGHT - GROUND_HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollisions(int index) {
        return (birdX + 50 > pipeX[index] && birdX < pipeX[index] + PIPE_WIDTH &&
                (birdY < upperPipeHeight[index] || birdY + 50 > lowerPipeHeight[index])) ||
               (birdY + 50 > HEIGHT - GROUND_HEIGHT || birdY < 0);
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    private void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test case
        assert checkCollisions(0) == false : "Test failed: No collision expected";
        System.out.println("All tests passed!");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-test suite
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
}