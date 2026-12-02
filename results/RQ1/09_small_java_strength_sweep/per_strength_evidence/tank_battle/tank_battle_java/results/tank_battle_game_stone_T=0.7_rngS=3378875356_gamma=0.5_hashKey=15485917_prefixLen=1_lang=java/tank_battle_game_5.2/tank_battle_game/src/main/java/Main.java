import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int DEFAULT_HEALTH = 2;
        private static final int PROJECTILE_DAMAGE = 1;

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private final Set<Position> obstacles;
        private int winnerId;

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.obstacles = EnumSet.noneOf(Position.class);

            obstacles.add(new Position(1, 2));
            obstacles.add(new Position(3, 3));
            obstacles.add(new Position(0, 5));

            winnerId = -1;
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            tanks.add(new Tank(1, new Position(1, 1), Direction.EAST, DEFAULT_HEALTH));
            tanks.add(new Tank(2, new Position(5, 1), Direction.WEST, DEFAULT_HEALTH));
        }

        public void resetWithSeed(long seed) {
            // In this fixed fixture, the seed is not used. It behaves the same as reset().
            // Future enhancements could use seed for variability.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = tank.direction.rotate(-1);
                tank(direction = newDirection;
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = tank.direction.rotate(1);
                tank.direction = newDirection;
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Position nextPosition = getNextPosition(tank);
                if (!isOutOfArenaBounds(nextPosition) && !isObstacle(nextPosition.x, nextPosition.y)) {
                    tank.position = nextPosition;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Position nextPosition = getNextPosition(tank);
                if (!isOutOfArenaBounds(nextPosition) && !isObstacle(nextPosition.x, nextPosition.y)) {
                    Projectile projectile = new Projectile(tank.getId(), nextPosition, tank.direction);
                    projectiles.add(projectile);
                }
            }
        }

        public void tick() {
            // Move Projectiles
            projectiles.forEach(p -> {
                Position nextPosition = getNextProjectilePosition(p);
                if (!isOutOfArenaBounds(nextPosition) && !isObstacle(nextPosition.x, nextPosition.y)) {
                    if (projectileHitsATank(p, nextPosition)) {
                        handleCollisionWithTank(projectile, nextPosition);
                    } else {
                        p.setPosition(nextPosition);
                    }
                } else {
                    projectiles.remove(p);  // remove projectile if it leaves the arena or hits obstacle
                }
            });

            // Check for winner
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).id;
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
            return obstacles.contains(new Position(x, y));
        }

        private Position getNextPosition(Tank tank) {
            switch (tank.direction) {
                case NORTH:
                    return new Position(tank.getX(), tank.getY() - 1);
                case SOUTH:
                    return new Position(tank.getX(), tank.getY() + 1);
                case WEST:
                    return new Position(tank.getX() - 1, tank.getY());
                case EAST:
                    return new Position(tank.getX() + 1, tank.getY());
                default:
                    throw new AssertionError("Unknown direction");
            }
        }

        private Position getNextProjectilePosition(Projectile p) {
            switch (p.direction) {
                case NORTH:
                    return new Position(p.getX(), p.getY() - 1);
                case SOUTH:
                    return new Position(p.getX(), p.getY() + 1);
                case WEST:
                    return new Position(p.getX() - 1, p.getY());
                case EAST:
                    return new Position(p.getX() + 1, p.getY());
                default:
                    throw new AssertionError("Unknown direction");
            }
        }

        private boolean projectileHitsATank(Projectile p, Position nextPosition) {
            for (Tank tank : tanks) {
                if (tank.position.x == nextPosition.x && tank.position.y == nextPosition.y) {
                    return true;
                }
            }
            return false;
        }

        private void handleCollisionWithTank(Projectile p, Position nextPosition) {
            projectiles.remove(p);  // remove projectile after hitting a tank
            for (Tank tank : tanks) {
                if (tank.position.x == nextPosition.x && tank.position.y == nextPosition.y) {
                    tank.takeDamage(PROJECTILE_DAMAGE);
                    if (!tank.isAlive()) {
                        tanks.remove(tank);
                    }
                    break;
                }
            }
        }

        private boolean isOutOfArenaBounds(Position p) {
            return p.x < 0 || p.x >= ARENA_WIDTH || p.y < 0 || p.y >= ARENA_HEIGHT;
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST;

            public Direction rotate(int turns) {
                int index = (this.ordinal() + 4 + turns) % 4;
                return Direction.values()[index];
            }
        }

        public static class Tank {
            private final int id;
            private Position position;
            private Direction direction;
            private int health;

            public Tank(int id, Position position, Direction direction, int health) {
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

            public Main.Direction getDirection() {
                return direction;
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void takeDamage(int damage) {
                health -= damage;
                if (health < 0) {
                    health = 0;
                }
            }
        }

        public static class Projectile {
            private final int ownerId;
            private Position position;
            private final Direction direction;

            public Projectile(int ownerId, Position position, Direction direction) {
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

            public Main.Direction getDirection() {
                return direction;
            }

            public void setPosition(Position p) {
                this.position = p;
            }
        }

        private static class Position {
            public final int x;
            public final int y;

            public Position(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                Position position = (Position) o;
                return x == position.x && y == position.y;
            }

            @Override
            public int hashCode() {
                int result = Integer.hashCode(x);
                result = 31 * result + Integer.hashCode(y);
                return result;
            }
        }
    }
}