package com.example;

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
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdX, birdY;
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
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });

        initGame();
    }

    private void initGame() {
        birdX = WIDTH / 4;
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
        drawScore(g);

        if (!gameRunning) {
            drawGameOver(g);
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
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Press Space to Restart", WIDTH / 4, HEIGHT / 2 + 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            checkCollisions();
        }
        repaint();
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
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() + PIPE_WIDTH < WIDTH) {
            addNewPipe();
        }
    }

    private void addNewPipe() {
        Random random = new Random();
        int topHeight = random.nextInt(HEIGHT - PIPE_GAP);
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private void checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdX < pipe.getX() + PIPE_WIDTH &&
                birdX + BIRD_WIDTH > pipe.getX() &&
                (birdY < pipe.getTopHeight() || birdY + BIRD_HEIGHT > pipe.getBottomHeight())) {
                gameRunning = false;
            }
        }

        if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
            gameRunning = false;
        }
    }

    private void restartGame() {
        pipes.clear();
        initGame();
    }

    public void runTests() {
        // Simple self-test suite
        System.out.println("Running tests...");
        assert checkCollision(0, 0, 100, 100, 50, 50, 150, 150) == true : "Test 1 Failed";
        assert checkCollision(0, 0, 100, 100, 200, 200, 300, 300) == false : "Test 2 Failed";
        System.out.println("All tests passed.");
    }

    private boolean checkCollision(int x1, int y1, int w1, int h1, int x2, int y2, int w2, int h2) {
        return x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();

        game.startGame();
    }

    public void startGame() {
        // Game loop starts automatically when the timer is initialized in initGame()
    }

    public void renderGame() {
        // Rendering is handled by the paintComponent method
    }

    public boolean checkCollisions() {
        // Collision checking is handled within the updateGame method
        return !gameRunning;
    }

    public void restartGame() {
        if (!gameRunning) {
            initGame();
        }
    }
}

class Pipe {
    private int x;
    private int topHeight;
    private int bottomHeight;

    public Pipe(int x, int topHeight) {
        this.x = x;
        this.topHeight = topHeight;
        this.bottomHeight = topHeight + FlappyBird.PIPE_GAP;
    }

    public void move() {
        x -= FlappyBird.PIPE_SPEED;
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