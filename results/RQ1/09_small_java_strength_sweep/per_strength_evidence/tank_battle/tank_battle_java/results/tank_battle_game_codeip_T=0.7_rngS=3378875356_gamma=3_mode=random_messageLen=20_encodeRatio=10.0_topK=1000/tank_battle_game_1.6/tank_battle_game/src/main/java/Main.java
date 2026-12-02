import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Cell> OBSTACLES = Set.of(new Cell(1, 2), new Cell(3, 3), new Cell(0, 5));
        private static final int INITIAL_HEALTH = 2;
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, new Cell(1, 1), Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, new Cell(5, 1), Direction.WEST, INITIAL_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
            // Seed storage can be implemented if needed in future enhancements.
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.direction.ordinal() + 3) % Direction.values().length];
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.direction.ordinal() + 1) % Direction.values().length];
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Cell nextPosition = getNextPosition(tank.position, tank.direction);
                if (!isObstacle(nextPosition.x, nextPosition.y) && isInBounds(nextPosition)) {
                    tank.setPosition(nextPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Cell projectilePosition = getNextPosition(tank.position, tank.direction);
                if (!isObstacle(projectilePosition.x, projectilePosition.y) && isInBounds(projectilePosition)) {
                    projectiles.add(new Projectile(tank.id, projectilePosition, tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Cell nextPosition = getNextPosition(projectile.position, projectile.direction);
                if (isInBounds(nextPosition) && !isObstacle(nextPosition.x, nextPosition.y)) {
                    projectile.setPosition(nextPosition);
                    Tank hitTank = getTankAt(nextPosition);
                    if (hitTank != null) {
                        hitTank.takeDamage();
                        if (!hitTank.isAlive()) {
                            winnerId = projectile.ownerId;
                        }
                        toRemove.add(projectile);
                    }
                } else {
                    toRemove.add(projectile);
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
            return OBSTACLES.contains(new Cell(x, y));
        }

        private boolean isInBounds(Cell cell) {
            return cell.x >= 0 && cell.x < ARENA_WIDTH && cell.y >= 0 && cell.y < ARENA_HEIGHT;
        }

        private Cell getNextPosition(Cell position, Direction direction) {
            Map<Direction, Cell> directionToOffset = new EnumMap<>(Direction.class);
            directionToOffset.put(Direction.NORTH, new Cell(position.x, position.y - 1));
            directionToOffset.put(Direction.EAST, new Cell(position.x + 1, position.y));
            directionToOffset.put(Direction.SOUTH, new Cell(position.x, position.y + 1));
            directionToOffset.put(Direction.WEST, new Cell(position.x - 1, position.y));
            return directionToOffset.get(direction);
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank getTankAt(Cell position) {
            for (Tank tank : tanks) {
                if (tank.position.equals(position)) {
                    return tank;
                }
            }
            return null;
        }

        public static class Tank {
            private final int id;
            private Cell position;
            private Direction direction;
            private int health;

            public Tank(int id, Cell position, Direction direction, int health) {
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

            public Direction getDirection() {
                return direction;
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            private void setPosition(Cell position) {
                this.position = position;
            }

            private void setDirection(Direction direction) {
                this.direction = direction;
            }

            private void takeDamage() {
                this.health--;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private Cell position;
            private final Direction direction;

            public Projectile(int ownerId, Cell position, Direction direction) {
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

            public Direction getDirection() {
                return direction;
            }

            private void setPosition(Cell position) {
                this.position = position;
            }
        }

        public static class Cell {
            private final int x;
            private final int y;

            public Cell(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                Cell cell = (Cell) o;
                return x == cell.x && y == cell.y;
            }

            @Override
            public int hashCode() {
                return 31 * x + y;
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}