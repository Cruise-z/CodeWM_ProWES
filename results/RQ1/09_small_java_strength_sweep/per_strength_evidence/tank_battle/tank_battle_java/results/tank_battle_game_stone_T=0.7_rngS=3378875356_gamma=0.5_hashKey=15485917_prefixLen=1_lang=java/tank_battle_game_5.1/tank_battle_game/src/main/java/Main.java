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
                tank.updateDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = tank.direction.rotate(1);
                tank.updateDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Position nextPosition = getNextPosition(tank);
                if (!isOutOfArenaBounds(nextPosition) && !isObstacle(nextPosition.x, nextPosition.y)) {
                    tank.updatePosition(nextPosition);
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
                Position nextPosition = getNextProjectilePosition(p.getX(), p.getY(), p.direction);
                if (!isOutOfArenaBounds(nextPosition) && !isObstacle(nextPosition.x, nextPosition.y)) {
                    for (Tank tank : tanks) {
                        if (tank != null && tank.getPosition().equals(nextPosition)) {
                            // Collision detected with a Tank
                            projectiles.remove(p);  // Destroy projectile
                            if (tank.takeDamage(PROJECTILE_DAMAGE) <= 0) {
                                tank.updateAliveStatus(false);
                            }
                            checkForWinner();
                            break;
                        }
                    }
                    if (projectiles.contains(p)) {
                        p.updatePosition(nextPosition);  // Move projectile
                    }
                } else {
                    projectiles.remove(p);  // Destroy projectile out of bounds or hit obstacle
                }
            });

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

        private Position getNextProjectilePosition(int startX, int startY, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Position(startX, startY - 1);
                case SOUTH:
                    return new Position(startX, startY + 1);
                case EAST:
                    return new Position(startX + 1, startY);
                case WEST:
                    return new Position(startX - 1, startY);
                default:
                    throw new UnsupportedOperationException();
            }
        }

        private Position getNextPosition(Tank tank) {
            switch (tank.getDirection()) {
                case NORTH:
                    return new Position(tank.getX(), tank.getY() - 1);
                case SOUTH:
                    return new Position(tank.getX(), tank.getY() + 1);
                case EAST:
                    return new Position(tank.getX() + 1, tank.getY());
                case WEST:
                    return new Position(tank.getX() - 1, tank.getY());
                default:
                    throw new UnsupportedOperationException();
            }
        }

        private boolean isOutOfArenaBounds(Position p) {
            return p.x < 0 || p.x >= ARENA_WIDTH || p.y < 0 || p.y >= ARENA_HEIGHT;
        }

        private void checkForWinner() {
            List<Tank> aliveTanks = getAliveTanks();

            if (aliveTanks.size() == 1) {
                winnerId = aliveTanks.get(0).getId();
            }
        }

        private List<Tank> getAliveTanks() {
            List<Tank> aliveTanks = new ArrayList<>();
            for (Tank tank : tanks) {
                if (tank != null && tank.isAlive()) {
                    aliveTanks.add(tank);
                }
            }
            return Collections.unmodifiableList(aliveTanks);
        }
    }

    public static class Tank {
        private final int id;
        private Position position;
        private int health;
        private boolean alive;
        private Direction direction;

        public Tank(int id, Position position, Direction direction, int initialHealth) {
            this.id = id;
            this.health = initialHealth;
            this.position = position;
            this.direction = direction;
            this.alive = true;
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
            return alive;
        }

        public void updatePosition(Position newPosition) {
            this.position = newPosition;
        }

        public void updateHealth(int newHealth) {
            this.health = newHealth;
        }

        public void updateDirection(Direction newDirection) {
            this.direction = newDirection;
        }

        public void updateAliveStatus(boolean newStatus) {
            this.alive = newStatus;
        }

        public int takeDamage(int damage) {
            int newHealth = health - damage;
            if (newHealth <= 0) {
                updateHealth(0);
                updateAliveStatus(false);
            } else {
                updateHealth(newHealth);
            }
            return health;
        }

        public Position getPosition() {
            return position;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Position position;
        private final Direction direction;

        public Projectile(int ownerId, Position startingPosition, Direction direction) {
            this.ownerId = ownerId;
            this.position = startingPosition;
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

        public void updatePosition(Position new_position) {
            this.position = new_position;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;

        public Direction rotate(int turns) {
            if (turns == 0) {
                return this;
            }
            Direction[] directions = Direction.values();
            int index = (this.ordinal() + turns) % directions.length;
            if (index < 0) {
                index += directions.length;
            }
            return directions[index];
        }
    }

    private static class Position {
        private final int x;
        private final int y;

        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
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