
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
        private final Map<Integer, Tank> tanksById;
        private final Set<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            tanksById = new EnumMap<>(Direction.class);
            projectiles = new HashSet<>();
            for (Tank tank : TANKS) {
                tanksById.put(tank.getId(), tank);
            }
            winnerId = -1;
        }

        public void reset() {
            tanksById.clear();
            projectiles.clear();
            for (Tank tank : TANKS) {
                tanksById.put(tank.getId(), new Tank(tank.getId(), tank.getCell(), tank.getDirection(), tank.getHealth()));
            }
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For simplicity, seed is ignored as the reset logic doesn't change with the seed for this fixture
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Cell newPosition = getNextCell(tank.getCell(), tank.getDirection());
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isValidPosition(newPosition)) {
                    tank.setCell(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Cell targetCell = getNextCell(tank.getCell(), tank.getDirection());
                if (isValidPosition(targetCell) && !isObstacle(targetCell.getX(), targetCell.getY())) {
                    projectiles.add(new Projectile(tank.getId(), targetCell.getX(), targetCell.getY(), tank.getDirection()));
                }
            }
        }

        public void tick() {
            Iterator<Projectile> iterator = projectiles.iterator();
            while (iterator.hasNext()) {
                Projectile projectile = iterator.next();
                int x = projectile.getX();
                int y = projectile.getY();
                int ownerId = projectile.getOwnerId();
                Direction direction = projectile.getDirection();

                int newX = x;
                int newY = y;
                switch (direction) {
                    case NORTH:
                        newY--;
                        break;
                    case SOUTH:
                        newY++;
                        break;
                    case EAST:
                        newX++;
                        break;
                    case WEST:
                        newX--;
                        break;
                }
                projectile.setCell(newX, newY);

                if (isObstacle(newX, newY) || !isValidPosition(new Projectile(ownerId, newX, newY, direction))) {
                    iterator.remove();
                    continue;
                }
                for (Tank tank : TANKS) {
                    if (tank.isAlive() && tank.getCell().equals(new Projectile(ownerId, newX, newY, direction).getCell())) {
                        iterator.remove();
                        if (ownerId != tank.getId()) {
                            tank.setHealth(tank.getHealth() - 1);
                            if (tank.getHealth() <= 0) {
                                tank.setAlive(false);
                                determineWinner();
                            }
                        }
                        break;
                    }
                }
            }
        }

        private void determineWinner() {
            int liveTanksCount = 0;
            for (Tank tank : TANKS) {
                if (tank.isAlive()) {
                    liveTanksCount++;
                    winnerId = tank.getId();
                }
            }
            if (liveTanksCount != 1) {
                winnerId = -1;
            }
        }

        private Cell getNextCell(Cell cell, Direction direction) {
            int x = cell.getX();
            int y = cell.getY();
            switch (direction) {
                case NORTH:
                    return new Cell(x, y - 1);
                case SOUTH:
                    return new Cell(x, y + 1);
                case EAST:
                    return new Cell(x + 1, y);
                case WEST:
                    return new Cell(x - 1, y);
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private boolean isValidPosition(Cell cell) {
            int x = cell.getX();
            int y = cell.getY();
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        public List<Tank> getTanks() {
            return List.copyOf(TANKS);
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
            return List.copyOf(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Cell(x, y));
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

    public static class Tank {
        private final int id;
        private Cell cell;
        private final Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, Cell cell, Direction direction, int health) {
            this.id = id;
            this.cell = cell;
            this.direction = direction;
            this.health = health;
            this.alive = true;
        }

        private Cell getCell() {
            return cell;
        }

        private void setCell(Cell cell) {
            if (alive) {
                this.cell = cell;
            }
        }

        private void setHealth(int health) {
            if (alive) {
                this.health = Math.max(0, health);
            }
        }

        private void setAlive(boolean alive) {
            this.alive = alive;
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
            return alive;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Tank)) return false;
            Tank tank = (Tank) o;
            return id == tank.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Cell cell;
        private final Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.cell = new Cell(x, y);
            this.direction = direction;
        }

        private void setCell(int x, int y) {
            this.cell = new Cell(x, y);
        }

        private Cell getCell() {
            return cell;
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

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Projectile)) return false;
            Projectile other = (Projectile) o;
            return ownerId == other.ownerId && Objects.equals(cell, other.cell);
        }

        @Override
        public int hashCode() {
            return Objects.hash(ownerId, cell, direction);
        }
    }

    static class Cell {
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
            if (!(o instanceof Cell)) return false;
            Cell cell = (Cell) o;
            return x == cell.x && y == cell.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }
}