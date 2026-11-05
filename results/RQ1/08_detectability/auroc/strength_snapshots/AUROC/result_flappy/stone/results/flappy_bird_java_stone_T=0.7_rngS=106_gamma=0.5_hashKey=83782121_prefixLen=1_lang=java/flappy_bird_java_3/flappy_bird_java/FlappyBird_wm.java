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
        g.fillOval(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), pipe.getY(), PIPE_WIDTH, pipe.getHeight());
            g.fillRect(pipe.getX(), pipe.getY() + pipe.getHeight() + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getHeight() - PIPE_GAP);
        }
    }

    private void showScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 10, 30);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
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
        addPipe();
    }

    private void movePipes() {
        for (Pipe pipe : pipes) {
            pipe.setX(pipe.getX() - PIPE_SPEED);
        }
        removePassedPipes();
    }

    private void checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdIntersectsPipe(pipe)) {
                gameRunning = false;
                timer.stop();
            }
        }
        if (birdY > HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean birdIntersectsPipe(Pipe pipe) {
        Rectangle birdRect = new Rectangle(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
        Rectangle pipeTopRect = new Rectangle(pipe.getX(), pipe.getY(), PIPE_WIDTH, pipe.getHeight());
        Rectangle pipeBottomRect = new Rectangle(pipe.getX(), pipe.getY() + pipe.getHeight() + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getHeight() - PIPE_GAP);
        return birdRect.intersects(pipeTopRect) || birdRect.intersects(pipeBottomRect);
    }

    private void addPipe() {
        Pipe lastPipe = pipes.isEmpty() ? null : pipes.get(pipes.size() - 1);
        if (lastPipe == null || lastPipe.getX() < WIDTH - PIPE_WIDTH - PIPE_SPEED) {
            int height = RANDOM.nextInt(HEIGHT - PIPE_GAP - 100) + 50;
            pipes.add(new Pipe(WIDTH, height));
        }
    }

    private void removePassedPipes() {
        pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    private void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check if the bird starts at the correct position
        initializeGame();
        assert birdX == WIDTH / 4 : "Bird X position incorrect";
        assert birdY == HEIGHT / 2 : "Bird Y position incorrect";
        System.out.println("All tests passed.");
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdY -= 50; // Adjust as necessary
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

        game.runTests(); // Run self-test suite
    }

    private static class Pipe {
        private int x;
        private int height;

        public Pipe(int x, int height) {
            this.x = x;
            this.height = height;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getHeight() {
            return height;
        }
    }
}