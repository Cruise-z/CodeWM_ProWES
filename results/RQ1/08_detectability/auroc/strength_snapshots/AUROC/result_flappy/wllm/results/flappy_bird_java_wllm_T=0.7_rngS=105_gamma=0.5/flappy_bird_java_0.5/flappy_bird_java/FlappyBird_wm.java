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
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 30;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 3;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private List<Obstacle> obstacles;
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

        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles = new ArrayList<>();
        score = 0;
        gameRunning = true;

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
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles.clear();
        score = 0;
        gameRunning = true;
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        } else {
            timer.stop();
        }
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Obstacle obstacle : obstacles) {
            obstacle.move();
        }

        if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0 || checkCollisions()) {
            gameRunning = false;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - OBSTACLE_WIDTH) {
            obstacles.add(new Obstacle(WIDTH));
        }

        for (Obstacle obstacle : obstacles) {
            if (obstacle.x + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
                score++;
                break;
            }
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 2 - BIRD_SIZE / 2, birdY, BIRD_SIZE, BIRD_SIZE);

        for (Obstacle obstacle : obstacles) {
            obstacle.draw(g);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY < obstacle.topHeight || birdY + BIRD_SIZE > obstacle.topHeight + OBSTACLE_GAP) {
                if (birdX() > obstacle.x && birdX() < obstacle.x + OBSTACLE_WIDTH) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and runs without crashing
        startGame();
        updateGame();
        renderGame(getGraphics());
        System.out.println("Test completed.");
    }

    private int birdX() {
        return WIDTH / 2 - BIRD_SIZE / 2;
    }

    private static class Obstacle {
        int x;
        int topHeight;

        Obstacle(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP));
        }

        void move() {
            x -= OBSTACLE_SPEED;
        }

        void draw(Graphics g) {
            g.setColor(Color.ORANGE);
            g.fillRect(x, 0, OBSTACLE_WIDTH, topHeight);
            g.fillRect(x, topHeight + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - GROUND_HEIGHT - topHeight - OBSTACLE_GAP);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }
}