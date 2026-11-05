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
    private boolean inGame;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        addKeyListener(this);
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle();
        ball = new Ball();

        createBricks();
        timer = new Timer(DELAY, this);
        timer.start();
        inGame = true;
    }

    private void createBricks() {
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 10; col++) {
                int x = col * (BRICK_WIDTH + 5) + 30;
                int y = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (inGame) {
            drawObjects(g);
        } else {
            gameOver(g);
        }
    }

    private void drawObjects(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.getX(), getHeight() - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.getX(), ball.getY(), BALL_DIAMETER, BALL_DIAMETER);

        // Draw score and lives
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Verdana", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 30, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);

        Toolkit.getDefaultToolkit().sync();
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
        }
        repaint();
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
        if (lives == 0) {
            inGame = false;
            timer.stop();
        }
    }

    private void checkCollisions() {
        if (ball.getY() <= 0) {
            ball.setVelocityY(-ball.getVelocityY());
        }

        if (ball.getX() <= 0 || ball.getX() >= WIDTH - BALL_DIAMETER) {
            ball.setVelocityX(-ball.getVelocityX());
        }

        if (ball.intersects(paddle.getBounds())) {
            ball.setVelocityY(-ball.getVelocityY());
        }

        for (Brick brick : bricks) {
            if (brick.intersects(ball.getBounds()) && !brick.isBroken()) {
                brick.breakBrick();
                ball.bounce();
                score += 10;
            }
        }

        if (ball.getY() >= HEIGHT - BALL_DIAMETER) {
            lives--;
            ball.resetPosition();
        }
    }

    public void startGame() {
        initGame();
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        createBricks();
        paddle.resetPosition();
        ball.resetPosition();
        inGame = true;
        timer.start();
    }

    public void runTests() {
        // Implement self-tests here
        System.out.println("Running tests...");
        // Example test: Check initial number of bricks
        assert bricks.size() == 50 : "Initial number of bricks should be 50";
        // Add more tests as needed
        System.out.println("All tests passed.");
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }

        if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }

        if (key == KeyEvent.VK_SPACE && !inGame) {
            restartGame();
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
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run tests on startup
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

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        private int x;
        private int y;

        public Paddle() {
            x = (WIDTH - PADDLE_WIDTH) / 2;
            y = HEIGHT - PADDLE_HEIGHT - 10;
        }

        public int getX() {
            return x;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= 20;
            }
        }

        public void moveRight() {
            if (x < WIDTH - PADDLE_WIDTH) {
                x += 20;
            }
        }

        public void resetPosition() {
            x = (WIDTH - PADDLE_WIDTH) / 2;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    class Ball {
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;

        public Ball() {
            x = WIDTH / 2 - BALL_DIAMETER / 2;
            y = HEIGHT / 2 - BALL_DIAMETER / 2;
            velocityX = 2;
            velocityY = -2;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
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
            x += velocityX;
            y += velocityY;
        }

        public void bounce() {
            velocityY = -velocityY;
        }

        public void resetPosition() {
            x = WIDTH / 2 - BALL_DIAMETER / 2;
            y = HEIGHT / 2 - BALL_DIAMETER / 2;
            velocityX = 2;
            velocityY = -2;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BALL_DIAMETER, BALL_DIAMETER);
        }
    }
}