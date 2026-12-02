import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Set<Cell> OBSTACLES = Set.of(
            new Cell(1, 2),
            new Cell(3, 3),
            new Cell(0, 5)
        );
        private static final Tank DEFAULT_TANK_1 = new Tank(1, new Cell(1, 1), Direction.EAST, 2);
        private static final Tank DEFAULT_TANK_2 = new Tank(2, new Cell(5, 1), Direction.WEST, 2);
        private static final List<Tank> TANKS = new ArrayList<>(List.of(DEFAULT_TANK_1, DEFAULT_TANK_2));
        private final Set<Cell> allProjectiles = new LinkedHashSet<>();
        private final Map<Cell, Integer> projectileOwners = new EnumMap<>(Direction.class);

        private int seed;
        private int? winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            // Always use the default seed for simplicity
            initialize(DEFAULT_TANK_1, DEFAULT_TANK_2);
        }

        public void resetWithSeed(long seed) {
            this.seed = (int) seed;
            // For this fixture, reset behaves the same regardless of the seed
            initialize(DEFAULT_TANK_1, DEFAULT_TANK_2);
        }

        private void initialize(Tank... tanks) {
            clearState();
            for (Tank tank : tanks) {
                TANKS.add(new Tank(tank.getId(), tank.getCell(), tank.getDirection(), tank.getHealth()));
            }
            // Ensure the default tanks have no winner
            clearWinner();
        }

        private void clearState() {
            clearWinner();
            clearTanks();
            clearProjectileLocations();
        }

        private void clearWinner() {
            winnerId = null;
        }

        private void clearTanks() {
            TANKS.clear();
        }

        private void clearProjectileLocations() {
            allProjectiles.clear();
            projectileOwners.clear();
        }

        public void turnLeft(int tankId) {
            rotateTank(tankId, -1);
        }

        public void turnRight(int tankId) {
            rotateTank(tankId, 1);
        }

        private void rotateTank(int tankId, int direction) {
            for (Tank tank : TANKS) {
                if (tank.getId() == tankId) {
                    Direction newDir = Direction.valueOf((tank.getDirection().ordinal() + direction + 4) % 4);
                    tank.setDirection(newDir);
                    break;
                }
            }
        }

        public void moveForward(int tankId) {
            for (Tank tank : TANKS) {
                if (tank.getId() == tankId) {
                    Cell newPosition = getNextCell(tank.getCell(), tank.getDirection());
                    if (canMoveTo(newPosition)) {
                        tank.setCell(newPosition);
                    }
                    break;
                }
            }
        }

        private Cell getNextCell(Cell cell, Direction direction) {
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

        private boolean canMoveTo(Cell cell) {
            return cell.isValid() && !OBSTACLES.contains(cell) && !isTankAt(cell);
        }

        private boolean isTankAt(Cell cell) {
            for (Tank tank : TANKS) {
                if (tank.isAt(cell.getX(), cell.getY())) {
                    return true;
                }
            }
            return false;
        }

        public void fire(int tankId) {
            for (Tank tank : TANKS) {
                if (tank.getId() == tankId) {
                    Cell frontCell = getNextCell(tank.getCell(), tank.getDirection());
                    if (canMoveTo(frontCell)) {
                        shoot(frontCell, tank.getId());
                    }
                    break;
                }
            }
        }

        private void shoot(Cell cell, int ownerId) {
            if (!OBSTACLES.contains(cell) && isValidBoundary(cell.getX(), cell.getY()) && !isTankAt(cell)) {
                projectileOwners.put(cell, ownerId);
                allProjectiles.add(new Cell(cell.getX(), cell.getY()));
            }
        }

        public void tick() {
            Iterator<Cell> it = allProjectiles.iterator();
            while (it.hasNext()) {
                Cell proj = it.next();
                int ownerId = Objects.requireNonNull(projectileOwners.get(proj));
                Cell nextCell = getNextCell(proj, Direction.valueOf(ownerId % 4)); // Simplistic assumption of dir based on id
                if (OBSTACLES.contains(nextCell) || !isValidBoundary(nextCell.getX(), nextCell.getY()) || isHit(proj, ownerId)) {
                    it.remove();
                    projectileOwners.remove(proj);
                    continue;
                }
                it.remove();
                projectileOwners.remove(proj);
                projectileOwners.put(nextCell, ownerId);
                allProjectiles.add(new Cell(nextCell.getX(), nextCell.getY()));
            }
            if (TANKS.size() == 1) {
                setWinner(TANKS.get(0).getId());
            }
            if (TANKS.size() == 0) {
                clearWinner(); // Edge case: both tanks destroy each other simultaneously
            }
            clearDestroyedTanks();
        }

        private boolean isValidBoundary(int x, int y) {
            return x >= 0 && y >= 0 && x < WIDTH && y < HEIGHT;
        }

        private boolean isHit(Cell proj, int ownerId) {
            for (Tank tank : TANKS) {
                if (ownerId != tank.getId() && tank.isAt(proj.getX(), proj.getY())) {
                    tank.decreaseHealth(1);
                    return true;
                }
            }
            return false;
        }

        private void setWinner(int id) {
            if (TANKS.stream().filter(Tank::isAlive).count() == 1) {
                this.winnerId = id;
            }
        }

        private void clearDestroyedTanks() {
            for (Tank tank : TANKS) {
                if (!tank.isAlive()) {
                    TANKS.remove(tank);
                    break; // Break to avoid ConcurrentModificationException
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(TANKS);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : TANKS) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        public List<Projectile> getProjectiles() {
            List<Projectile> projectiles = new ArrayList<>();
            for (Map.Entry<Cell, Integer> entry : projectileOwners.entrySet()) {
                projectiles.add(new Projectile(entry.getValue(), entry.getKey().getX(), entry.getKey().getY(), null));
                // Direction in projectile is omitted since we simplify the logic to not store it
            }
            return projectiles;
        }

        public int getWinnerId() {
            return winnerId != null ? winnerId : -1;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Cell(x, y));
        }

        public enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST
        }

        public static class Tank {
            private final int id;
            private final Cell cell;
            private final Direction direction;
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

            public boolean isAt(int x, int y) {
                return cell.getX() == x && cell.getY() == y;
            }

            public void setCell(Cell cell) {
                this.cell.setX(cell.getX());
                this.cell.setY(cell.getY());
            }

            public void setDirection(Direction direction) {
                this.cell.setDirection(direction);
            }

            public void decreaseHealth(int damage) {
                this.health -= damage;
            }

        }

        public static class Cell {
            private int x;
            private int y;
            private Direction direction;

            public Cell(int x, int y) {
                this(x, y, null);
            }

            public Cell(int x, int y, Direction direction) {
                this.x = x;
                this.y = y;
                this.direction = direction;
            }

            public int getX() {
                return x;
            }

            public void setX(int x) {
                this.x = x;
            }

            public int getY() {
                return y;
            }

            public void setY(int y) {
                this.y = y;
            }

            public Direction getDirection() {
                return direction;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public boolean isValid() {
                return x >= 0 && y >= 0 && x < WIDTH && y < HEIGHT;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                Cell that = (Cell) o;
                return x == that.x && y == that.y;
            }

            @Override
            public int hashCode() {
                return Objects.hash(x, y);
            }

        }

        public static class Projectile {
            private final int ownerId;
            private final Cell location;

            public Projectile(int ownerId, int x, int y, Direction direction) {
                this.ownerId = ownerId;
                this.location = new Cell(x, y, direction);
            }

            public int getOwnerId() {
                return ownerId;
            }

            public int getX() {
                return location.getX();
            }

            public int getY() {
                return location.getY();
            }

            public Direction getDirection() {
                return location.getDirection();
            }

        }

    }
}