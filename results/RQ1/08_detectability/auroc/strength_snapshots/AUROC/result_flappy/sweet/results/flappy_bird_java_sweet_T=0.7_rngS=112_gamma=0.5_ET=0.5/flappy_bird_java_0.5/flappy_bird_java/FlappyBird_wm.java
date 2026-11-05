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
    private static final int PIPE_SPEED = 4;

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
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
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
        g.fillOval(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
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
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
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

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            addPipe();
        }

        if (birdY > HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void addPipe() {
        Random random = new Random();
        int topHeight = random.nextInt(HEIGHT - PIPE_GAP - 100) + 50;
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private boolean checkCollision(Pipe pipe) {
        return birdXCollides(pipe) && birdYCollides(pipe);
    }

    private boolean birdXCollides(Pipe pipe) {
        return birdX() < pipe.getX() + PIPE_WIDTH && birdX() + BIRD_WIDTH > pipe.getX();
    }

    private boolean birdYCollides(Pipe pipe) {
        return birdY() < pipe.getTopHeight() || birdY() + BIRD_HEIGHT > pipe.getBottomHeight();
    }

    private int birdX() {
        return WIDTH / 4;
    }

    private int birdY() {
        return birdY;
    }

    public void startGame() {
        if (!gameRunning) {
            initGame();
            repaint();
        }
    }

    public void updateGame() {
        // Update game state, called by timer
    }

    public void renderGame() {
        // Rendering handled by paintComponent
    }

    public boolean checkCollisions() {
        // Collision detection handled in updateGame
        return !gameRunning;
    }

    public void restartGame() {
        initGame();
    }

    public void runTests() {
        // Placeholder for self-tests
        System.out.println("Running tests...");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests(); // Run tests after setting up the frame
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