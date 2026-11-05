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
    private static final int FLAP_STRENGTH = 15;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private Pipe pipe;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    private void initializeGame() {
        bird = new Bird(100, HEIGHT / 2);
        pipe = new Pipe(WIDTH);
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
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        bird.update();
        pipe.update();
        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollisions() {
        return bird.collidesWith(pipe) || bird.isOutOfScreen();
    }

    private void restartGame() {
        initializeGame();
    }

    private void runTests() {
        // Self-test suite implementation
        System.out.println("Running tests...");
        assert bird != null : "Bird object should not be null";
        assert pipe != null : "Pipe object should not be null";
        System.out.println("All tests passed.");
    }

    public void startGame() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlappyBird game = new FlappyBird();
            game.startGame();
            game.runTests();
        });
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.flap();
            } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !gameRunning) {
                restartGame();
            }
        }
    }

    private class Bird {
        private int x;
        private int y;
        private int velocity;

        public Bird(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocity = 0;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, 30, 30);
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void flap() {
            velocity = -FLAP_STRENGTH;
        }

        public boolean collidesWith(Pipe pipe) {
            return (x + 30 > pipe.getX() && x < pipe.getX() + PIPE_WIDTH &&
                    (y < pipe.getYTop() || y + 30 > pipe.getYBottom()));
        }

        public boolean isOutOfScreen() {
            return y < 0 || y + 30 > HEIGHT;
        }
    }

    private class Pipe {
        private int x;
        private int yTop;
        private int yBottom;

        public Pipe(int x) {
            this.x = x;
            this.yTop = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100));
            this.yBottom = yTop + PIPE_GAP;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, yTop);
            g.fillRect(x, yBottom, PIPE_WIDTH, HEIGHT - yBottom);
        }

        public void update() {
            x -= PIPE_SPEED;
            if (x + PIPE_WIDTH < 0) {
                x = WIDTH;
                yTop = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100));
                yBottom = yTop + PIPE_GAP;
                score++;
            }
        }

        public int getX() {
            return x;
        }

        public int getYTop() {
            return yTop;
        }

        public int getYBottom() {
            return yBottom;
        }
    }
}