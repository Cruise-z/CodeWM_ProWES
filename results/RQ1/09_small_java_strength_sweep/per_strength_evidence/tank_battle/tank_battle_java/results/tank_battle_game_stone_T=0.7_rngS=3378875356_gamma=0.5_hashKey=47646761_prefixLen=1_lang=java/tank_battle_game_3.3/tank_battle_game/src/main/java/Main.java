import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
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
        private static final int DAMAGE_PER_HIT = 1;

        private final Map<Integer, Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            tanks = new EnumMap<>(Direction.class);
            projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            tanks.clear();
            tanks.put(DEFAULT_TANK_1.getId(), new Tank(DEFAULT_TANK_1));
            tanks.put(DEFAULT_TANK_2.getId(), new Tank(DEFAULT_TANK_2));
            projectiles.clear();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, reset behaves the same with or without seed
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().clockwise(-1));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().clockwise(1));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Cell newPosition = getNextPosition(tank.getCell(), tank.getDirection());
                if (!isObstacle(newPosition) && isValidPosition(newPosition)) {
                    tank.setCell(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Cell targetPosition = getNextPosition(tank.getCell(), tank.getDirection());
                if (!isObstacle(targetPosition) && isValidPosition(targetPosition)) {
                    projectiles.add(new Projectile(tankId, targetPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Cell newPosition = getNextPosition(projectile.getCell(), projectile.getDirection());
                if (isObstacle(newPosition) || !isValidPosition(newPosition)) {
                    projectiles.remove(projectile);
                    continue;
                }
                for (Tank tank : tanks.values()) {
                    if (newPosition.equals(tank.getCell())) {
                        projectiles.remove(projectile);
                        tank.setHealth(tank.getHealth() - DAMAGE_PER_HIT);
                        if (!tank.isAlive()) {
                            tanks.remove(tank.getId());
                        }
                        break;
                    }
                }
                projectile.setCell(newPosition);
            }
            if (tanks.size() == 1) {
                winnerId = tanks.values().iterator().next().getId();
            }
        }

        public List<Tank> getTanks() {
            return new ArrayList<>(tanks.values());
        }

        public Tank getTank(int tankId) {
            return tanks.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return isObstacle(new Cell(x, y));
        }

        private Cell getNextPosition(Cell position, Direction direction) {
            switch (direction) {
                case NORTH: return new Cell(position.getX(), position.getY() - 1);
                case EAST:  return new Cell(position.getX() + 1, position.getY());
                case SOUTH: return new Cell(position.getX(), position.getY() + 1);
                case WEST:  return new Cell(position.getX() - 1, position.getY());
                default: throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean isValidPosition(Cell position) {
            return position.getX() >= 0 && position.getX() < WIDTH &&
                   position.getY() >= 0 && position.getY() < HEIGHT;
        }

        private boolean isObstacle(Cell position) {
            return OBSTACLES.contains(position);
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
                return 31 * x + y;
            }
        }

        public enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST;

            public Direction clockwise(int steps) {
                int newIndex = (ordinal() + steps) % 4;
                if (newIndex < 0) newIndex += 4;
                return values()[newIndex];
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

            public Tank(Tank other) {
                this.id = other.id;
                this.cell = other.cell;
                this.direction = other.direction;
                this.health = other.health;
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

            public void setHealth(int health) {
                this.health = health;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private Cell cell;
            private final Direction direction;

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
    }
}