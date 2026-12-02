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
        private static final Set<Point> OBSTACLES = Set.of(
            new Point(1, 2),
            new Point(3, 3),
            new Point(0, 5)
        );
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // Seed storage can be added here in future if needed.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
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
            Tank tank = getTank(tankId);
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
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isOutOfBound(newPosition) && !isObstacle(newPosition)) {
                    tank.setX(newPosition.x);
                    tank.setY(newPosition.y);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point projectilePosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isOutOfBound(projectilePosition) && !isObstacle(projectilePosition)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePosition.x, projectilePosition.y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (!isOutOfBound(newPosition)) {
                    if (!isObstacle(newPosition)) {
                        projectile.setX(newPosition.x);
                        projectile.setY(newPosition.y);
                    }
                    for (Tank tank : tanks) {
                        if (!tank.isAlive() || tank.getId() == projectile.getOwnerId()) continue;
                        if (tank.getX() == projectile.getX() && tank.getY() == projectile.getY()) {
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                if (tanks.size() > 1) {
                                    winnerId = tank.getId() == 1 ? 2 : 1;
                                }
                            }
                            toRemove.add(projectile);
                            break;
                        }
                    }
                } else {
                    toRemove.add(projectile);
                }
            }
            projectiles.removeAll(toRemove);
        }

        private Point getNextPosition(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(x, y - 1);
                case EAST:
                    return new Point(x + 1, y);
                case SOUTH:
                    return new Point(x, y + 1);
                case WEST:
                    return new Point(x - 1, y);
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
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
            return isOutOfBound(new Point(x, y)) || OBSTACLES.contains(new Point(x, y));
        }

        private boolean isOutOfBound(Point point) {
            return point.x < 0 || point.x >= WIDTH || point.y < 0 || point.y >= HEIGHT;
        }

        private static class Point {
            private final int x;
            private final int y;

            private Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Point)) return false;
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
            private int x;
            private int y;
            private Direction direction;
            private int health;

            private Tank(int id, int x, int y, Direction direction) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.direction = direction;
                this.health = 2;
            }

            private void setX(int x) {
                this.x = x;
            }

            private void setY(int y) {
                this.y = y;
            }

            private void setDirection(Direction direction) {
                this.direction = direction;
            }

            private void takeDamage(int damage) {
                this.health -= damage;
                if (health < 0) health = 0;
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
            private final int ownerId;
            private int x;
            private int y;
            private final Direction direction;

            private Projectile(int ownerId, int x, int y, Direction direction) {
                this.ownerId = ownerId;
                this.x = x;
                this.y = y;
                this.direction = direction;
            }

            private void setX(int x) {
                this.x = x;
            }

            private void setY(int y) {
                this.y = y;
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

        public static enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST
        }
    }

    public static void main(String[] args) {
        new Arena();
    }
}