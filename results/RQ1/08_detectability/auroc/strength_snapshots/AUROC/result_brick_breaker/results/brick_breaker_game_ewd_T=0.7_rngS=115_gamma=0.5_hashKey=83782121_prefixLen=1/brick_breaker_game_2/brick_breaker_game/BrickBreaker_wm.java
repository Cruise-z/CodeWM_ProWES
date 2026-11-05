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

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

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
        bricks.clear();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH, i * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBricks(g);
        paddle.draw(g);
        ball.draw(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            brick.draw(g);
        }
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 25);
        g.drawString("Lives: " + lives, WIDTH - 100, 25);
    }

    public void startGame() {
        initializeBricks();
        paddle.resetPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball.resetPosition(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
        score = 0;
        lives = 3;
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void checkCollisions() {
        if (ball.getY() + ball.getDiameter() >= HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
            }
        }

        if (ball.getX() <= 0 || ball.getX() + ball.getDiameter() >= WIDTH) {
            ball.reverseX();
        }

        if (ball.getY() <= 0) {
            ball.reverseY();
        }

        if (ball.intersects(paddle)) {
            ball.reverseY();
        }

        for (Brick brick : bricks) {
            if (brick.isBroken()) {
                continue;
            }
            if (ball.intersects(brick)) {
                brick.breakBrick();
                ball.reverseY();
                score += 10;
                if (bricks.stream().allMatch(Brick::isBroken)) {
                    timer.stop();
                    JOptionPane.showMessageDialog(this, "You Win! Your Score: " + score, "Victory", JOptionPane.YES_NO_OPTION);
                    restartGame();
                }
            }
        }
    }

    public void drawGame() {
        repaint();
    }

    public void restartGame() {
        int option = JOptionPane.showConfirmDialog(this, "Restart Game?", "Restart", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            startGame();
        } else {
            System.exit(0);
        }
    }

    public void runTests() {
        // Self-testing logic can be added here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        drawGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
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
        private int x;
        private int y;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.RED);
                g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        private int x;
        private int y;
        private static final int SPEED = 10;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (x > 0) {
                x -= SPEED;
            }
        }

        public void moveRight() {
            if (x < WIDTH - PADDLE_WIDTH) {
                x += SPEED;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    class Ball {
        private int x;
        private int y;
        private int velocityX = 2;
        private int velocityY = -2;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, BALL_DIAMETER, BALL_DIAMETER);
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounce() {
            velocityX *= -1;
            velocityY *= -1;
        }

        public void reverseX() {
            velocityX *= -1;
        }

        public void reverseY() {
            velocityY *= -1;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BALL_DIAMETER, BALL_DIAMETER);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getDiameter() {
            return BALL_DIAMETER;
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }
    }
}