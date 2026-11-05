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
    private int birdY;
    private int birdVelocity;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });
        initializeGame();
    }

    private void initializeGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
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
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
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
        g.drawString("Game Over", WIDTH / 2 - 150, HEIGHT / 2);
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

        for (Pipe pipe : pipes) {
            pipe.move();
            if (pipe.getX() + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                score++;
            }
            if (checkCollision(pipe)) {
                gameRunning = false;
                timer.stop();
            }
        }

        if (birdY + BIRD_SIZE > HEIGHT - GROUND_HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            addPipe();
        }
    }

    private void addPipe() {
        Random rand = new Random();
        int topHeight = rand.nextInt(HEIGHT - GROUND_HEIGHT - PIPE_GAP) + 50;
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private boolean checkCollision(Pipe pipe) {
        return birdY < pipe.getTopHeight() || birdY + BIRD_SIZE > pipe.getBottomHeight();
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    public void updateGame() {
        // This method is already implemented in the actionPerformed method
    }

    public void renderGame() {
        // Rendering is handled by the paintComponent method
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (checkCollision(pipe)) {
                return true;
            }
        }
        return birdY + BIRD_SIZE > HEIGHT - GROUND_HEIGHT || birdY < 0;
    }

    public void restartGame() {
        initializeGame();
        repaint();
    }

    public void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check collision detection
        Pipe testPipe = new Pipe(WIDTH / 2, 200);
        birdY = 150; // Above the gap
        assert checkCollision(testPipe) : "Test failed: Collision not detected";

        birdY = 350; // Below the gap
        assert checkCollision(testPipe) : "Test failed: Collision not detected";

        birdY = 250; // Inside the gap
        assert !checkCollision(testPipe) : "Test failed: Collision incorrectly detected";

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

        game.runTests(); // Run tests after the game window is visible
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

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomHeight() {
            return bottomHeight;
        }

        public void move() {
            x -= PIPE_SPEED;
        }
    }
}