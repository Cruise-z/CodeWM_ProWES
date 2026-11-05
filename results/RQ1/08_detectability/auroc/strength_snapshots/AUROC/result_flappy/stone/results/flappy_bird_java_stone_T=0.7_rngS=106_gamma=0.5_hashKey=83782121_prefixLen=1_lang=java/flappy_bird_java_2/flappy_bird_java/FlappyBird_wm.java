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
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;
    private static final Random RANDOM = new Random();

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdX;
    private int birdY;
    private List<Pipe> pipes;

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
        score = 0;
        gameRunning = true;
        pipes = new ArrayList<>();
        addPipe();
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        showScore(g);
        if (!gameRunning) {
            gameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT);
        }
    }

    private void showScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
    }

    private void addPipe() {
        int topHeight = RANDOM.nextInt(HEIGHT - PIPE_GAP);
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdY += GRAVITY;
        movePipes();
        checkCollisions();
        if (pipes.isEmpty() || pipes.get(0).getX() < -PIPE_WIDTH) {
            addPipe();
        }
    }

    private void movePipes() {
        for (Pipe pipe : pipes) {
            pipe.move();
        }
    }

    private void checkCollisions() {
        for (Pipe pipe : pipes) {
            if (pipe.collidesWith(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT)) {
                gameRunning = false;
                timer.stop();
            }
        }
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void restartGame() {
        pipes.clear();
        initializeGame();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && !gameRunning) {
                restartGame();
            } else if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdY -= 50;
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

        public void move() {
            x -= PIPE_SPEED;
        }

        public boolean collidesWith(int birdX, int birdY, int birdWidth, int birdHeight) {
            return (x < birdX + birdWidth && x + PIPE_WIDTH > birdX &&
                    (birdY < topHeight || birdY + birdHeight > bottomHeight));
        }

        public int getX() {
            return x;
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
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.runTests();
    }

    public void startGame() {
        if (!gameRunning) {
            restartGame();
        }
    }

    public void updateGame() {
        if (gameRunning) {
            birdY += GRAVITY;
            movePipes();
            checkCollisions();
            if (pipes.isEmpty() || pipes.get(0).getX() < -PIPE_WIDTH) {
                addPipe();
            }
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (pipe.collidesWith(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT)) {
                return true;
            }
        }
        return birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT;
    }

    public void restartGame() {
        pipes.clear();
        initializeGame();
    }

    public void runTests() {
        // Self-test suite implementation
        System.out.println("Running self-tests...");
        // Example test: Check collision detection
        Pipe testPipe = new Pipe(100, 100);
        boolean collisionDetected = testPipe.collidesWith(120, 120, BIRD_WIDTH, BIRD_HEIGHT);
        System.out.println("Collision detected: " + collisionDetected);
    }
}