package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdX, birdY, birdVelocity;
    private int pipeX, pipeTopHeight, pipeBottomHeight;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(this);

        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;

        resetPipes();
        score = 0;
        gameRunning = true;

        timer = new Timer(20, this);
        timer.start();
    }

    private void resetPipes() {
        pipeX = WIDTH;
        pipeTopHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - BIRD_SIZE)) + BIRD_SIZE;
        pipeBottomHeight = pipeTopHeight + PIPE_GAP;
    }

    public void startGame() {
        // Game initialization logic can be added here if needed
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        pipeX -= PIPE_SPEED;

        if (pipeX < -PIPE_WIDTH) {
            resetPipes();
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw pipes
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeTopHeight);
        g.fillRect(pipeX, pipeBottomHeight, PIPE_WIDTH, HEIGHT - pipeBottomHeight);

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);

        if (!gameRunning) {
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    public boolean checkCollisions() {
        // Check collision with top and bottom of the screen
        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT) {
            return true;
        }

        // Check collision with pipes
        if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + PIPE_WIDTH) {
            if (birdY < pipeTopHeight || birdY + BIRD_SIZE > pipeBottomHeight) {
                return true;
            }
        }

        return false;
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        resetPipes();
        score = 0;
        gameRunning = true;
    }

    public void runTests() {
        // Implement test cases for the game logic here
        System.out.println("Running tests...");
        // Example test: Check initial state
        assert birdX == WIDTH / 4 : "Initial birdX is incorrect";
        assert birdY == HEIGHT / 2 : "Initial birdY is incorrect";
        assert birdVelocity == 0 : "Initial birdVelocity is incorrect";
        assert score == 0 : "Initial score is incorrect";
        assert gameRunning : "Initial gameRunning is incorrect";

        // More tests can be added as needed
        System.out.println("All tests passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
            birdVelocity = JUMP_STRENGTH;
        } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
            restartGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run tests after setting up the game window
    }
}