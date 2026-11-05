import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;
    private static final int DELAY = 15;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setBackground(Color.BLACK);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 40);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        // Initialize bricks
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 12; col++) {
                bricks.add(new Brick(col * 40 + 30, row * 20 + 50));
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.getX(), brick.getY(), 40, 20);
                g2d.setColor(Color.BLACK);
                g2d.drawRect(brick.getX(), brick.getY(), 40, 20);
            }
        }

        // Draw paddle
        g2d.setColor(Color.BLUE);
        g2d.fillRect(paddle.getX(), paddle.getY(), 100, 10);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(paddle.getX(), paddle.getY(), 100, 10);

        // Draw ball
        g2d.setColor(Color.WHITE);
        g2d.fillOval(ball.getX(), ball.getY(), 20, 20);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(ball.getX(), ball.getY(), 20, 20);

        // Draw score and lives
        g2d.setFont(new Font("Serif", Font.BOLD, 24));
        g2d.setColor(Color.WHITE);
        g2d.drawString("Score: " + score, 20, 25);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 25);
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - 20) {
            ball.bounceHorizontal();
        }
        if (ball.getY() <= 0) {
            ball.bounceVertical();
        }
        if (ball.getY() >= HEIGHT - 20) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }

        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
            }
        }
    }

    public void restartGame() {
        initializeGame();
        timer.start();
    }

    public void runTests() {
        // Placeholder for tests
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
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

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private int x;
        private int y;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= 20;
            }
        }

        public void moveRight() {
            if (x < WIDTH - 100) {
                x += 20;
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

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounceHorizontal() {
            velocityX *= -1;
        }

        public void bounceVertical() {
            velocityY *= -1;
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
            velocityX = 2;
            velocityY = -2;
        }

        public boolean intersects(Brick brick) {
            return new Rectangle(x, y, 20, 20).intersects(new Rectangle(brick.getX(), brick.getY(), 40, 20));
        }

        public boolean intersects(Paddle paddle) {
            return new Rectangle(x, y, 20, 20).intersects(new Rectangle(paddle.getX(), paddle.getY(), 100, 10));
        }
    }
}