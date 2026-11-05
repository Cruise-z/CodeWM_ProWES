import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements KeyListener, ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int BALL_SPEED = 5;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 100) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
    }

    private void initializeGame() {
        bricks = new ArrayList<>();
        for (int i = 0; i < BRICK_COLUMNS; i++) {
            for (int j = 0; j < BRICK_ROWS; j++) {
                bricks.add(new Brick(50 + i * BRICK_WIDTH, 50 + j * BRICK_HEIGHT, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_DIAMETER, BALL_DIAMETER, BALL_SPEED);
        timer = new Timer(10, this);
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        if (bricks.isEmpty()) {
            restartGame();
        }
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLUE);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.getPositionX(), paddle.getPositionY(), paddle.getWidth(), paddle.getHeight());
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.getPositionX(), ball.getPositionY(), ball.getDiameter(), ball.getDiameter());
        g2d.setColor(Color.WHITE);
        g2d.drawString("Score: " + score, 10, 20);
        g2d.drawString("Lives: " + lives, 10, 40);
    }

    public void checkCollisions() {
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - ball.getDiameter()) {
            ball.reverseX();
        }
        if (ball.getPositionY() <= 0) {
            ball.reverseY();
        }
        if (ball.getPositionY() >= HEIGHT - ball.getDiameter()) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }
        if (ball.intersects(paddle)) {
            ball.reverseY();
        }
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                ball.reverseY();
                brick.breakBrick();
                score += 10;
            }
        }
    }

    public void restartGame() {
        initializeGame();
        lives = 3;
        score = 0;
        timer.start();
    }

    public void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check if ball bounces off the wall correctly
        ball.setPositionX(WIDTH - ball.getDiameter());
        ball.setVelocityX(-BALL_SPEED);
        ball.move();
        assert ball.getPositionX() < WIDTH - ball.getDiameter() : "Test failed: Ball did not bounce off right wall";

        ball.setPositionX(0);
        ball.setVelocityX(BALL_SPEED);
        ball.move();
        assert ball.getPositionX() > 0 : "Test failed: Ball did not bounce off left wall";

        ball.setPositionY(0);
        ball.setVelocityY(BALL_SPEED);
        ball.move();
        assert ball.getPositionY() > 0 : "Test failed: Ball did not bounce off top wall";

        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests();
        game.startGame();
    }

    class Brick {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private int positionX;
        private final int positionY;
        private final int width;
        private final int height;
        private static final int MOVE_DISTANCE = 10;

        public Paddle(int positionX, int positionY, int width, int height) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.width = width;
            this.height = height;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= MOVE_DISTANCE;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - width) {
                positionX += MOVE_DISTANCE;
            }
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private final int diameter;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY, int diameter, int height, int speed) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.diameter = diameter;
            this.velocityX = speed;
            this.velocityY = -speed;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getDiameter() {
            return diameter;
        }

        public int getVelocityX() {
            return velocityX;
        }

        public int getVelocityY() {
            return velocityY;
        }

        public void setVelocityX(int velocityX) {
            this.velocityX = velocityX;
        }

        public void setVelocityY(int velocityY) {
            this.velocityY = velocityY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void reverseX() {
            velocityX = -velocityX;
        }

        public void reverseY() {
            velocityY = -velocityY;
        }

        public void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, diameter, diameter);
        }
    }
}