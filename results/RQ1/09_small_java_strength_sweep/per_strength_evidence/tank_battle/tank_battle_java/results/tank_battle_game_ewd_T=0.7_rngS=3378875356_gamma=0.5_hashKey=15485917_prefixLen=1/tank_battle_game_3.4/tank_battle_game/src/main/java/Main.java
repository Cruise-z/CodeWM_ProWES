import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private Set<Point> obstacles;
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            obstacles = EnumSet.of(
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
            );

            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));

            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, we ignore the seed as it behaves the same way as reset()
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 3) % Direction.values().length];
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 1) % Direction.values().length];
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point newPosition = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isWithinBounds(newPosition) || isObstacle(newPosition)) {
                    return;
                }
                tank.setX(newPosition.x);
                tank.setY(newPosition.y);
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point projectilePosition = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isWithinBounds(projectilePosition) || isObstacle(projectilePosition)) {
                    return;
                }
                Projectile projectile = new Projectile(tank.getId(), projectilePosition.x, projectilePosition.y, tank.getDirection());
                projectiles.add(projectile);
            }
        }

        public void tick() {
            List<Projectile> removedProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = calculateNewPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (!isWithinBounds(newPosition) || isObstacle(newPosition)) {
                    removedProjectiles.add(projectile);
                    continue;
                }
                Tank hitTank = findTankByPosition(newPosition.x, newPosition.y);
                if (hitTank != null) {
                    hitTank.setHealth(hitTank.getHealth() - 1);
                    if (!hitTank.isAlive()) {
                        winnerId = (hitTank.getId() == 1) ? 2 : 1;
                    }
                    removedProjectiles.add(projectile);
                    continue;
                }
                projectile.setX(newPosition.x);
                projectile.setY(newPosition.y);
            }
            projectiles.removeAll(removedProjectiles);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return findTankById(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return obstacles.contains(new Point(x, y));
        }

        private boolean isWithinBounds(Point point) {
            return point.x >= 0 && point.x < WIDTH && point.y >= 0 && point.y < HEIGHT;
        }

        private Point calculateNewPosition(int startX, int startY, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(startX, startY - 1);
                case EAST:
                    return new Point(startX + 1, startY);
                case SOUTH:
                    return new Point(startX, startY + 1);
                case WEST:
                    return new Point(startX - 1, startY);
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

        private Tank findTankByPosition(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }

        private boolean isObstacle(Point point) {
            return obstacles.contains(point);
        }

        private static class Point {
            private int x, y;

            private Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Point)) return false;
                Point point = (Point) o;
                return x == point.x &&
                       y == point.y;
            }

            @Override
            public int hashCode() {
                int result = Integer.hashCode(x);
                result = 31 * result + Integer.hashCode(y);
                return result;
            }
        }
    }

    public static class Tank {
        private int id, x, y, health;
        private Direction direction;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.health = 2;
            this.direction = direction;
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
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
    }

    public static class Projectile {
        private int ownerId, x, y;
        private Direction direction;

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

    public static class Point {
        private int x, y;

        private Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point)) return false;
            Point point = (Point) o;
            return x == point.x &&
                   y == point.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }

    public static void main(String[] args) {
        new Arena();
    }
}