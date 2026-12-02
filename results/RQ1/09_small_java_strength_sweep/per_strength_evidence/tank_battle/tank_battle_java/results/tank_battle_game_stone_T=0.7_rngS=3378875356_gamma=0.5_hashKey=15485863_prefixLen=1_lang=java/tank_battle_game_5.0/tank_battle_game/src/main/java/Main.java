import org.junit.platform.commons.util.Precondition;
import org.junit.platform.engine.support.hierarchical.ThrowableCollector;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Arena arena = new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Point[] OBSTACLE_POSITIONS = {
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
        };
        
        private long seed;
        private Tank tank1;
        private Tank tank2;
        private int winnerId;
        private List<Projectile> projectiles;

        public Arena() {
            resetWithSeed(1L); // Use seed 1 for default deterministic behavior
        }

        public void reset() {
            resetWithSeed(1L); // Use seed 1 for default deterministic behavior
        }

        public void resetWithSeed(long seed) {
            this.seed = seed;
            tank1 = new Tank(1, 1, 0, Direction.EAST, 2);
            tank2 = new Tank(2, 5, 0, Direction.WEST, 2);
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            getTankById(tankId).turnLeft();
        }

        public void turnRight(int tankId) {
            getTankById(tankId).turnRight();
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            int newX = getNextX(tank);
            int newY = getNextY(tank);
            if (!isObstacle(newX, newY)) {
                tank.setPosition(new Point(newX, newY));
            }
        }

        public void fire(int tankId) {
            Point newPosition = getNextProjectilePosition(getTankById(tankId));
            if (isValidPosition(newPosition.getX(), newPosition.getY()) && !isObstacle(newPosition.getX(), newPosition.getY())) {
                projectiles.add(new Projectile(newPosition.getX(), newPosition.getY(), tankId, getTankById(tankId).getDirection()));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = getNextProjectilePosition(projectile);
                if (isValidPosition(newPosition.getX(), newPosition.getY())) {
                    if (handleProjectileCollision(newPosition, projectile)) {
                        continue;
                    }
                    if (isObstacle(newPosition.getX(), newPosition.getY())) {
                        continue;
                    }
                    projectile.setPosition(new Point(newPosition.getX(), newPosition.getY()));
                    newProjectiles.add(projectile);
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
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return getWinner();
        }

        public boolean isObstacle(int x, int y) {
            for (Point obstacle : OBSTACLE_POSITIONS) {
                if (obstacle.x == x && obstacle.y == y) {
                    return true;
                }
            }
            return false;
        }

        private int getWinner() {
            if (tank1.getHealth() <= 0) {
                return 2;
            } else if (tank2.getHealth() <= 0) {
                return 1;
            } else {
                return -1;
            }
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

        private int getNextX(Tank tank) {
            int deltaX = 0;
            switch (tank.getDirection()) {
                case NORTH:
                case SOUTH:
                    break;
                case EAST:
                    deltaX = 1;
                    break;
                case WEST:
                    deltaX = -1;
                    break;
            }
            return clamp(tank.getX() + deltaX, 0, ARENA_WIDTH - 1);
        }

        private int getNextY(Tank tank) {
            int deltaY = 0;
            switch (tank.getDirection()) {
                case NORTH:
                    deltaY = -1;
                    break;
                case WEST:
                case EAST:
                    break;
                case SOUTH:
                    deltaY = 1;
                    break;
            }
            return clamp(tank.getY() + deltaY, 0, ARENA_HEIGHT - 1);
        }

        private Point getNextProjectilePosition(Tank tank) {
            int deltaX = 0, deltaY = 0;
            switch (tank.getDirection()) {
                case NORTH:
                    deltaY = -1;
                    break;
                case WEST:
                    deltaX = -1;
                    break;
                case EAST:
                    deltaX = 1;
                    break;
                case SOUTH:
                    deltaY = 1;
                    break;
            }
            return new Point(clamp(tank.getX() + deltaX, 0, ARENA_WIDTH - 1),
                    clamp(tank.getY() + deltaY, 0, ARENA_HEIGHT - 1));
        }

        private Point getNextProjectilePosition(Projectile projectile) {
            int deltaX = 0, deltaY = 0;
            switch (projectile.getDirection()) {
                case NORTH:
                    deltaY = -1;
                    break;
                case WEST:
                    deltaX = -1;
                    break;
                case EAST:
                    deltaX = 1;
                    break;
                case SOUTH:
                    deltaY = 1;
                    break;
            }
            return new Point(projectile.getX() + deltaX, projectile.getY() + deltaY);
        }

        private boolean handleProjectileCollision(Point projectilePosition, Projectile projectile) {
            if (projectilePosition.distance(tank1.getCoordinates()) == 0) {
                takeDamage(tank1);
                return true;
            }
            if (projectilePosition.distance(tank2.getCoordinates()) == 0) {
                takeDamage(tank2);
                return true;
            }
            return false;
        }

        private void takeDamage(Tank tank) {
            tank.setHealth(tank.getHealth() - 1);
            if (tank.getHealth() <= 0) {
                if (tanksEqual(getWinnerId() == 1 ? tank2 : tank1, tank) && winnerId == -1) {
                    winnerId = (tanksEqual(getWinnerId() == 1 ? tank2 : tank1, tank) == tank2) ? 1 : 2;
                }
                projectile.setOwner(null);
            }
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private int clamp(int val, int min, int max) {
            return Math.max(Math.min(val, max), min);
        }

        private boolean tanksEqual(Tank a, Tank b) {
            return a.getId() == b.getId() &&
                   a.getX() == b.getX() &&
                   a.getY() == b.getY() &&
                   a.getHealth() == b.getHealth();
        }
    }

    public static class Tank {
        private final int tankId;
        private Point coordinates;
        private Direction currentDirection;
        private int health;

        public Tank(int id, int x, int y, Direction dir, int health) {
            this.tankId = id;
            this.coordinates = new Point(x, y);
            this.currentDirection = dir;
            this.health = health;
        }

        public int getId() {
            return tankId;
        }

        public int getX() {
            return coordinates.x;
        }

        public int getY() {
            return coordinates.y;
        }

        public Direction getDirection() {
            return currentDirection;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return getHealth() > 0;
        }

        public void turnLeft() {
            switch (currentDirection) {
                case NORTH:
                    currentDirection = Direction.WEST;
                    break;
                case WEST:
                    currentDirection = Direction.SOUTH;
                    break;
                case SOUTH:
                    currentDirection = Direction.EAST;
                    break;
                case EAST:
                    currentDirection = Direction.NORTH;
                    break;
            }
        }

        public void turnRight() {
            switch (currentDirection) {
                case NORTH:
                    currentDirection = Direction.EAST;
                    break;
                case WEST:
                    currentDirection = Direction.NORTH;
                    break;
                case SOUTH:
                    currentDirection = Direction.WEST;
                    break;
                case EAST:
                    currentDirection = Direction.SOUTH;
                    break;
            }
        }

        public void setPosition(Point newPosition) {
            this.coordinates = newPosition;
        }

        public void setHealth(int health) {
            this.health = health;
        }

        public Point getCoordinates() {
            return coordinates;
        }
    }

    public static class Projectile {
        private int ownerId;
        private Point coordinates;
        private Direction currentDirection;

        public Projectile(int x, int y, int ownerId, Direction dir) {
            this.ownerId = ownerId;
            this.coordinates = new Point(x, y);
            this.currentDirection = dir;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return coordinates.x;
        }

        public int getY() {
            return coordinates.y;
        }

        public Direction getDirection() {
            return currentDirection;
        }

        public void setPosition(Point newPosition) {
            this.coordinates = newPosition;
        }

        public void setOwner(Integer ownerId) {
            this.ownerId = ownerId;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}