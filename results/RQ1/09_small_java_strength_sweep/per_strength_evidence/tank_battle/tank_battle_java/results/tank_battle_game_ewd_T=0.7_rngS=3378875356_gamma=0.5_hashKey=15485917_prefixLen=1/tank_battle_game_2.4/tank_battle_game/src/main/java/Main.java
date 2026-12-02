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
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // Seed handling can be added here in future if needed.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPos = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(newPos.x(), newPos.y())) {
                    tank.setPosition(newPos);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point projectilePos = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(projectilePos.x(), projectilePos.y())) {
                    projectiles.add(new Projectile(tank.getId(), projectilePos, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPos = calculateNewPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (!isWithinBounds(newPos.x(), newPos.y())) {
                    toRemove.add(projectile);
                } else if (isObstacle(newPos.x(), newPos.y())) {
                    toRemove.add(projectile);
                } else {
                    Tank hitTank = getTankAt(newPos.x(), newPos.y());
                    if (hitTank != null) {
                        hitTank.takeDamage(1);
                        toRemove.add(projectile);
                        if (!hitTank.isAlive()) {
                            tanks.remove(hitTank);
                            if (tanks.size() == 1) {
                                winnerId = tanks.get(0).getId();
                            }
                        }
                    } else {
                        projectile.setPosition(newPos);
                    }
                }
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
            return OBSTACLES.contains(new Point(x, y));
        }

        private Point calculateNewPosition(int x, int y, Direction direction) {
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

        private boolean isWithinBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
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

    public static class Tank {
        private int id;
        private Point position;
        private Direction direction;
        private int health;

        public Tank(int id, Point position, Direction direction) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = 2;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return position.x();
        }

        public int getY() {
            return position.y();
        }

        public Direction getDirection() {
            return direction;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setPosition(Point position) {
            this.position = position;
        }

        public int getHealth() {
            return health;
        }

        public void takeDamage(int damage) {
            health -= damage;
        }

        public boolean isAlive() {
            return health > 0;
        }
    }

    public static class Projectile {
        private int ownerId;
        private Point position;
        private Direction direction;

        public Projectile(int ownerId, Point position, Direction direction) {
            this.ownerId = ownerId;
            this.position = position;
            this.direction = direction;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return position.x();
        }

        public int getY() {
            return position.y();
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(Point position) {
            this.position = position;
        }
    }

    public static class Point {
        private final int x;
        private final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int x() {
            return x;
        }

        public int y() {
            return y;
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
            return 31 * x + y;
        }
    }

    public static enum Direction {
        NORTH {
            @Override
            public Direction turnLeft() {
                return WEST;
            }

            @Override
            public Direction turnRight() {
                return EAST;
            }
        },
        EAST {
            @Override
            public Direction turnLeft() {
                return NORTH;
            }

            @Override
            public Direction turnRight() {
                return SOUTH;
            }
        },
        SOUTH {
            @Override
            public Direction turnLeft() {
                return EAST;
            }

            @Override
            public Direction turnRight() {
                return WEST;
            }
        },
        WEST {
            @Override
            public Direction turnLeft() {
                return SOUTH;
            }

            @Override
            public Direction turnRight() {
                return NORTH;
            }
        };

        public abstract Direction turnLeft();
        public abstract Direction turnRight();
    }

    public static void main(String[] args) {
        new Arena();
    }
}