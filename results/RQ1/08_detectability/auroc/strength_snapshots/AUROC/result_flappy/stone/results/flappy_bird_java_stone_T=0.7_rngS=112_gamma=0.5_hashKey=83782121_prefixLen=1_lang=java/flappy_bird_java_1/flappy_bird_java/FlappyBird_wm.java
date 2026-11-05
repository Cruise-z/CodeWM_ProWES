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
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;
    private static final int PIPE_SPEED = 3;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int score;
    private boolean gameRunning;
    private List<Pipe> pipes;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += FLAP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
        birdX = WIDTH / 4;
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
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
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
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        g.drawString("Press SPACE to restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (gameRunning) {
            birdY += GRAVITY;
            movePipes();
            addNewPipes();
            if (checkCollisions()) {
                gameRunning = false;
            }
        } else {
            if (timer.isRunning()) {
                timer.stop();
            }
        }
    }

    private void movePipes() {
        for (Pipe pipe : pipes) {
            pipe.setX(pipe.getX() - PIPE_SPEED);
        }
        pipes.removeIf(pipe -> pipe.getX() + PIPE_WIDTH < 0);
    }

    private void addNewPipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            int topHeight = random.nextInt(HEIGHT - PIPE_GAP - 50) + 50;
            pipes.add(new Pipe(WIDTH, topHeight));
        }
    }

    private boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (birdX + BIRD_SIZE > pipe.getX() && birdX < pipe.getX() + PIPE_WIDTH) {
                if (birdY < pipe.getTopHeight() || birdY + BIRD_SIZE > pipe.getBottomHeight()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void restartGame() {
        initGame();
    }

    public void runTests() {
        // Implement self-test suite here
        System.out.println("Running tests...");
        // Example test: Check if bird resets correctly after game over
        birdY = HEIGHT - BIRD_SIZE;
        updateGame();
        assert !gameRunning : "Game should be over when bird hits the ground";
        restartGame();
        assert gameRunning : "Game should restart correctly";
        assert birdY == HEIGHT / 2 : "Bird should reset to middle of screen";
        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-tests
    }
}

class Pipe {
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