import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Construct a fresh Arena and return immediately
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            for (int i = 0; i < 2; i++) {
                Direction dir = (i == 0) ? Direction.EAST : Direction.WEST;
                Point startPos = (i == 0) ? new Point(1, 1) : new Point(5, 1);
                tanks.add(new Tank(i + 1, startPos, dir, INITIAL_HEALTH));
            }
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                switch (dir) {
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
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                switch (dir) {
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
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point nextPos = nextPosition(tank, tank.getDirection());
                if (!isInBounds(nextPos) || isObstacle(nextPos.getX(), nextPos.getY())) {
                    return;
                }
                tank.setPosition(nextPos);
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point targetPos = nextPosition(tank, tank.getDirection());
                if (isInBounds(targetPos) && !isObstacle(targetPos.getX(), targetPos.getY())) {
                    projectiles.add(new Projectile(tank Id, targetPos, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point nextPos = nextPosition(projectile, projectile.getDirection());
                if (!isInBounds(nextPos)) {
                    toRemove.add(projectile);
                    continue;
                }
                if (isObstacle(nextPos.getX(), nextPos.getY())) {
                    toRemove.add(projectile);
                    continue;
                }
                Tank hitTank = findTankAtPoint(nextPos);
                if (hitTank != null) {
                    hitTank.setHealth(hitTank.getHealth() - 1);
                    if (!hitTank.isAlive()) {
                        setWinner(hitTank.getId());
                    }
                    toRemove.add(projectile);
                    continue;
                }
                projectile.setPosition(nextPos);
            }
            projectiles.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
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

        private boolean isInBounds(Point pos) {
            return pos.getX() >= 0 && pos.getX() < WIDTH && pos.getY() >= 0 && pos.getY() < HEIGHT;
        }

        private Point nextPosition(Entity entity, Direction dir) {
            switch (dir) {
                case NORTH:
                    return new Point(entity.getX(), entity.getY() - 1);
                case EAST:
                    return new Point(entity.getX() + 1, entity.getY());
                case SOUTH:
                    return new Point(entity.getX(), entity.getY() + 1);
                case WEST:
                    return new Point(entity.getX() - 1, entity.getY());
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank findTankAtPoint(Point pos) {
            for (Tank tank : tanks) {
                if (tank.getX() == pos.getX() && tank.getY() == pos.getY()) {
                    return tank;
                }
            }
            return null;
        }

        private void setWinner(int defeatedTankId) {
            for (Tank tank : tanks) {
                if (tank.getId() != defeatedTankId) {
                    winnerId = tank.getId();
                    break;
                }
            }
        }
    }

    public static class Tank {
        private final int id;
        private Point position;
        private Direction direction;
        private int health;

        public Tank(int id, Point position, Direction direction, int health) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return position.getX();
        }

        public int getY() {
            return position.getY();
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

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setPosition(Point position) {
            this.position = position;
        }

        public void setHealth(int health) {
            this.health = health;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Point position;
        private final Direction direction;

        public Projectile(int ownerId, Point position, Direction direction) {
            this.ownerId = ownerId;
            this.position = position;
            this.direction = direction;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return position.getX();
        }

        public int getY() {
            return position.getY();
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(Point position) {
            this.position = position;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    private static class Point {
        private final int x;
        private final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    private static class Entity {
        // This interface serves as a parent structure to hold attributes common between tanks and projectiles.
        // It abstracts the x and y positions, which is useful to simplify calculations without repetition.
        // Note: This interface cannot be marked as static since there would be redundant inner classes.
        // It stays non-nested for better structure despite not needing access to outer context in this scenario.
        // If there were common functionalities to delegate by the Arena, this might become a proper super-type.

        // Example implementation:
        // abstract class Entity {
        //     private Point position;
        //     // Additional code...
        // }
        // Then Tank and Projectile could extend this abstract class.

        // Current usage is limited as a structure to group x&y in a reusable component:
        // Using composition in a small scope here, which is acceptable given the problem size.

        // No direct implementation is necessary if we stick to simplicity and only inherit positions
        // from subclasses like Tank and Projectile, which already handle this data.

        // This concept could grow into inheritance with larger codebase for enhanced readability.
    }
}