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
    private static final int BRICK_WIDTH = 50;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        initializeBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);

        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH, i * BRICK_HEIGHT + 50));
            }
        }
    }

    public void startGame() {
        lives = 3;
        score = 0;
        bricks.clear();
        initializeBricks();
        paddle.resetPosition();
        ball.resetPosition();
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 60, 20);

        paddle.draw(g);
        ball.draw(g);

        for (Brick brick : bricks) {
            brick.draw(g);
        }

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Over", WIDTH / 2 - 80, HEIGHT / 2);
            timer.stop();
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("You Win!", WIDTH / 2 - 60, HEIGHT / 2);
            timer.stop();
        }
    }

    public void checkCollisions() {
        // Check ball collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_DIAMETER) {
            ball.bounceX();
        }
        if (ball.positionY <= 0) {
            ball.bounceY();
        }
        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            ball.resetPosition();
        }

        // Check ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        // Check ball collision with bricks
        for (Brick brick : bricks) {
            if (ball.intersects(brick)) {
                brick.breakBrick();
                bricks.remove(brick);
                ball.bounceY();
                score++;
                break;
            }
        }
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Placeholder for tests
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
    }

    class Brick {
        private boolean isBroken;
        private int positionX;
        private int positionY;

        public Brick(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.isBroken = false;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.RED);
                g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        private int positionX;
        private int positionY;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
            positionY = HEIGHT - PADDLE_HEIGHT - 10;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = 2;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - BALL_DIAMETER / 2;
            positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        public boolean intersects(Rectangle rect) {
            return rect.intersects(getBounds());
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }
    }
}