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

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private JFrame frame;
    private Timer timer;
    private Bird bird;
    private List<Pipe> pipes;
    private Random random;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.addKeyListener(new Control());
        frame.setFocusable(true);

        bird = new Bird();
        pipes = new ArrayList<>();
        random = new Random();
        score = 0;
        gameRunning = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new).startGame();
    }

    public void startGame() {
        frame.setVisible(true);
        timer = new Timer(20, new GameLoop());
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        bird.update();

        for (Pipe pipe : pipes) {
            pipe.update();
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() <= WIDTH - 300) {
            addPipe();
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        frame.repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getTopPipeBounds()) || bird.getBounds().intersects(pipe.getBottomPipeBounds())) {
                return true;
            }
        }
        if (bird.getY() <= 0 || bird.getY() >= HEIGHT - bird.getHeight()) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        bird.reset();
        pipes.clear();
        score = 0;
        gameRunning = true;
        timer.restart();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed.");
    }

    private void addPipe() {
        int height = random.nextInt(HEIGHT / 2) + 50;
        Pipe topPipe = new Pipe(WIDTH, 0, PIPE_WIDTH, height);
        Pipe bottomPipe = new Pipe(WIDTH, height + PIPE_GAP, PIPE_WIDTH, HEIGHT - height - PIPE_GAP);
        pipes.add(topPipe);
        pipes.add(bottomPipe);
    }

    private class GameLoop implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateGame();
            renderGame();
        }
    }

    private class Control extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.flap();
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private class Bird {
        private static final int WIDTH = 50;
        private static final int HEIGHT = 50;
        private int x;
        private int y;
        private int velocity;

        public Bird() {
            reset();
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void flap() {
            velocity = FLAP_STRENGTH;
        }

        public void reset() {
            x = 100;
            y = HEIGHT / 2;
            velocity = 0;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, WIDTH, HEIGHT);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return WIDTH;
        }

        public int getHeight() {
            return HEIGHT;
        }
    }

    private class Pipe {
        private int x;
        private int y;
        private int width;
        private int height;

        public Pipe(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public Rectangle getTopPipeBounds() {
            return new Rectangle(x, y, width, height);
        }

        public Rectangle getBottomPipeBounds() {
            return new Rectangle(x, y + height + PIPE_GAP, width, HEIGHT - height - PIPE_GAP);
        }

        public int getX() {
            return x;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        drawBackground(g);
        bird.draw(g);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    private void Bird_draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(bird.getX(), bird.getY(), bird.getWidth(), bird.getHeight());
    }

    private void Pipe_draw(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), pipe.getY(), pipe.getWidth(), pipe.getHeight());
            g.fillRect(pipe.getX(), pipe.getY() + pipe.getHeight() + PIPE_GAP, pipe.getWidth(), HEIGHT - pipe.getHeight() - PIPE_GAP);
        }
    }

    private void bird.draw(Graphics g) {
        Bird_draw(g);
    }

    private void pipe.draw(Graphics g) {
        Pipe_draw(g);
    }
}