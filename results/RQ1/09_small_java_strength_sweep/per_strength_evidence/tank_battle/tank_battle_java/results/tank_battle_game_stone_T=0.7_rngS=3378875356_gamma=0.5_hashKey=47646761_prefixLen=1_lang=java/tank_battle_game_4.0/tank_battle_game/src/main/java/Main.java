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

        private int winnerId = -1;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            // Seed storage and usage logic here if needed in the future
            clearState();
            initializeDefaultState();
        }

        private void clearState() {
            for (Tank tank : TANKS) {
                tank.reset();
            }
            allProjectiles.clear();
            projectileOwners.clear();
            winnerId = -1;
        }

        private void initializeDefaultState() {
            for (Tank tank : TANKS) {
                tank.setPosition(new Cell(tank.getId() == 1 ? 1 : 5, 1));
                tank.setDirection(tank.getId() == 1 ? Direction.EAST : Direction.WEST);
                tank.setHealth(2);
            }
        }

        public void turnLeft(int tankId) {
            getTank(tankId).rotateLeft();
        }

        public void turnRight(int tankId) {
            getTank(tankId).rotateRight();
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            Cell newPosition = getNextPositionForMove(tank.getX(), tank.getY(), tank.getDirection());
            if (!isObstacle(newPosition) && isValidPosition(newPosition)) {
                tank.setPosition(newPosition);
            }
        }

        private Cell getNextPositionForMove(int x, int y, Direction direction) {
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
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            Cell targetCell = getNextPositionForMove(tank.getX(), tank.getY(), tank.getDirection());
            if (isValidPosition(targetCell) && !isObstacle(targetCell)) {
                projectileOwners.put(targetCell, tank.getId());
                allProjectiles.add(targetCell);
            }
        }

        public void tick() {
            Iterator<Cell> it = allProjectiles.iterator();
            while (it.hasNext()) {
                Cell currentProjectile = it.next();
                int ownerId = projectileOwners.remove(currentProjectile);
                Cell nextPosition = getNextProjectilePosition(currentProjectile, getTank(ownerId).getDirection());
                if (isObstacle(nextPosition) || !isValidPosition(nextPosition)) {
                    it.remove();
                    continue;
                }
                projectileOwners.put(nextPosition, ownerId);
                it.remove();
                it.add(nextPosition);

                Tank hitTank = findTankAtPosition(nextPosition.x, nextPosition.y);
                if (hitTank != null) {
                    it.remove();
                    projectileOwners.remove(hitTank.getPosition());
                    hitTank.takeDamage();
                    if (!hitTank.isAlive()) {
                        setWinner(tankIdToOpponentId(ownerId));
                    }
                }
            }
        }

        private Cell getNextProjectilePosition(Cell cell, Direction direction) {
            return switch (direction) {
                case NORTH -> new Cell(cell.getX(), cell.getY() - 1);
                case SOUTH -> new Cell(cell.getX(), cell.getY() + 1);
                case EAST -> new Cell(cell.getX() + 1, cell.getY());
                case WEST -> new Cell(cell.getX() - 1, cell.getY());
                default -> throw new IllegalArgumentException("Invalid direction");
            };
        }

        private void setWinner(int tankId) {
            if (tankId >= 1 && tankId <= 2) {
                this.winnerId = tankId;
            }
        }

        private int tankIdToOpponentId(int tankId) {
            return (tankId == 1) ? 2 : 1;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(TANKS);
        }

        public Tank getTank(int tankId) {
            return TANKS.stream()
                       .filter(tank -> tank.getId() == tankId)
                       .findFirst()
                       .orElseThrow(() -> new IllegalArgumentException("Tank not found with id: " + tankId));
        }

        public List<Projectile> getProjectiles() {
            List<Projectile> projectiles = new ArrayList<>();
            for (Map.Entry<Cell, Integer> entry : projectileOwners.entrySet()) {
                projectiles.add(new Projectile(entry.getValue(), entry.getKey()));
            }
            return projectiles;
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return isObstacle(new Cell(x, y));
        }

        private boolean isValidPosition(Cell cell) {
            return cell.x >= 0 && cell.x < WIDTH && cell.y >= 0 && cell.y < HEIGHT;
        }

        private boolean isObstacle(Cell cell) {
            return OBSTACLES.contains(cell);
        }

        private Tank findTankAtPosition(int x, int y) {
            return TANKS.stream()
                       .filter(tank -> tank.getX() == x && tank.getY() == y)
                       .findFirst()
                       .orElse(null);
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
                return Objects.hash(x, y);
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }
        }

        public static class Tank {
            private final int id;
            private Cell position;
            private Direction direction;
            private int health;

            private Tank(int id, Cell position, Direction direction, int health) {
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

            public void rotateLeft() {
                switch (direction) {
                    case NORTH:
                        direction = Direction.WEST;
                        break;
                    case SOUTH:
                        direction = Direction.EAST;
                        break;
                    case EAST:
                        direction = Direction.NORTH;
                        break;
                    case WEST:
                        direction = Direction.SOUTH;
                        break;
                }
            }

            public void rotateRight() {
                switch (direction) {
                    case NORTH:
                        direction = Direction.EAST;
                        break;
                    case SOUTH:
                        direction = Direction.WEST;
                        break;
                    case EAST:
                        direction = Direction.SOUTH;
                        break;
                    case WEST:
                        direction = Direction.NORTH;
                        break;
                }
            }

            public void setPosition(Cell position) {
                this.position = position;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void setHealth(int health) {
                this.health = health;
            }

            public void takeDamage() {
                health = Math.max(0, health - 1);
            }

            public void reset() {
                this.position = null;
                this.direction = null;
                this.health = 0;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private final Cell position;

            private Projectile(int ownerId, Cell position) {
                this.ownerId = ownerId;
                this.position = position;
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
                return null;  // Projectiles do not have direction in this game
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}