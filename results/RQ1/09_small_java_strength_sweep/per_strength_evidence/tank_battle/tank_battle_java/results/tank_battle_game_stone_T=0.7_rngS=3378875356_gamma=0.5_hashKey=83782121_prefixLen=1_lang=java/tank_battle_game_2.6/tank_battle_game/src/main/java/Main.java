import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = new HashSet<>(Arrays.asList(
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
        ));
        private static final int INITIAL_TANK_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks = Arrays.asList(
                    new Tank(1, new Point(1, 1), Direction.EAST, INITIAL_TANK_HEALTH),
                    new Tank(2, new Point(5, 1), Direction.WEST, INITIAL_TANK_HEALTH)
            );
            projectiles = new ArrayList<>();
            winnerId = null;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = tank.getPosition().moveInDirection(tank.getDirection(), 1);
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isValidPosition(newPosition.getX(), newPosition.getY())) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point projectileStart = tank.getPosition().moveInDirection(tank.getDirection(), 1);
                if (!isObstacle(projectileStart.getX(), projectileStart.getY()) && isValidPosition(projectileStart.getX(), projectileStart.getY())) {
                    projectiles.add(new Projectile(tank.getId(), projectileStart, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> activeProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = projectile.getPosition().moveInDirection(projectile.getDirection(), 1);
                if (isValidPosition(newPosition.getX(), newPosition.getY())) {
                    if (isObstacle(newPosition.getX(), newPosition.getY())) {
                        continue;
                    }
                    Tank hitTank = getTankAtPosition(newPosition);
                    if (hitTank != null) {
                        hitTank.setHealth(hitTank.getHealth() - 1);
                        if (hitTank.getHealth() <= 0) {
                            tanks.remove(hitTank);
                            if (tanks.size() == 1) {
                                winnerId = tanks.get(0).getId();
                            }
                        }
                        continue;
                    }
                    projectile.setPosition(newPosition);
                    activeProjectiles.add(projectile);
                }
            }
            projectiles = activeProjectiles;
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
            return winnerId != null ? winnerId : -1;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Point(x, y));
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private Tank getTankById(int tankId) {
            return tanks.stream()
                    .filter(tank -> tank.getId() == tankId)
                    .findFirst()
                    .orElse(null);
        }

        private Tank getTankAtPosition(Point position) {
            return tanks.stream()
                    .filter(tank -> tank.getPosition().equals(position))
                    .findFirst()
                    .orElse(null);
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

            public Point moveInDirection(Direction direction, int steps) {
                switch (direction) {
                    case NORTH:
                        return new Point(x, y - steps);
                    case EAST:
                        return new Point(x + steps, y);
                    case SOUTH:
                        return new Point(x, y + steps);
                    case WEST:
                        return new Point(x - steps, y);
                    default:
                        throw new IllegalArgumentException("Unknown direction");
                }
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
                return Objects.hash(x, y);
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

            public void setPosition(Point position) {
                this.position = position;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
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
    }
}