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
    private static final int GROUND_HEIGHT = 50;
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_SPEED = 3;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private List<Pipe> pipes;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        bird = new Bird(WIDTH / 4, HEIGHT / 2);
        pipes = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        score = 0;
        gameRunning = true;
        bird.reset();
        pipes.clear();
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - PIPE_WIDTH) {
            addNewPipe();
        }
        checkCollisions();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.intersects(pipe)) {
                gameOver();
                return;
            }
        }
        if (bird.getY() >= HEIGHT - GROUND_HEIGHT || bird.getY() <= 0) {
            gameOver();
        }
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(bird.getX(), bird.getY(), BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN.darker());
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
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Press Space to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
    }

    private void addNewPipe() {
        int topHeight = random.nextInt(HEIGHT - PIPE_GAP - GROUND_HEIGHT) + GROUND_HEIGHT;
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private void gameOver() {
        gameRunning = false;
        timer.stop();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (gameRunning) {
                    bird.jump();
                } else {
                    restartGame();
                }
            }
        }
    }

    private static class Bird {
        private int x;
        private int y;
        private int velocity;

        public Bird(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocity = 0;
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void jump() {
            velocity = JUMP_STRENGTH;
        }

        public void reset() {
            y = HEIGHT / 2;
            velocity = 0;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean intersects(Pipe pipe) {
            Rectangle birdRect = new Rectangle(x, y, BIRD_WIDTH, BIRD_HEIGHT);
            Rectangle topPipeRect = new Rectangle(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            Rectangle bottomPipeRect = new Rectangle(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
            return birdRect.intersects(topPipeRect) || birdRect.intersects(bottomPipeRect);
        }
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + PIPE_GAP;
        }

        public void update() {
            x -= PIPE_SPEED;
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
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
        game.runTests();
    }
}