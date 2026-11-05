package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;
    private static final int SCORE_INCREMENT = 1;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int pipeX;
    private int pipeHeight;
    private int groundHeight;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        pipeX = WIDTH;
        pipeHeight = generateRandomPipeHeight();
        groundHeight = HEIGHT - 100;
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += JUMP_STRENGTH;
                }
            }
        });
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!gameRunning) {
                    startGame();
                } else {
                    birdY += JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
    }

    public void startGame() {
        score = 0;
        birdY = HEIGHT / 2;
        pipeX = WIDTH;
        pipeHeight = generateRandomPipeHeight();
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdY += GRAVITY;
        pipeX -= PIPE_SPEED;

        if (pipeX + PIPE_WIDTH < 0) {
            pipeX = WIDTH;
            pipeHeight = generateRandomPipeHeight();
            score += SCORE_INCREMENT;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY >= groundHeight || birdY <= 0) {
            return true;
        }
        if (pipeX <= BIRD_WIDTH && pipeX + PIPE_WIDTH >= 0) {
            if (birdY <= pipeHeight || birdY + BIRD_HEIGHT >= pipeHeight + PIPE_GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Self-test suite can be added here if necessary
    }

    private int generateRandomPipeHeight() {
        return (int) (Math.random() * (HEIGHT - PIPE_GAP - groundHeight)) + 50;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawGround(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - groundHeight);
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(0, groundHeight, WIDTH, HEIGHT - groundHeight);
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        flappyBird.runTests();
    }
}