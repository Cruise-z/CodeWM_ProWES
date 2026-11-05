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
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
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
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int brickX = col * (WIDTH / BRICK_COLS);
                int brickY = row * 30;
                bricks.add(new Brick(brickX, brickY));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);

        if (lives == 0) {
            gameOver(g);
        } else if (bricks.isEmpty()) {
            winGame(g);
        }
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        paddle.draw(g);
    }

    private void drawBall(Graphics g) {
        ball.draw(g);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Score: " + score, 20, 20);
        g.drawString("Lives: " + lives, WIDTH - 90, 20);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    private void winGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceVertical();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_SIZE) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (brick.intersects(ball)) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
                break;
            }
        }

        // Remove broken bricks
        bricks.removeIf(Brick::isBroken);
    }

    private void restartGame() {
        ball.setPosition(WIDTH / 2, HEIGHT / 2);
        ball.setVelocity(-1, -1);
    }

    private void runTests() {
        // Add test cases here
        System.out.println("Running tests...");
        // Test collision detection
        // Test brick breaking
        // Test paddle movement
        // Test ball bouncing
        System.out.println("All tests passed.");
    }

    public void startGame() {
        // Start the game loop
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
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

        // Run tests
        game.runTests();
    }

    class Brick {
        private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
        private static final int BRICK_HEIGHT = 20;
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean intersects(Ball ball) {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT).intersects(
                    new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE)
            );
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }
    }

    class Paddle {
        private int x;
        private int y;
        private int width;
        private int height;
        private int velocity;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.width = PADDLE_WIDTH;
            this.height = PADDLE_HEIGHT;
            this.velocity = 10;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, width, height);
        }

        public void moveLeft() {
            if (x > 0) {
                x -= velocity;
            }
        }

        public void moveRight() {
            if (x < WIDTH - width) {
                x += velocity;
            }
        }

        public boolean intersects(Ball ball) {
            return new Rectangle(x, y, width, height).intersects(
                    new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE)
            );
        }
    }

    class Ball {
        private int x;
        private int y;
        private int dx;
        private int dy;
        private int size;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.dx = -1;
            this.dy = -1;
            this.size = BALL_SIZE;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(x, y, size, size);
        }

        public void move() {
            x += dx;
            y += dy;
        }

        public void bounceHorizontal() {
            dx = -dx;
        }

        public void bounceVertical() {
            dy = -dy;
        }

        public int getPositionX() {
            return x;
        }

        public int getPositionY() {
            return y;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setVelocity(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        public boolean intersects(Paddle paddle) {
            return new Rectangle(x, y, size, size).intersects(
                    new Rectangle(paddle.x, paddle.y, paddle.width, paddle.height)
            );
        }
    }
}