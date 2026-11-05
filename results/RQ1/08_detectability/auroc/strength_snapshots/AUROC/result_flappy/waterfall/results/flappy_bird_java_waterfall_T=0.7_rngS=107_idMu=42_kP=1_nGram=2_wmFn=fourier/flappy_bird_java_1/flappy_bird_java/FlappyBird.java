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
    private static final int SPAWN_INTERVAL = 1500;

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
                } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !gameRunning) {
                    restartGame();
                }
            }
        });

        bird = new Bird(WIDTH / 4, HEIGHT / 2);
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = false;

        timer = new Timer(20, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }

    public void startGame() {
        gameRunning = true;
        bird.reset(WIDTH / 4, HEIGHT / 2);
        pipes.clear();
        score = 0;
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    public void updateGame() {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        removeOffScreenPipes();
        spawnPipes();
        if (checkCollisions()) {
            restartGame();
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        g.setColor(Color.YELLOW);
        bird.render(g);

        for (Pipe pipe : pipes) {
            pipe.render(g);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    public void checkCollisions() {
        Rectangle birdRect = bird.getBounds();

        for (Pipe pipe : pipes) {
            if (birdRect.intersects(pipe.getTopBounds()) || birdRect.intersects(pipe.getBottomBounds())) {
                gameRunning = false;
                return;
            }
        }

        if (birdRect.y + BIRD_SIZE > HEIGHT - GROUND_HEIGHT || birdRect.y < 0) {
            gameRunning = false;
        }
    }

    public void restartGame() {
        gameRunning = false;
        timer.stop();
        JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.INFORMATION_MESSAGE);
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the bird can flap and move
        Bird testBird = new Bird(0, 0);
        testBird.flap();
        assert testBird.yVelocity == FLAP_STRENGTH : "Bird flap test failed";

        // Simple test to ensure pipes can be created and moved
        Pipe testPipe = new Pipe(WIDTH, 100);
        testPipe.update();
        assert testPipe.x - PIPE_SPEED == WIDTH - PIPE_SPEED : "Pipe movement test failed";
    }

    private void removeOffScreenPipes() {
        pipes.removeIf(pipe -> pipe.x + PIPE_WIDTH < 0);
    }

    private void spawnPipes() {
        if (System.currentTimeMillis() % SPAWN_INTERVAL == 0) {
            int gapPosition = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + 50;
            pipes.add(new Pipe(WIDTH, gapPosition));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private class Bird {
        int x, y;
        int yVelocity;

        public Bird(int x, int y) {
            this.x = x;
            this.y = y;
            this.yVelocity = 0;
        }

        public void flap() {
            yVelocity = FLAP_STRENGTH;
        }

        public void update() {
            y += yVelocity;
            yVelocity += GRAVITY;
        }

        public void reset(int x, int y) {
            this.x = x;
            this.y = y;
            this.yVelocity = 0;
        }

        public void render(Graphics g) {
            g.fillOval(x, y, BIRD_SIZE, BIRD_SIZE);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BIRD_SIZE, BIRD_SIZE);
        }
    }

    private class Pipe {
        int x, topHeight, bottomHeight;

        public Pipe(int x, int gapPosition) {
            this.x = x;
            this.topHeight = gapPosition - PIPE_GAP / 2;
            this.bottomHeight = HEIGHT - GROUND_HEIGHT - (gapPosition + PIPE_GAP / 2);
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void render(Graphics g) {
            g.setColor(Color.GREEN.darker());
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, HEIGHT - GROUND_HEIGHT - bottomHeight, PIPE_WIDTH, bottomHeight);
        }

        public Rectangle getTopBounds() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }

        public Rectangle getBottomBounds() {
            return new Rectangle(x, HEIGHT - GROUND_HEIGHT - bottomHeight, PIPE_WIDTH, bottomHeight);
        }
    }
}