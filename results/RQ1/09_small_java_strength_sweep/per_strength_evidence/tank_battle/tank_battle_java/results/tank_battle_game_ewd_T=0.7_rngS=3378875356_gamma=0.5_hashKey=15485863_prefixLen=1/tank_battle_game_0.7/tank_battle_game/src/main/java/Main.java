import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final EnumSet<Position> OBSTACLES = EnumSet.of(
                new Position(1, 2),
                new Position(3, 3),
                new Position(0, 5)
        );

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            tanks.add(new Tank(1, new Position(1, 1), Direction.EAST, 2));
            tanks.add(new Tank(2, new Position(5, 1), Direction.WEST, 2));
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
            // Seed storage can be implemented if needed for future enhancements.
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
                Position newPosition = calculateNewPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isValidPosition(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Position projectilePosition = calculateNewPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(projectilePosition.getX(), projectilePosition.getY()) && isValidPosition(projectilePosition)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Position newPosition = calculateNewPosition(projectile.getPosition(), projectile.getDirection());
                if (isObstacle(newPosition.getX(), newPosition.getY()) || !isValidPosition(newPosition)) {
                    toRemove.add(projectile);
                } else {
                    projectile.setPosition(newPosition);
                    Tank hitTank = getTankAtPosition(newPosition);
                    if (hitTank != null) {
                        hitTank.takeDamage();
                        toRemove.add(projectile);
                        if (!hitTank.isAlive()) {
                            winnerId = getOtherTankId(hitTank.getId());
                        }
                    }
                }
            }
            projectiles.removeAll(toRemove);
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
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Position(x, y));
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank getTankAtPosition(Position position) {
            for (Tank tank : tanks) {
                if (tank.getPosition().equals(position)) {
                    return tank;
                }
            }
            return null;
        }

        private int getOtherTankId(int tankId) {
            return tankId == 1 ? 2 : 1;
        }

        private Position calculateNewPosition(Position currentPosition, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Position(currentPosition.getX(), currentPosition.getY() - 1);
                case EAST:
                    return new Position(currentPosition.getX() + 1, currentPosition.getY());
                case SOUTH:
                    return new Position(currentPosition.getX(), currentPosition.getY() + 1);
                case WEST:
                    return new Position(currentPosition.getX() - 1, currentPosition.getY());
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean isValidPosition(Position position) {
            return position.getX() >= 0 && position.getX() < ARENA_WIDTH &&
                   position.getY() >= 0 && position.getY() < ARENA_HEIGHT;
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
            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (obj == null || getClass() != obj.getClass()) return false;
                Position position = (Position) obj;
                return x == position.x && y == position.y;
            }

            @Override
            public int hashCode() {
                return 31 * x + y;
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

            public Direction getDirection() {
                return direction;
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void setPosition(Position position) {
                this.position = position;
            }

            public void takeDamage() {
                health--;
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

            public Direction getDirection() {
                return direction;
            }

            public void setPosition(Position position) {
                this.position = position;
            }
        }

        public enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST;

            public Direction turnLeft() {
                switch (this) {
                    case NORTH:
                        return WEST;
                    case EAST:
                        return NORTH;
                    case SOUTH:
                        return EAST;
                    case WEST:
                        return SOUTH;
                    default:
                        throw new IllegalArgumentException("Invalid direction");
                }
            }

            public Direction turnRight() {
                switch (this) {
                    case NORTH:
                        return EAST;
                    case EAST:
                        return SOUTH;
                    case SOUTH:
                        return WEST;
                    case WEST:
                        return NORTH;
                    default:
                        throw new IllegalArgumentException("Invalid direction");
                }
            }
        }
    }
}