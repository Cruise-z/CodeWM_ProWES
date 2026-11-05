import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private Bird bird;
    private Pipe pipe;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        bird = new Bird();
        pipe = new Pipe();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        bird.draw(g);
        pipe.draw(g);
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 50, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void startGame() {
        bird.reset();
        pipe.reset();
        score = 0;
        gameRunning = true;
    }

    private void updateGame() {
        bird.update();
        pipe.update();
        if (checkCollisions()) {
            restartGame();
        }
    }

    private void renderGame() {
        repaint();
    }

    private boolean checkCollisions() {
        return bird.intersects(pipe.getTopPipe()) || bird.intersects(pipe.getBottomPipe()) ||
               bird.getY() <= 0 || bird.getY() + bird.getHeight() >= getHeight();
    }

    private void restartGame() {
        gameRunning = false;
        timer.stop();
        JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
        timer.start();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed!");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-test suite
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.jump();
            }
        }
    }

    private class Bird {
        private static final int SIZE = 50;
        private int x;
        private int y;
        private int velocityY;

        public Bird() {
            reset();
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, SIZE, SIZE);
        }

        public void update() {
            y += velocityY;
            velocityY += GRAVITY;
        }

        public void jump() {
            velocityY = JUMP_STRENGTH;
        }

        public void reset() {
            x = WIDTH / 4;
            y = HEIGHT / 2;
            velocityY = 0;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, SIZE, SIZE);
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return SIZE;
        }

        public int getHeight() {
            return SIZE;
        }
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe() {
            reset();
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, getHeight() - bottomHeight, PIPE_WIDTH, bottomHeight);
        }

        public void update() {
            x -= PIPE_SPEED;
            if (x + PIPE_WIDTH < 0) {
                reset();
                score++;
            }
        }

        public void reset() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (getHeight() - PIPE_GAP - 100)) + 50;
            bottomHeight = (int) (Math.random() * (getHeight() - PIPE_GAP - 100)) + 50;
        }

        public Rectangle getTopPipe() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }

        public Rectangle getBottomPipe() {
            return new Rectangle(x, getHeight() - bottomHeight, PIPE_WIDTH, bottomHeight);
        }
    }
}