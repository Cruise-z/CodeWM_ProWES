import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Map<Integer, Point> OBSTACLE_MAP = Map.of(
            1, new Point(1, 2),
            2, new Point(3, 3),
            3, new Point(0, 5)
        );
        
        private int winnerId;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private final Map<Integer, Tank> tankMap;

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.tankMap = new EnumMap<>(Integer.class);
            reset();
        }

        public void reset() {
            winnerId = -1;
            tanks.clear();
            projectiles.clear();

            // Initialize two tanks
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, 2));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, 2));
            for (Tank tank : tanks) {
                tankMap.put(tank.getId(), tank);
            }
        }

        public void resetWithSeed(long seed) {
            // This implementation does not use seed for simplicity as per design
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case WEST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.NORTH);
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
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
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Point newPosition = calculateNewPosition(tank);
                if (!isWithinBounds(newPosition) || isObstacle(newPosition.x, newPosition.y)) {
                    return;
                }
                tank.setPosition(newPosition);
            }
        }

        public void fire(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Point projectilePosition = calculateNewPosition(tank);
                if (isWithinBounds(projectilePosition) && !isObstacle(projectilePosition.x, projectilePosition.y)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toBeRemoved = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = calculateNextProjectilePosition(projectile);
                if (!isWithinBounds(newPosition) || isObstacle(newPosition.x, newPosition.y)) {
                    toBeRemoved.add(projectile);
                    continue;
                }
                Tank hitTank = getTankAt(newPosition.x, newPosition.y);
                if (hitTank != null) {
                    hitTank.setHealth(hitTank.getHealth() - 1);
                    if (hitTank.getHealth() <= 0) {
                        toBeRemoved.add(projectile);
                        hitTank.setHealth(0);
                        if (hitTank.isAlive() && getTanks().size() == 2) {
                            setWinnerId(getOtherTank(hitTank).getId());
                        }
                    } else {
                        toBeRemoved.add(projectile);
                    }
                } else {
                    projectile.setPosition(newPosition);
                }
            }
            projectiles.removeAll(toBeRemoved);
        }

        private Point calculateNewPosition(Tank tank) {
            Direction direction = tank.getDirection();
            Point position = tank.getPosition().copy();
            switch (direction) {
                case NORTH:
                    position.y -= 1;
                    break;
                case SOUTH:
                    position.y += 1;
                    break;
                case WEST:
                    position.x -= 1;
                    break;
                case EAST:
                    position.x += 1;
                    break;
            }
            return position;
        }

        private Point calculateNextProjectilePosition(Projectile projectile) {
            Direction direction = projectile.getDirection();
            Point position = projectile.getPosition().copy();
            switch (direction) {
                case NORTH:
                    position.y -= 1;
                    break;
                case SOUTH:
                    position.y += 1;
                    break;
                case WEST:
                    position.x -= 1;
                    break;
                case EAST:
                    position.x += 1;
                    break;
            }
            return position;
        }

        private boolean isWithinBounds(Point position) {
            return position.x >= 0 && position.x < WIDTH && position.y >= 0 && position.y < HEIGHT;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLE_MAP.containsValue(new Point(x, y));
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return tankMap.getOrDefault(tankId, null);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        private void setWinnerId(int winnerId) {
            this.winnerId = winnerId;
        }

        private Tank getOtherTank(Tank currentTank) {
            for (Tank tank : tanks) {
                if (tank.getId() != currentTank.getId()) {
                    return tank;
                }
            }
            return null;
        }

        private Tank getTankAt(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }
    }

    public static class Point {
        public int x;
        public int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Point(Point other) {
            this.x = other.x;
            this.y = other.y;
        }

        public Point copy() {
            return new Point(this);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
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

        public void setPosition(Point position) {
            this.position = position;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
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

        public void setPosition(Point position) {
            this.position = position;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}