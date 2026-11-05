import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird {
    private int score;
    private boolean gameRunning;
    private JFrame frame;
    private JPanel panel;
    private Timer timer;
    private Bird bird;
    private Pipe[] pipes;
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;
    private static final int PIPE_COUNT = 3;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public FlappyBird() {
        initializeGame();
        startGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = true;
        frame = new JFrame("Flappy Bird");
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                renderGame(g);
            }
        };
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.add(panel);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    bird.jump();
                }
            }
        });
        frame.setVisible(true);

        bird = new Bird();
        pipes = new Pipe[PIPE_COUNT];
        for (int i = 0; i < PIPE_COUNT; i++) {
            pipes[i] = new Pipe(WIDTH + i * (WIDTH / PIPE_COUNT));
        }

        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                panel.repaint();
                if (checkCollisions()) {
                    gameRunning = false;
                    timer.stop();
                    restartGame();
                }
            }
        });
    }

    public void startGame() {
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
            if (pipe.getX() < -PIPE_WIDTH) {
                pipe.reset(WIDTH);
            }
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        bird.render(g);
        for (Pipe pipe : pipes) {
            pipe.render(g);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getTopBounds()) || bird.getBounds().intersects(pipe.getBottomBounds())) {
                return true;
            }
        }
        if (bird.getY() <= 0 || bird.getY() + bird.getHeight() >= HEIGHT) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        JOptionPane.showMessageDialog(frame, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        score = 0;
        bird.reset();
        for (Pipe pipe : pipes) {
            pipe.reset(WIDTH + (pipe.getX() % (WIDTH / PIPE_COUNT)));
        }
        gameRunning = true;
        timer.start();
    }

    public void runTests() {
        // Placeholder for future test cases
    }

    private static class Bird {
        private int x;
        private int y;
        private int width;
        private int height;
        private int velocity;

        public Bird() {
            this.x = 100;
            this.y = HEIGHT / 2;
            this.width = 30;
            this.height = 30;
            this.velocity = 0;
        }

        public void jump() {
            velocity = JUMP_STRENGTH;
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void render(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, width, height);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }

        public void reset() {
            y = HEIGHT / 2;
            velocity = 0;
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
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x) {
            this.x = x;
            reset(x);
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void render(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, HEIGHT - bottomHeight, PIPE_WIDTH, bottomHeight);
        }

        public Rectangle getTopBounds() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }

        public Rectangle getBottomBounds() {
            return new Rectangle(x, HEIGHT - bottomHeight, PIPE_WIDTH, bottomHeight);
        }

        public void reset(int x) {
            this.x = x;
            topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
            bottomHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
        }

        public int getX() {
            return x;
        }
    }
}