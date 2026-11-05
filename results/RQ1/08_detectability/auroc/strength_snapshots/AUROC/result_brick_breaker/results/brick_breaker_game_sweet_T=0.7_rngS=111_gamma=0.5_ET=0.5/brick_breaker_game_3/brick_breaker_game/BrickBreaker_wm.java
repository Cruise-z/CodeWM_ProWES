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
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 20) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;
    private static final int INITIAL_LIVES = 3;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
        frame.addKeyListener(game);
        game.startGame();
    }

    public BrickBreaker() {
        this.score = 0;
        this.lives = INITIAL_LIVES;
        this.bricks = new ArrayList<>();
        this.paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20);
        this.ball = new Ball(WIDTH / 2, HEIGHT / 2, -2, -3);
        this.timer = new Timer(10, this);
    }

    public void startGame() {
        createBricks();
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        if (lives <= 0) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score);
            restartGame();
        }
        if (bricks.isEmpty()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Congratulations! You Win! Your Score: " + score);
            restartGame();
        }
    }

    public void drawGame(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                g.setColor(Color.WHITE);
                g.drawRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT - 20, PADDLE_WIDTH, PADDLE_HEIGHT);

        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.velocityX *= -1;
        }
        if (ball.positionY <= 0) {
            ball.velocityY *= -1;
        }
        if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            ball.resetPosition();
        }

        // Check collision with paddle
        if (ball.positionY + BALL_SIZE >= HEIGHT - PADDLE_HEIGHT - 20 &&
            ball.positionX + BALL_SIZE / 2 >= paddle.positionX &&
            ball.positionX + BALL_SIZE / 2 <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounce();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() &&
                ball.positionX + BALL_SIZE > brick.getX() &&
                ball.positionX < brick.getX() + BRICK_WIDTH &&
                ball.positionY + BALL_SIZE > brick.getY() &&
                ball.positionY < brick.getY() + BRICK_HEIGHT) {
                brick.breakBrick();
                score += 10;
                ball.bounce();
                break;
            }
        }
    }

    public void restartGame() {
        score = 0;
        lives = INITIAL_LIVES;
        createBricks();
        paddle.resetPosition();
        ball.resetPosition();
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
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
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

    private void createBricks() {
        bricks.clear();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 10, row * BRICK_HEIGHT + 50));
            }
        }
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
        private int positionX;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 20;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 20;
            }
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY, int velocityX, int velocityY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce() {
            velocityY *= -1;
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }
    }
}