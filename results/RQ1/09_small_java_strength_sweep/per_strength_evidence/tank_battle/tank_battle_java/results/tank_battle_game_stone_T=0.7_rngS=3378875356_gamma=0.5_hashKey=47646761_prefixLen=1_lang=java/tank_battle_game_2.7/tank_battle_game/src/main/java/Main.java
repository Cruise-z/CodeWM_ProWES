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
        private static final int INITIAL_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, new Cell(1, 1), Direction.EAST));
            tanks.add(new Tank(2, new Cell(5, 1), Direction.WEST));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, seed does not affect the outcome
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Cell newPosition = getNextPosition(tank.getCell(), tank.getDirection());
                if (!isObstacle(newPosition.x, newPosition.y) && isValidPosition(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Cell newPosition = getNextPosition(tank.getCell(), tank.getDirection());
                if (!isObstacle(newPosition.x, newPosition.y) && isValidPosition(newPosition)) {
                    projectiles.add(new Projectile(tank.getId(), newPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Cell newPosition = getNextPosition(projectile.getCell(), projectile.getDirection());
                if (isObstacle(newPosition.x, newPosition.y) || !isValidPosition(newPosition)) {
                    projectiles.remove(projectile);
                } else {
                    projectile.setPosition(newPosition);
                    Tank hitTank = findTankAtPosition(newPosition);
                    if (hitTank != null) {
                        projectiles.remove(projectile);
                        hitTank.takeDamage();
                        if (!hitTank.isAlive()) {
                            winnerId = findOtherTank(hitTank.getId()).getId();
                        }
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return findTankById(tankId);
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
                    return new Cell(cell.x, cell.y - 1);
                case EAST:
                    return new Cell(cell.x + 1, cell.y);
                case SOUTH:
                    return new Cell(cell.x, cell.y + 1);
                case WEST:
                    return new Cell(cell.x - 1, cell.y);
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private boolean isValidPosition(Cell cell) {
            return cell.x >= 0 && cell.x < WIDTH && cell.y >= 0 && cell.y < HEIGHT;
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank findTankAtPosition(Cell position) {
            for (Tank tank : tanks) {
                if (tank.getCell().equals(position)) {
                    return tank;
                }
            }
            return null;
        }

        private Tank findOtherTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() != tankId) {
                    return tank;
                }
            }
            return null;
        }

        private static class Cell {
            final int x;
            final int y;

            Cell(int x, int y) {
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
                int result = x;
                result = 31 * result + y;
                return result;
            }
        }
    }

    public static class Tank {
        private final int id;
        private Cell cell;
        private Direction direction;
        private int health;

        public Tank(int id, Cell cell, Direction direction) {
            this.id = id;
            this.cell = cell;
            this.direction = direction;
            this.health = INITIAL_HEALTH;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return cell.x;
        }

        public int getY() {
            return cell.y;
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

        public void setPosition(Cell cell) {
            this.cell = cell;
        }

        public void takeDamage() {
            health -= 1;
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
            return cell.x;
        }

        public int getY() {
            return cell.y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(Cell cell) {
            this.cell = cell;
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