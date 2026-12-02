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
        private final Map<Integer, Tank> tanksById = new EnumMap<>(new ArrayList<>(List.of(DEFAULT_TANK_1, DEFAULT_TANK_2)), Integer.class);
        private final List<Projectile> projectiles = new ArrayList<>();
        private int winnerId = -1;

        public Arena() {
            reset();
        }

        public void reset() {
            tanksById.replace(1, DEFAULT_TANK_1.clone());
            tanksById.replace(2, DEFAULT_TANK_2.clone());
            projectiles.clear();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, seed is not used.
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
                Cell newPosition = getNextPosition(tank.getCell(), tank.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPosition(newPosition)) {
                    tank.setCell(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Cell newPosition = getNextPosition(tank.getCell(), tank.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPosition(newPosition)) {
                    projectiles.add(new Projectile(tankId, newPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            Iterator<Projectile> it = projectiles.iterator();
            while (it.hasNext()) {
                Projectile projectile = it.next();
                Cell newPosition = getNextPosition(projectile.getCell(), projectile.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPosition(newPosition)) {
                    projectile.setCell(newPosition);
                    Tank hitTank = tanksById.values().stream()
                            .filter(t -> t.getCell().equals(newPosition) && t.getId() != projectile.getOwnerId())
                            .findFirst()
                            .orElse(null);
                    if (hitTank != null) {
                        it.remove();
                        hitTank.damage(1);
                        if (!hitTank.isAlive()) {
                            winnerId = projectile.getOwnerId();
                        }
                    }
                } else {
                    it.remove();
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanksById.values().stream().toList());
        }

        public Tank getTank(int tankId) {
            return tanksById.get(tankId);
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
            public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                Cell cell = (Cell) o;
                return x == cell.x && y == cell.y;
            }

            @Override
            public int hashCode() {
                return Objects.hash(x, y);
            }
        }

        private static class Tank implements Cloneable {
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

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public Cell getCell() {
                return cell;
            }

            public void setCell(Cell cell) {
                this.cell = cell;
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void damage(int damage) {
                this.health -= damage;
            }

            @Override
            public Tank clone() {
                return new Tank(id, cell, direction, health);
            }
        }

        private static class Projectile {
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

            public Cell getCell() {
                return cell;
            }

            public void setCell(Cell cell) {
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
}