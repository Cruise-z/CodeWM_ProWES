import org.junit.platform.commons.util.PreconditionViolationException;

import java.awt.*;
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
        private static final Point[] OBSTACLE_POSITIONS = {new Point(1, 2), new Point(3, 3), new Point(0, 5)};

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            this.reset();
        }

        public void reset() {
            this.resetWithSeed(1L); // Seed is set for reproducibility, though not used in this default implementation.
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, 2));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, 2));
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
           Tank tank = this.getTankByIdOrThrow(tankId);
            tank.direction = this.leftDirection(tank.direction);
        }

        public void turnRight(int tankId) {
            Tank tank = this.getTankByIdOrThrow(tankId);
            tank.direction = this.rightDirection(tank.direction);
        }

        public void moveForward(int tankId) {
            Tank tank = this.getTankByIdOrThrow(tankId);
            Point newPosition = this.computeNextPosition(tank);
            if (!this.isBlocked(newPosition)) {
                tank.setPosition(newPosition);
            }
        }

        public void fire(int tankId) {
            Tank tank = this.getTankByIdOrThrow(tankId);
            Point newPosition = this.computeNextPosition(tank);
            if (!this.isBlocked(newPosition)) {
                this.projectiles.add(new Projectile(newPosition, tank.direction, tankId));
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(this.projectiles)) {
                Point newPosition = this.computeNextProjectilePosition(projectile);
                if (this.isBlocked(newPosition)) {
                    this.projectiles.remove(projectile);
                } else {
                    tankCollisionDetection:
                    for (Tank tank : this.tanks) {
                        if (newPosition.equals(tank.getPosition())) {
                            tank.reduceHealth();
                            if (!tank.isAlive()) {
                                this.winnerId = this.otherTankId(tank.getId());
                                this.projectiles.clear();
                            }
                            this.projectiles.remove(projectile);
                            break tankCollisionDetection;
                        }
                    }
                    if (this.projectiles.contains(projectile)) {
                        projectile.setPosition(newPosition);
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(this.tanks);
        }

        public Tank getTank(int tankId) {
            return this.getTankByIdOrThrow(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(this.projectiles);
        }

        public int getWinnerId() {
            return this.winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (Point obstacle : OBSTACLE_POSITIONS) {
                if (x == obstacle.x && y == obstacle.y) {
                    return true;
                }
            }
            return false;
        }

        private Tank getTankByIdOrThrow(int tankId) {
            for (Tank tank : this.tanks) {
                if (tankId == tank.getId()) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Tank ID must be 1 or 2");
        }

        private Direction rightDirection(Direction direction) {
            switch (direction) {
                case NORTH: return Direction.EAST;
                case EAST: return Direction.SOUTH;
                case SOUTH: return Direction.WEST;
                case WEST: return Direction.NORTH;
                default: throw new IllegalStateException("Unexpected direction");
            }
        }

        private Direction leftDirection(Direction direction) {
            switch (direction) {
                case NORTH: return Direction.WEST;
                case WEST: return Direction.SOUTH;
                case SOUTH: return Direction.EAST;
                case EAST: return Direction.NORTH;
                default: throw new IllegalStateException("Unexpected direction");
            }
        }

        private Point computeNextPosition(Tank tank) {
            Point currentPosition = tank.getPosition();
            switch (tank.getDirection()) {
                case NORTH: return new Point(currentPosition.x, currentPosition.y - 1);
                case EAST: return new Point(currentPosition.x + 1, currentPosition.y);
                case SOUTH: return new Point(currentPosition.x, currentPosition.y + 1);
                case WEST: return new Point(currentPosition.x - 1, currentPosition.y);
                default: throw new IllegalStateException("Unexpected direction");
            }
        }

        private Point computeNextProjectilePosition(Projectile projectile) {
            Point currentPosition = projectile.getPosition();
            switch (projectile.getDirection()) {
                case NORTH: return new Point(currentPosition.x, currentPosition.y - 1);
                case EAST: return new Point(currentPosition.x + 1, currentPosition.y);
                case SOUTH: return new Point(currentPosition.x, currentPosition.y + 1);
                case WEST: return new Point(currentPosition.x - 1, currentPosition.y);
                default: throw new IllegalStateException("Unexpected direction");
            }
        }

        private boolean isWithinArenaBoundary(Point point) {
            return 0 <= point.x && point.x < ARENA_WIDTH && 0 <= point.y && point.y < ARENA_HEIGHT;
        }

        private boolean isBlocked(Point point) {
            return !isWithinArenaBoundary(point) || isObstacle(point.x, point.y);
        }

        private int otherTankId(int tankId) {
            return 3 - tankId; // Assumes only two tanks with IDs 1 and 2.
        }
    }

    public static class Tank {
        private final int id;
        private Point position;
        private Direction direction;
        private int health;

        public Tank(int id, Point initialPosition, Direction initialDirection, int health) {
            this.id = id;
            this.position = initialPosition;
            this.direction = initialDirection;
            this.health = health;
        }

        public int getId() {
            return this.id;
        }

        public int getX() {
            return this.position.x;
        }

        public int getY() {
            return this.position.y;
        }

        public Direction getDirection() {
            return this.direction;
        }

        public int getHealth() {
            return this.health;
        }

        public boolean isAlive() {
            return this.health > 0;
        }

        public void setPosition(Point point) {
            this.position = point;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
        }

        public void reduceHealth() {
            this.health -= 1;
        }
        
        public Point getPosition() {
            return this.position;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Point position;
        private final Direction direction;

        public Projectile(Point initialPosition, Direction initialDirection, int ownerId) {
            this.position = initialPosition;
            this.direction = initialDirection;
            this.ownerId = ownerId;
        }

        public int getOwnerId() {
            return this.ownerId;
        }

        public int getX() {
            return this.position.x;
        }

        public int getY() {
            return this.position.y;
        }

        public Direction getDirection() {
            return this.direction;
        }

        public Point getPosition() {
            return this.position;
        }

        public void setPosition(Point point) {
            this.position = point;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST;
    }
}