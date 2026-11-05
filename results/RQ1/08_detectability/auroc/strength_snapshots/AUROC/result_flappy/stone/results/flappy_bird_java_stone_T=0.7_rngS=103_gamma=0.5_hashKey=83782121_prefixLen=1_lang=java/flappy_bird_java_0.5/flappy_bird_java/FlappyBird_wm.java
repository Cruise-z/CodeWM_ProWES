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
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    bird.flap();
                }
            }
        });

        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = true;
        bird = new Bird(WIDTH / 4, HEIGHT / 2);
        pipes = new ArrayList<>();
        pipes.add(new Pipe(WIDTH));
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        bird.draw(g);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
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
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
            if (pipe.getX() + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                pipes.add(new Pipe(WIDTH));
                score++;
            }
            if (checkCollisions(pipe)) {
                gameRunning = false;
                timer.stop();
            }
        }
    }

    private boolean checkCollisions(Pipe pipe) {
        return bird.intersects(pipe.getTopPipe()) || bird.intersects(pipe.getBottomPipe())
                || bird.getY() >= HEIGHT - GROUND_HEIGHT || bird.getY() <= 0;
    }

    private void restartGame() {
        initializeGame();
    }

    private void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check if bird flaps correctly
        bird.setY(HEIGHT / 2);
        bird.flap();
        assert bird.getY() == HEIGHT / 2 + FLAP_STRENGTH : "Bird flap test failed";
        System.out.println("All tests passed.");
    }

    public void startGame() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlappyBird game = new FlappyBird();
            game.startGame();
            game.runTests();
        });
    }

    private static class Bird {
        private int x, y;
        private int velocity;

        Bird(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocity = 0;
        }

        void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        void flap() {
            velocity = FLAP_STRENGTH;
        }

        void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillRect(x, y, BIRD_WIDTH, BIRD_HEIGHT);
        }

        boolean intersects(Rectangle rect) {
            return rect.intersects(x, y, BIRD_WIDTH, BIRD_HEIGHT);
        }

        int getX() {
            return x;
        }

        int getY() {
            return y;
        }

        void setY(int y) {
            this.y = y;
        }
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        Pipe(int x) {
            this.x = x;
            topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP - 50)) + 50;
            bottomHeight = HEIGHT - GROUND_HEIGHT - topHeight - PIPE_GAP;
        }

        void update() {
            x -= PIPE_SPEED;
        }

        void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, topHeight + PIPE_GAP, PIPE_WIDTH, bottomHeight);
        }

        Rectangle getTopPipe() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }

        Rectangle getBottomPipe() {
            return new Rectangle(x, topHeight + PIPE_GAP, PIPE_WIDTH, bottomHeight);
        }

        int getX() {
            return x;
        }
    }
}