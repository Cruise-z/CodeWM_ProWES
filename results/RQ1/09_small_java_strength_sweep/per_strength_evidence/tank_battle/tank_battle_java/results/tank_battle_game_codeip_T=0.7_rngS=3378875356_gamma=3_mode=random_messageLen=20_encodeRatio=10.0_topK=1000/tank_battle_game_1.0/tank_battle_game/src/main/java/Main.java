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
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 3) % 4];
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 1) % 4];
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Cell newPosition = getNextPosition(tank.getCell(), tank.getDirection());
                if (isValidPosition(newPosition)) {
                    tank.setCell(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Cell nextPosition = getNextPosition(tank.getCell(), tank.getDirection());
                if (isValidPosition(nextPosition) && !isObstacle(nextPosition.getX(), nextPosition.getY())) {
                    projectiles.add(new Projectile(tankId, nextPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Cell newPosition = getNextPosition(projectile.getCell(), projectile.getDirection());
                if (!isValidPosition(newPosition)) {
                    toRemove.add(projectile);
                } else {
                    projectile.setCell(newPosition);
                    Tank hitTank = getTankAt(newPosition);
                    if (hitTank != null) {
                        hitTank.takeDamage();
                        if (!hitTank.isAlive()) {
                            winnerId = projectile.getOwnerId();
                        }
                        toRemove.add(projectile);
                    }
                }
            }
            projectiles.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                throw new IllegalArgumentException("Tank with id " + tankId + " not found.");
            }
            return tank;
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

        private Cell getNextPosition(Cell cell, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Cell(cell.getX(), cell.getY() - 1);
                case EAST:
                    return new Cell(cell.getX() + 1, cell.getY());
                case SOUTH:
                    return new Cell(cell.getX(), cell.getY() + 1);
                case WEST:
                    return new Cell(cell.getX() - 1, cell.getY());
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean isValidPosition(Cell cell) {
            return cell.getX() >= 0 && cell.getX() < ARENA_WIDTH &&
                   cell.getY() >= 0 && cell.getY() < ARENA_HEIGHT &&
                   !isObstacle(cell.getX(), cell.getY());
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank getTankAt(Cell cell) {
            for (Tank tank : tanks) {
                if (tank.getCell().equals(cell)) {
                    return tank;
                }
            }
            return null;
        }
    }

    public static class Tank {
        private final int id;
        private Cell cell;
        private Direction direction;
        private int health;

        public Tank(int id, Cell cell, Direction direction, int health) {
            this.id = id;
            this.cell = cell;
            this.direction = direction;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return cell.getX();
        }

        public int getY() {
            return cell.getY();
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

        public void setCell(Cell cell) {
            this.cell = cell;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void takeDamage() {
            health--;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Cell cell;
        private Direction direction;

        public Projectile(int ownerId, Cell cell, Direction direction) {
            this.ownerId = ownerId;
            this.cell = cell;
            this.direction = direction;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return cell.getX();
        }

        public int getY() {
            return cell.getY();
        }

        public Direction getDirection() {
            return direction;
        }

        public void setCell(Cell cell) {
            this.cell = cell;
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    private static class Cell {
        private final int x;
        private final int y;

        public Cell(int x, int y) {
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
            Cell cell = (Cell) o;
            return x == cell.x && y == cell.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }
}