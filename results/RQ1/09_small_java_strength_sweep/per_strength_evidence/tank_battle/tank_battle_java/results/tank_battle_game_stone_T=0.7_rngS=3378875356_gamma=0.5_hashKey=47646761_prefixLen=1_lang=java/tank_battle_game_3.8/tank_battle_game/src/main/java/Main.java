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
        private int winnerId = -1;

        public Arena() {
            reset();
        }

        public void reset() {
            for (Tank tank : TANKS) {
                tank.reset();
            }
            clearProjectiles();
            winnerId = -1;
            // Seed not used in this fixed scenario
        }

        public void resetWithSeed(long seed) {
            // Store seed for future scenarios that might use it
            this.seed = (int) seed;
            reset();
        }

        public void turnLeft(int tankId) {
            getTank(tankId).turnLeft();
        }

        public void turnRight(int tankId) {
            getTank(tankId).turnRight();
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            Cell newPosition = getNextPosition(tank.getCell(), tank.direction);
            if (isInBounds(newPosition) && !isObstacle(newPosition)) {
                tank.setPosition(newPosition);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            Cell targetCell = getNextPosition(tank.getCell(), tank.direction);
            if (isInBounds(targetCell) && !isObstacle(targetCell)) {
                projectileOwners.put(targetCell, tank.getId());
                allProjectiles.add(new Cell(targetCell));
            }
        }

        public void tick() {
            Iterator<Cell> iterator = allProjectiles.iterator();
            while (iterator.hasNext()) {
                Cell currentProjectile = iterator.next();
                int ownerId = projectileOwners.remove(currentProjectile);
                Cell newPosition = getNextPosition(currentProjectile, getDirectionFromCell(ownerId));
                if (!isInBounds(newPosition) || isObstacle(newPosition)) {
                    iterator.remove();
                    continue;
                }

                for (Tank tank : TANKS) {
                    if (newPosition.equals(tank.getCell())) {
                        iterator.remove();
                        tank.takeDamage();
                        if (!tank.isAlive()) {
                            winnerId = ownerOfProjectile(ownerId);
                            TANKS.remove(tank);
                        }
                        break;
                    }
                }

                if (!isInBounds(newPosition) || isObstacle(newPosition)) {
                    iterator.remove();
                } else {
                    projectileOwners.put(newPosition, ownerId);
                    currentProjectile.setPosition(newPosition.x, newPosition.y);
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(TANKS);
        }

        public Tank getTank(int tankId) {
            return TANKS.stream()
                       .filter(tank -> tank.getId() == tankId)
                       .findFirst()
                       .orElseThrow(() -> new IllegalArgumentException("Invalid tank ID"));
        }

        public List<Projectile> getProjectiles() {
            List<Projectile> projectiles = new ArrayList<>();
            for (Map.Entry<Cell, Integer> entry : projectileOwners.entrySet()) {
                projectiles.add(new Projectile(entry.getValue(), entry.getKey().x, entry.getKey().y, getDirectionFromCell(entry.getValue())));
            }
            return projectiles;
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return isObstacle(new Cell(x, y));
        }

        private Cell getNextPosition(Cell cell, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Cell(cell.getX(), cell.getY() - 1);
                case SOUTH:
                    return new Cell(cell.getX(), cell.getY() + 1);
                case EAST:
                    return new Cell(cell.getX() + 1, cell.getY());
                case WEST:
                    return new Cell(cell.getX() - 1, cell.getY());
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isInBounds(Cell cell) {
            return cell.x >= 0 && cell.x < WIDTH && cell.y >= 0 && cell.y < HEIGHT;
        }

        private boolean isObstacle(Cell cell) {
            return OBSTACLES.contains(cell);
        }

        private void clearProjectiles() {
            allProjectiles.clear();
            projectileOwners.clear();
        }

        private int ownerOfProjectile(int projectId) {
            return TANKS.stream()
                       .filter(tank -> tank.getId() == projectId)
                       .findFirst()
                       .orElseThrow(() -> new IllegalArgumentException("Invalid Projectile ID")).getId();
        }

        private Direction getDirectionFromCell(int id) {
            return TANKS.stream()
                       .filter(tank -> tank.getId() == id)
                       .findFirst()
                       .orElseThrow(() -> new IllegalArgumentException("Invalid Projectile ID")).getDirection();
        }

        private static class Cell {
            public int x, y;

            public Cell(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public void setPosition(int x, int y) {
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

            public void turnLeft() {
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

            public void turnRight() {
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

            public void takeDamage() {
                health -= 1;
            }

            public void setPosition(Cell position) {
                this.position = position;
            }

            public void reset() {
                switch (id) {
                    case 1:
                        this.position = new Cell(1, 1);
                        this.direction = Direction.EAST;
                        this.health = 2;
                        break;
                    case 2:
                        this.position = new Cell(5, 1);
                        this.direction = Direction.WEST;
                        this.health = 2;
                        break;
                }
            }
        }

        public static class Projectile {
            private final int ownerId;
            private final int x;
            private final int y;
            private final Direction direction;

            public Projectile(int ownerId, int x, int y, Direction direction) {
                this.ownerId = ownerId;
                this.x = x;
                this.y = y;
                this.direction = direction;
            }

            public int getOwnerId() {
                return ownerId;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public Direction getDirection() {
                return direction;
            }
        }

        public enum Direction {
            NORTH, SOUTH, EAST, WEST
        }
    }
}