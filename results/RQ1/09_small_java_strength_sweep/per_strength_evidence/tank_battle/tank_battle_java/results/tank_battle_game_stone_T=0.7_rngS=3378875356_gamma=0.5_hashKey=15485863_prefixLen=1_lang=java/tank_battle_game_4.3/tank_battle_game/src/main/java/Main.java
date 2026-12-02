import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});

        private Tank tank1;
        private Tank tank2;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L); // Use a default seed for reset
        }

        public void resetWithSeed(long seed) {
            tank1 = new Tank(1, 1, 0, 2); // id, x, direction (EAST), health
            tank2 = new Tank(2, 5, 2, 2); // id, x, direction (WEST), health
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            getTankById(tankId).turn(Direction.LEFT);
        }

        public void turnRight(int tankId) {
            getTankById(tankId).turn(Direction.RIGHT);
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            int[] nextPosition = getNextPosition(tank);
            if (!isObstacle(nextPosition[0], nextPosition[1])) {
                tank.setPosition(nextPosition[0], nextPosition[1]);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            int[] nextPosition = getNextPosition(tank);
            if (!isObstacle(nextPosition[0], nextPosition[1])) {
                projectiles.add(new Projectile(tank.getId(), nextPosition[0], nextPosition[1], tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int[] nextPosition = getNextProjectilePosition(projectile);
                if (!isObstacle(nextPosition[0], nextPosition[1])) {
                    if (collidesWithTank(nextPosition, projectile)) {
                        int tankId = projectile.getOwnerId();
                        int targetId = (tankId == 1) ? 2 : 1;
                        Tank targetTank = getTankById(targetId);
                        targetTank.takeDamage(1);
                        if (!targetTank.isAlive()) {
                            winnerId = tankId;
                        }
                    } else if (nextPosition[0] >= 0 && nextPosition[0] < ARENA_WIDTH && nextPosition[1] >= 0 && nextPosition[1] < ARENA_HEIGHT) {
                        newProjectiles.add(new Projectile(projectile.getOwnerId(), nextPosition[0], nextPosition[1], projectile.getDirection()));
                    }
                }
            }
            projectiles = newProjectiles;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(List.of(tank1, tank2));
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

        private Tank getTankById(int tankId) {
            if (tankId == 1) {
                return tank1;
            } else if (tankId == 2) {
                return tank2;
            } else {
                throw new IllegalArgumentException("Invalid tank ID");
            }
        }

        private int[] getNextPosition(Tank tank) {
            int[] position = new int[]{tank.getX(), tank.getY()};
            int[] delta = directionToDelta(tank.getDirection());
            position[0] += delta[0];
            position[1] += delta[1];
            return position;
        }

        private int[] getNextProjectilePosition(Projectile projectile) {
            int[] position = new int[]{projectile.getX(), projectile.getY()};
            int[] delta = directionToDelta(projectile.getDirection());
            position[0] += delta[0];
            position[1] += delta[1];
            return position;
        }

        private boolean collidesWithTank(int[] position, Projectile projectile) {
            for (Tank tank : getTanks()) {
                if (tank.getId() != projectile.getOwnerId() && tank.getX() == position[0] && tank.getY() == position[1]) {
                    return true;
                }
            }
            return false;
        }

        private int[] directionToDelta(Direction direction) {
            switch (direction) {
                case NORTH:
                    return new int[]{0, -1};
                case EAST:
                    return new int[]{1, 0};
                case SOUTH:
                    return new int[]{0, 1};
                case WEST:
                    return new int[]{-1, 0};
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private int direction; // Using int for direction: 0 - EAST, 1 - SOUTH, 2 - WEST, 3 - NORTH
        private int health;

        public Tank(int id, int x, int direction, int health) {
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
            return Direction.values()[direction];
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void turn(Turn turn) {
            switch (turn) {
                case LEFT:
                    direction = (direction + 3) % 4;
                    break;
                case RIGHT:
                    direction = (direction + 1) % 4;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown turn direction");
            }
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void takeDamage(int amount) {
            health -= amount;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private final int x;
        private final int y;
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
        EAST,
        SOUTH,
        WEST,
        NORTH
    }

    private enum Turn {
        LEFT,
        RIGHT
    }
}