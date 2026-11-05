package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 50;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;
    private static final int PIPE_SPAWN_INTERVAL = 100;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new ControlAdapter());
        resetGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
    }

    public void startGame() {
        gameRunning = true;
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
        removeOffScreenPipes();
        addNewPipes();
        if (checkCollisions()) {
            restartGame();
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        bird.draw(g);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        drawGround(g);
        drawScore(g);
    }

    public void checkCollisions() {
        if (bird.y >= HEIGHT - GROUND_HEIGHT || bird.y <= 0) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getTopPipeBounds()) ||
                bird.getBounds().intersects(pipe.getBottomPipeBounds())) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        gameRunning = false;
        timer.stop();
        resetGame();
        startGame();
    }

    public void runTests() {
        // Implement self-test suite here
        System.out.println("Running tests...");
        // Example test: Check initial bird position
        assert bird.x == 100 : "Initial bird x position is incorrect";
        assert bird.y == HEIGHT / 2 : "Initial bird y position is incorrect";
        System.out.println("All tests passed.");
    }

    private void resetGame() {
        score = 0;
        bird = new Bird();
        pipes = new ArrayList<>();
        timer = new Timer(20, this);
    }

    private void removeOffScreenPipes() {
        pipes.removeIf(pipe -> pipe.x < -PIPE_WIDTH);
    }

    private void addNewPipes() {
        if (timer.getDelay() % PIPE_SPAWN_INTERVAL == 0) {
            int randomHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP - 50)) + 50;
            pipes.add(new Pipe(randomHeight));
        }
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private class Bird {
        int x;
        int y;
        int velocity;

        Bird() {
            this.x = 100;
            this.y = HEIGHT / 2;
            this.velocity = 0;
        }

        void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        void flap() {
            velocity = FLAP_STRENGTH;
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, BIRD_SIZE, BIRD_SIZE);
        }

        void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, BIRD_SIZE, BIRD_SIZE);
        }
    }

    private class Pipe {
        int x;
        int topHeight;
        int bottomHeight;

        Pipe(int topHeight) {
            this.x = WIDTH;
            this.topHeight = topHeight;
            this.bottomHeight = HEIGHT - GROUND_HEIGHT - topHeight - PIPE_GAP;
        }

        void update() {
            x -= PIPE_SPEED;
        }

        Rectangle getTopPipeBounds() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }

        Rectangle getBottomPipeBounds() {
            return new Rectangle(x, topHeight + PIPE_GAP, PIPE_WIDTH, bottomHeight);
        }

        void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, topHeight + PIPE_GAP, PIPE_WIDTH, bottomHeight);
        }
    }

    private class ControlAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.flap();
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }
}