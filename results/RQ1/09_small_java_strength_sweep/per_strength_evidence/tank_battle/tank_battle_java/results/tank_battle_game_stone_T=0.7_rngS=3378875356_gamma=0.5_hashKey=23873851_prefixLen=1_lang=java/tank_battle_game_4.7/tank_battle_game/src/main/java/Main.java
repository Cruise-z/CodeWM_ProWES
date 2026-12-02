import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Constructs a new arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;
        private long seed; // Not used but kept for potential future enhancements.

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.winnerId = -1;
            this.seed = 0L;
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public void resetWithSeed(long seed) {
            this.seed = seed;
            reset(); // For this fixture, behaves the same as reset().
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction current = tank.getDirection();
                switch (current) {
                    case NORTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.NORTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case WEST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction current = tank.getDirection();
                switch (current) {
                    case NORTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case WEST:
                        tank.setDirection(Direction.NORTH);
                        break;
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                Direction direction = tank.getDirection();
                int[] newPos = getForwardPosition(x, y, direction);

                if (isValidPosition(newPos[0], newPos[1])) {
                    tank.setPosition(newPos[0], newPos[1]);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                Direction direction = tank.getDirection();
                int[] projectileStart = getForwardPosition(x, y, direction);

                if (isValidPosition(projectileStart[0], projectileStart[1])) {
                    Projectiles projectile = new Projectile(tankId, projectileStart[0], projectileStart[1], direction);
                    projectiles.add(projectile);
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int x = projectile.getX();
                int y = projectile.getY();
                Direction direction = projectile.getDirection();
                int[] newPos = getForwardPosition(x, y, direction);

                if (!isValidPosition(newPos[0], newPos[1])) {
                    continue; // Projectiles are removed after collision with obstacles or boundaries.
                }

                boolean collision = false;
                for (Tank tank : tanks) {
                    if (tank.getX() == newPos[0] && tank.getY() == newPos[1]) {
                        tank.takeDamage(1);
                        if (tank.isAlive() == false) {
                            winnerId = projectile.getOwnerId();
                        }
                        collision = true;
                    }
                }

                if (collision) {
                    continue; // Projectiles are removed after collision with tanks.
                }

                newProjectiles.add(new Projectile(projectile.getOwnerId(), newPos[0], newPos[1], projectile.getDirection()));
            }

            projectiles.clear();
            projectiles.addAll(newProjectiles);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && y >= 0 && x < WIDTH && y < HEIGHT && !isObstacle(x, y) && !collidesWithTank(x, y);
        }

        private boolean collidesWithTank(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y) {
                    return true;
                }
            }
            return false;
        }

        private int[] getForwardPosition(int startX, int startY, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new int[]{startX, startY - 1};
                case EAST:
                    return new int[]{startX + 1, startY};
                case SOUTH:
                    return new int[]{startX, startY + 1};
                case WEST:
                    return new int[]{startX - 1, startY};
                default:
                    throw new IllegalArgumentException("Unexpected direction");
            }
        }

        private Tank getTankById(int id) {
            for (Tank tank : tanks) {
                if (tank.getId() == id) {
                    return tank;
                }
            }
            return null;
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return direction;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void takeDamage(int damage) {
            this.health -= damage;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private final Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.x = x;
            this.y = y;
            this.direction = direction;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}