import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private JFrame frame;
    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private Pipe pipe;

    public FlappyBird() {
        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.addKeyListener(new ControlAdapter());
        frame.setFocusable(true);
        frame.setLayout(null);

        bird = new Bird();
        pipe = new Pipe();

        timer = new Timer(20, new GameLoopListener());
        score = 0;
        gameRunning = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public void startGame() {
        frame.setVisible(true);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }
        bird.update();
        pipe.update();
        if (checkCollisions()) {
            restartGame();
        }
    }

    public void renderGame() {
        frame.getContentPane().removeAll();
        frame.getContentPane().add(new GamePanel());
        frame.revalidate();
        frame.repaint();
    }

    public boolean checkCollisions() {
        return bird.collidesWith(pipe);
    }

    public void restartGame() {
        bird.reset();
        pipe.reset();
        score = 0;
    }

    public void runTests() {
        // Self-test suite can be implemented here
    }

    private class Bird {
        private static final int SIZE = 30;
        private int x;
        private int y;
        private int velocityY;

        public Bird() {
            reset();
        }

        public void update() {
            y += velocityY;
            velocityY += GRAVITY;
            if (y < 0) {
                y = 0;
                velocityY = 0;
            } else if (y > HEIGHT - SIZE) {
                y = HEIGHT - SIZE;
                velocityY = 0;
            }
        }

        public void jump() {
            velocityY = JUMP_STRENGTH;
        }

        public boolean collidesWith(Pipe pipe) {
            Rectangle birdRect = new Rectangle(x, y, SIZE, SIZE);
            Rectangle upperPipeRect = new Rectangle(pipe.getX(), 0, PIPE_WIDTH, pipe.getY());
            Rectangle lowerPipeRect = new Rectangle(pipe.getX(), pipe.getY() + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getY() - PIPE_GAP);
            return birdRect.intersects(upperPipeRect) || birdRect.intersects(lowerPipeRect);
        }

        public void reset() {
            x = WIDTH / 4;
            y = HEIGHT / 2;
            velocityY = 0;
        }
    }

    private class Pipe {
        private static final int MIN_HEIGHT = 100;
        private static final int MAX_HEIGHT = HEIGHT - MIN_HEIGHT - PIPE_GAP;
        private int x;
        private int y;

        public Pipe() {
            reset();
        }

        public void update() {
            x -= PIPE_SPEED;
            if (x + PIPE_WIDTH < 0) {
                reset();
                score++;
            }
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void reset() {
            x = WIDTH;
            y = MIN_HEIGHT + (int) (Math.random() * (MAX_HEIGHT - MIN_HEIGHT));
        }
    }

    private class GameLoopListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateGame();
            renderGame();
        }
    }

    private class ControlAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.jump();
            }
        }
    }

    private class GamePanel extends JPanel {
        public GamePanel() {
            setPreferredSize(new Dimension(WIDTH, HEIGHT));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawBackground(g);
            drawBird(g);
            drawPipes(g);
            drawScore(g);
        }

        private void drawBackground(Graphics g) {
            g.setColor(Color.CYAN);
            g.fillRect(0, 0, WIDTH, HEIGHT);
            g.setColor(Color.GREEN);
            g.fillRect(0, HEIGHT - 100, WIDTH, 100);
        }

        private void drawBird(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(bird.x, bird.y, Bird.SIZE, Bird.SIZE);
        }

        private void drawPipes(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getY());
            g.fillRect(pipe.getX(), pipe.getY() + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getY() - PIPE_GAP);
        }

        private void drawScore(Graphics g) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Score: " + score, 10, 30);
        }
    }
}