import org.junit.platform.commons.util.PreconditionViolationException;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Arena unusedArena = new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final List<Point> OBSTACLE_LIST = List.of(
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
        );
        
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L); // Seed is ignored for this fixture
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, 2));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, 2));
            projectiles = new ArrayList<>();
            winnerId = null;
        }

        public void turnLeft(int tankId) {
            getTank(tankId).turn(Direction.LEFT);
        }

        public void turnRight(int tankId) {
            getTank(tankId).turn(Direction.RIGHT);
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            Point newPosition = getNextPosition(tank);
            if (!isObstacle(newPosition.getX(), newPosition.getY())
                    && isValidBoundary(newPosition.getX(), newPosition.getY())) {
                tank.setPosition(newPosition);
            }
        }

        public void fire(int tankId) {
            Point newPosition = getNextProjectilePosition(getTank(tankId).getPosition(), 
                                                         getTank(tankId).getDirection());
            if (!isObstacle(newPosition.getX(), newPosition.getY())
                    && isValidBoundary(newPosition.getX(), newPosition.getY())) {
                projectiles.add(new Projectile(getTank(tankId).getId(), 
                                               newPosition, 
                                               getTank(tankId).getDirection()));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>(projectiles);

            for (Projectile projectile : newProjectiles) {
                Point newPosition = getNextProjectilePosition(projectile.getPosition(),
                                                             projectile.getDirection());
                if (isValidBoundary(newPosition.getX(), newPosition.getY())
                        && !isObstacle(newPosition.getX(), newPosition.getY())
                        && !collidedWithTank(newPosition, projectile)) {
                    projectile.setPosition(newPosition);
                } else {
                    projectiles.remove(projectile);
                }
            }

            checkWinner();
        }

        private boolean collidedWithTank(Point projectilePosition, Projectile projectile) {
            for (Tank tank : tanks) {
                if (projectilePosition.distance(tank.getPosition()) == 0 && projectile.ownerId != tank.getId()) {
                    tank.applyDamage(1);
                    if (!tank.isAlive()) {
                        winnerId = projectile.ownerId;
                        tanks.remove(tank);
                        break;
                    }
                    return true;
                }
            }
            return false;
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
            throw new IllegalArgumentException("Tank ID not found");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return tanks.size() == 1 ? tanks.get(0).getId() : -1;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLE_LIST.contains(new Point(x, y));
        }

        private Point getNextProjectilePosition(Point currentPosition, Direction currentDirection) {
            switch (currentDirection) {
                case NORTH:
                    return new Point(currentPosition.getX(), currentPosition.getY() - 1);
                case EAST:
                    return new Point(currentPosition.getX() + 1, currentPosition.getY());
                case SOUTH:
                    return new Point(currentPosition.getX(), currentPosition.getY() + 1);
                case WEST:
                    return new Point(currentPosition.getX() - 1, currentPosition.getY());
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
        }

        private Point getNextPosition(Tank tank) {
            return getNextProjectilePosition(tank.getPosition(), tank.getDirection());
        }

        private boolean isValidBoundary(double x, double y) {
            return !(x < 0 || y < 0 || x >= ARENA_WIDTH || y >= ARENA_HEIGHT);
        }

        private void checkWinner() {
            if (tanks.size() == 1) {
                this.winnerId = this.tanks.get(0).getId();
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
            return position.x;
        }

        public int getY() {
            return position.y;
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

        public void setPosition(Point position) {
            this.position = position;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void turn(Direction turnDirection) {
            switch (turnDirection) {
                case RIGHT:
                    this.direction = this.direction.nextClockwise();
                    break;
                case LEFT:
                    this.direction = this.direction.previousCounterClockwise();
                    break;
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
        }

        public void applyDamage(int amount) {
            this.health -= amount;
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
            return position.x;
        }

        public int getY() {
            return position.y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(Point position) {
            this.position = position;
        }
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;

        public static final Direction LEFT = CounterClockwise.NEXT[this.ordinal()];
        public static final Direction RIGHT = Clockwise.NEXT[this.ordinal()];

        public Direction previousCounterClockwise() {
            return CounterClockwise.NEXT[(this.ordinal() - 1 + 4) % 4]; 
        }

        public Direction nextClockwise() {
            return Clockwise.NEXT[(this.ordinal() + 1) % 4]; 
        }

        private static enum CounterClockwise {
            NEXT(WEST, SOUTH, EAST, NORTH);

            private final Direction dir;

            CounterClockwise(Direction dir) {
                this.dir = dir;
            }
        }

        private static enum Clockwise {
            NEXT(EAST, SOUTH, WEST, NORTH);

            private final Direction dir;

            Clockwise(Direction dir) {
                this.dir = dir;
            }
        }
    }
}