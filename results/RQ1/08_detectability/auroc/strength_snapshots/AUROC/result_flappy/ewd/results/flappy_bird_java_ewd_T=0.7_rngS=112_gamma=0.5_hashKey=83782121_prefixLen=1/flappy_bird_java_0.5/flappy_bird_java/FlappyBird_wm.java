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
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Pipe> pipes;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipes = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getTopHeight() + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getTopHeight() - PIPE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, WIDTH - 150, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        } else {
            timer.stop();
        }
    }

    private void updateGame() {
        birdY += GRAVITY;
        movePipes();
        generatePipes();
        checkCollisions();
    }

    private void movePipes() {
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        removeOffScreenPipes();
    }

    private void generatePipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            int topHeight = random.nextInt(HEIGHT - PIPE_GAP);
            pipes.add(new Pipe(WIDTH, topHeight));
        }
    }

    private void removeOffScreenPipes() {
        pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);
    }

    private void checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            gameRunning = false;
        }
        for (Pipe pipe : pipes) {
            if (pipe.collidesWithBird(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT)) {
                gameRunning = false;
            }
            if (pipe.getX() == WIDTH / 4 && !pipe.isCounted()) {
                score++;
                pipe.setCounted(true);
            }
        }
    }

    private void restartGame() {
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipes.clear();
        timer.start();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        game.runTests(); // Run self-tests after setting up the game window
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdY += JUMP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private boolean counted;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.counted = false;
        }

        public void move() {
            x -= PIPE_SPEED;
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public boolean isCounted() {
            return counted;
        }

        public void setCounted(boolean counted) {
            this.counted = counted;
        }

        public boolean collidesWithBird(int birdX, int birdY, int birdWidth, int birdHeight) {
            return birdX + birdWidth > x && birdX < x + PIPE_WIDTH &&
                   (birdY < topHeight || birdY + birdHeight > topHeight + PIPE_GAP);
        }
    }
}