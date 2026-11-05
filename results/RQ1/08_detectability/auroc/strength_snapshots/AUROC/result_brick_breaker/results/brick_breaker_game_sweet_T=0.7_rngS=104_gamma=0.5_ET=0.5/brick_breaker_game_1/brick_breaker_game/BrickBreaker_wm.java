import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int DELAY = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        // Initialize bricks
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 10; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 30, row * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g.setColor(Color.BLUE);
        g.fillRect(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g.setColor(Color.GREEN);
        g.fillOval(ball.getX(), ball.getY(), BALL_DIAMETER, BALL_DIAMETER);

        // Draw score and lives
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);

        // Check if game over or won
        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        } else if (bricks.stream().allMatch(Brick::isBroken)) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        paddle.checkBounds(WIDTH);
        ball.checkBounds(WIDTH, HEIGHT);
    }

    private void checkCollisions() {
        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.getBounds().intersects(brick.getBounds())) {
                brick.breakBrick();
                score += 10;
                ball.bounce();
            }
        }

        // Check collision with paddle
        if (ball.getBounds().intersects(paddle.getBounds())) {
            ball.bounce();
        }

        // Check collision with bottom
        if (ball.getY() > HEIGHT) {
            lives--;
            ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            paddle.resetPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        }
    }

    private void restartGame() {
        initializeGame();
        timer.start();
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                paddle.moveLeft();
                break;
            case KeyEvent.VK_RIGHT:
                paddle.moveRight();
                break;
            case KeyEvent.VK_R:
                restartGame();
                break;
            case KeyEvent.VK_T:
                runTests();
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    class Brick {
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private int x;
        private int y;
        private int speed;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.speed = 10;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void moveLeft() {
            x -= speed;
        }

        public void moveRight() {
            x += speed;
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void checkBounds(int width) {
            if (x < 0) {
                x = 0;
            }
            if (x + PADDLE_WIDTH > width) {
                x = width - PADDLE_WIDTH;
            }
        }
    }

    class Ball {
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BALL_DIAMETER, BALL_DIAMETER);
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounce() {
            if (x <= 0 || x >= WIDTH - BALL_DIAMETER) {
                velocityX = -velocityX;
            }
            if (y <= 0) {
                velocityY = -velocityY;
            }
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
            velocityX = 2;
            velocityY = -2;
        }

        public void checkBounds(int width, int height) {
            if (x <= 0 || x >= width - BALL_DIAMETER) {
                velocityX = -velocityX;
            }
            if (y <= 0) {
                velocityY = -velocityY;
            }
            if (y >= height) {
                lives--;
                resetPosition(width / 2, height / 2);
            }
        }
    }
}