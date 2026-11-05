import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 30;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 3;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int birdVelocity;
    private int score;
    private boolean gameRunning;
    private Obstacle[] obstacles;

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
        score = 0;
        gameRunning = true;
        obstacles = new Obstacle[3];
        for (int i = 0; i < obstacles.length; i++) {
            obstacles[i] = new Obstacle(WIDTH + i * (WIDTH / obstacles.length));
        }

        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        initGame();
        repaint();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Obstacle obstacle : obstacles) {
            obstacle.move();
            if (obstacle.getX() < -OBSTACLE_WIDTH) {
                obstacle.reset(WIDTH);
            }
            if (checkCollision(obstacle)) {
                gameRunning = false;
                timer.stop();
            }
            if (obstacle.getX() == birdX) {
                score++;
            }
        }

        if (birdY + BIRD_SIZE > HEIGHT - GROUND_HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    private boolean checkCollision(Obstacle obstacle) {
        int obstacleTop = obstacle.getY();
        int obstacleBottom = obstacleTop + obstacle.getHeight();

        return birdX + BIRD_SIZE > obstacle.getX() && birdX < obstacle.getX() + OBSTACLE_WIDTH &&
               (birdY < obstacleTop || birdY + BIRD_SIZE > obstacleBottom);
    }

    public void restartGame() {
        initGame();
        repaint();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawBackground(g);
        drawBird(g);
        drawObstacles(g);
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
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.ORANGE);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getY());
            g.fillRect(obstacle.getX(), obstacle.getY() + obstacle.getHeight(), OBSTACLE_WIDTH, HEIGHT);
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
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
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

    private static class Obstacle {
        private int x;
        private int height;

        public Obstacle(int x) {
            this.x = x;
            reset(x);
        }

        public void move() {
            x -= OBSTACLE_SPEED;
        }

        public void reset(int newX) {
            x = newX;
            height = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP)) + 50;
        }

        public int getX() {
            return x;
        }

        public int getHeight() {
            return height;
        }
    }
}