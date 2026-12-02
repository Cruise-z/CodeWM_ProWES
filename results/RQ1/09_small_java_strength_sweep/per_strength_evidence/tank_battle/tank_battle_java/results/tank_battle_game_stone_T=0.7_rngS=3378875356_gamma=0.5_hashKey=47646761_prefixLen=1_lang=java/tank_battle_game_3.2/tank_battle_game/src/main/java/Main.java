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
                tank.setDirection(tank.getDirection().turnLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank == null || !tank.isAlive()) {
                return;
            }

            Cell newPosition = getNextPosition(tank.getCell(), tank.getDirection());
            if (!isObstacle(newPosition.getX(), newPosition.getY()) && isValidPosition(newPosition)) {
                tank.setCell(newPosition);
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank == null || !tank.isAlive()) {
                return;
            }

            Cell targetPosition = getNextPosition(tank.getCell(), tank.getDirection());
            if (!isObstacle(targetPosition.getX(), targetPosition.getY()) && isValidPosition(targetPosition)) {
                projectiles.add(new Projectile(tankId, new Cell(targetPosition), tank.getDirection()));
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Cell newPosition = getNextPosition(projectile.getCell(), projectile.getDirection());
                if (!isValidPosition(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                    projectiles.remove(projectile);
                    continue;
                }

                for (Tank tank : tanks.values()) {
                    if (tank.isAlive() && tank.getCell().equals(newPosition)) {
                        projectiles.remove(projectile);
                        tank.setHealth(tank.getHealth() - DAMAGE_PER_HIT);
                        if (!tank.isAlive()) {
                            winnerId = tank.getId() == 1 ? 2 : 1;
                        }
                        break;
                    }
                }

                if (projectiles.contains(projectile)) {
                    projectile.setCell(newPosition);
                }
            }
        }

        public List<Tank> getTanks() {
            return new ArrayList<>(tanks.values());
        }

        public Tank getTank(int tankId) {
            return tanks.getOrDefault(tankId, null);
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
            int x = cell.getX();
            int y = cell.getY();

            switch (direction) {
                case NORTH:
                    y--;
                    break;
                case EAST:
                    x++;
                    break;
                case SOUTH:
                    y++;
                    break;
                case WEST:
                    x--;
                    break;
            }

            return new Cell(x, y);
        }

        private boolean isValidPosition(Cell cell) {
            return cell.getX() >= 0 && cell.getX() < WIDTH && cell.getY() >= 0 && cell.getY() < HEIGHT;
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
            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (obj == null || getClass() != obj.getClass()) return false;
                Cell cell = (Cell) obj;
                return x == cell.x && y == cell.y;
            }

            @Override
            public int hashCode() {
                return 31 * x + y;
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
                this.cell = new Cell(other.cell.getX(), other.cell.getY());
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

        public enum Direction {
            NORTH, EAST, SOUTH, WEST;

            public Direction turnLeft() {
                switch (this) {
                    case NORTH: return WEST;
                    case EAST: return NORTH;
                    case SOUTH: return EAST;
                    case WEST: return SOUTH;
                }
                throw new IllegalStateException("Invalid direction");
            }

            public Direction turnRight() {
                switch (this) {
                    case NORTH: return EAST;
                    case EAST: return SOUTH;
                    case SOUTH: return WEST;
                    case WEST: return NORTH;
                }
                throw new IllegalStateException("Invalid direction");
            }
        }
    }
}