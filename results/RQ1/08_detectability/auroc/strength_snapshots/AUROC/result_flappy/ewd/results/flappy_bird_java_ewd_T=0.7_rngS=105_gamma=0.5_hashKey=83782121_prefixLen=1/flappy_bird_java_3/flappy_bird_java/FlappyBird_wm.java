import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Timer;
import java.util.TimerTask;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;

    private Timer timer;
    private boolean gameRunning;
    private int score;
    private Bird bird;
    private Obstacle obstacle;

    public FlappyBird() {
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        addMouseListener(new MyMouseAdapter());
        initializeGame();
    }

    private void initializeGame() {
        bird = new Bird(WIDTH / 4, HEIGHT / 2);
        obstacle = new Obstacle(WIDTH, OBSTACLE_HEIGHT, OBSTACLE_GAP);
        score = 0;
        gameRunning = true;
        timer = new Timer();
        timer.scheduleAtFixedRate(new ScheduleTask(), 0, 16); // Approximately 60 FPS
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        bird.draw(g);
        obstacle.draw(g);
        g.drawString("Score: " + score, 10, 20);
    }

    private void updateGame() {
        if (!gameRunning) return;
        bird.update();
        obstacle.update();
        if (checkCollisions()) {
            gameRunning = false;
            timer.cancel();
        }
    }

    private boolean checkCollisions() {
        return bird.collidesWith(obstacle) || bird.isOutOfScreen(HEIGHT);
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    private void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests(); // Run tests after setting up the frame
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.jump();
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private class MyMouseAdapter extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            if (gameRunning) {
                bird.jump();
            } else {
                restartGame();
            }
        }
    }

    private class ScheduleTask extends TimerTask {
        @Override
        public void run() {
            if (gameRunning) {
                updateGame();
                repaint();
            }
        }
    }

    private static class Bird {
        private int x;
        private int y;
        private int velocity;

        public Bird(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocity = 0;
        }

        public void draw(Graphics g) {
            g.fillOval(x, y, 30, 30); // Simple bird representation
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void jump() {
            velocity = JUMP_STRENGTH;
        }

        public boolean collidesWith(Obstacle obstacle) {
            return x < obstacle.getX() + OBSTACLE_WIDTH &&
                   x + 30 > obstacle.getX() &&
                   (y < obstacle.getTopHeight() || y + 30 > obstacle.getBottomY());
        }

        public boolean isOutOfScreen(int screenHeight) {
            return y > screenHeight || y < 0;
        }
    }

    private static class Obstacle {
        private int x;
        private int topHeight;
        private int bottomHeight;
        private final int gap;

        public Obstacle(int x, int height, int gap) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - height - gap));
            this.bottomHeight = topHeight + height + gap;
            this.gap = gap;
        }

        public void draw(Graphics g) {
            g.fillRect(x, 0, OBSTACLE_WIDTH, topHeight);
            g.fillRect(x, bottomHeight, OBSTACLE_WIDTH, HEIGHT - bottomHeight);
        }

        public void update() {
            x -= OBSTACLE_SPEED;
            if (x + OBSTACLE_WIDTH < 0) {
                reset();
            }
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomY() {
            return bottomHeight;
        }

        private void reset() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - gap));
            bottomHeight = topHeight + OBSTACLE_HEIGHT + gap;
        }
    }
}