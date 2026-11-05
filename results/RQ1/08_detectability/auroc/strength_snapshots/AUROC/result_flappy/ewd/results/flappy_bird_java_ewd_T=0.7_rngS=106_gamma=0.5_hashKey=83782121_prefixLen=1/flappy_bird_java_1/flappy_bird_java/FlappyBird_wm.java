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
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int velocityY;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipes = new ArrayList<>();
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
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.ORANGE);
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

    private void updateGame() {
        if (gameRunning) {
            birdY += velocityY;
            velocityY += GRAVITY;
            for (Pipe pipe : pipes) {
                pipe.setX(pipe.getX() - PIPE_SPEED);
            }
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - PIPE_WIDTH * 2) {
                addNewPipe();
            }
            if (checkCollisions()) {
                gameRunning = false;
            }
            repaint();
        }
    }

    private void addNewPipe() {
        Random random = new Random();
        int topHeight = random.nextInt(HEIGHT - GROUND_HEIGHT - PIPE_GAP) + 50;
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private boolean checkCollisions() {
        if (birdY <= 0 || birdY + BIRD_SIZE >= HEIGHT - GROUND_HEIGHT) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (birdX < pipe.getX() + PIPE_WIDTH && birdX + BIRD_SIZE > pipe.getX()) {
                if (birdY < pipe.getTopHeight() || birdY + BIRD_SIZE > pipe.getBottomHeight()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void restartGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipes.clear();
        score = 0;
        gameRunning = true;
    }

    private void runTests() {
        // Placeholder for test cases
        System.out.println("Running tests...");
        // Add test cases here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            checkScore();
        }
    }

    private void checkScore() {
        for (Pipe pipe : pipes) {
            if (pipe.getX() + PIPE_WIDTH == birdX) {
                score++;
            }
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                velocityY = FLAP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private static class Pipe {
        private int x;
        private final int topHeight;
        private final int bottomHeight;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + PIPE_GAP;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomHeight() {
            return bottomHeight;
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        flappyBird.runTests();
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        // Already implemented
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Already implemented
        return false;
    }

    public void restartGame() {
        // Already implemented
    }

    public void runTests() {
        // Already implemented
    }
}