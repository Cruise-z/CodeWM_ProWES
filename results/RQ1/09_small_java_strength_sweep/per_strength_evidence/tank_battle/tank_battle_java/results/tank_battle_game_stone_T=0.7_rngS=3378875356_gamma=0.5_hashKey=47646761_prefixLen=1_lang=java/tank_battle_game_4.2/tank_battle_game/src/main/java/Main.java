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
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            this.seed = (int) seed;
            clearState();
            initializeDefaultFixture();
        }

        private void initializeDefaultFixture() {
            for (Tank tank : TANKS) {
                tank.reset();
            }
            winnerId = null;
        }

        private void clearState() {
            for (Tank tank : TANKS) {
                tank.clearProjectiles(allProjectiles);
            }
            allProjectiles.clear();
            projectileOwners.clear();
        }

        public void turnLeft(int tankId) {
            getTank(tankId).rotateLeft();
        }

        public void turnRight(int tankId) {
            getTank(tankId).rotateRight();
        }

        public void moveForward(int tankId) {
            getTank(tankId).moveForward(WIDTH, HEIGHT, OBSTACLES);
        }

        public void fire(int tankId) {
            getTank(tankId).fireProjectile(allProjectiles, OBSTACLES);
        }

        public void tick() {
            Iterator<Cell> it = allProjectiles.iterator();
            while (it.hasNext()) {
                Cell currentPosition = it.next();
                int ownerId = projectileOwners.get(currentPosition);

                Cell newPosition = currentPosition.moveInDirection();
                if (!isInBounds(newPosition) || isObstacle(newPosition)) {
                    it.remove();
                    projectileOwners.remove(currentPosition);
                    continue;
                }

                projectileOwners.remove(currentPosition);
                projectileOwners.put(newPosition, ownerId);
                it.remove();
                allProjectiles.remove(currentPosition);

                Tank targetTank = findTankAt(newPosition);
                if (targetTank != null && ownerId != targetTank.id) {
                    it.remove();
                    projectileOwners.remove(newPosition);
                    targetTank.takeDamage();
                    if (!targetTank.isAlive()) {
                        setWinner(targetTank.id);
                    }
                } else {
                    it.remove();
                    projectileOwners.put(newPosition, ownerId);
                    allProjectiles.add(newPosition);
                }
            }
        }

        private void setWinner(int tankId) {
            if (TANKS.stream().filter(Tank::isAlive).count() == 1) {
                Tank survivingTank = TANKS.stream().filter(Tank::isAlive)
                        .filter(tank -> tank.getId() != tankId)
                        .findFirst()
                        .orElseThrow(() -> new IllegalStateException("No tank should be alive"));
                this.winnerId = survivingTank.id;
            }
        }

        private Tank getTank(int tankId) {
            return TANKS.stream()
                    .filter(tank -> tank.getId() == tankId)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Invalid tank ID"));
        }

        private Cell getNextProjectileCell(int tankId) {
            Cell currentPosition = TANKS.get(tankId - 1).position;
            return currentPosition.moveInDirection(TANKS.get(tankId - 1).direction);
        }

        private void addProjectile(Cell cell, int ownerId) {
            if (isInBounds(cell) && !isObstacle(cell) && !allProjectiles.contains(cell)) {
                allProjectiles.add(cell);
                projectileOwners.put(cell, ownerId);
            }
        }

        private boolean isInBounds(Cell cell) {
            return cell.x >= 0 && cell.x < WIDTH && cell.y >= 0 && cell.y < HEIGHT;
        }

        public boolean isObstacle(int x, int y) {
            return isObstacle(new Cell(x, y));
        }

        private boolean isObstacle(Cell cell) {
            return OBSTACLES.contains(cell);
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
                projectiles.add(new Projectile(entry.getValue(), entry.getKey().x, entry.getKey().y, entry.getValue() == 1 ? TANKS.get(0).direction : TANKS.get(1).direction));
            }
            return projectiles;
        }

        public int getWinnerId() {
            return winnerId == null ? -1 : winnerId;
        }

        private Tank findTankAt(Cell cell) {
            return TANKS.stream()
                    .filter(tank -> Objects.equals(tank.position, cell))
                    .findFirst()
                    .orElse(null);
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

            public void rotateLeft() {
                direction = direction.rotateLeft();
            }

            public void rotateRight() {
                direction = direction.rotateRight();
            }

            public void moveForward(int width, int height, Set<Cell> obstacles) {
                Cell newPosition = position.moveInDirection(direction);
                if (isInBounds(width, height, newPosition) && !isObstacle(obstacles, newPosition)) {
                    position = newPosition;
                }
            }

            private boolean isInBounds(int width, int height, Cell newPosition) {
                return newPosition.x >= 0 && newPosition.x < width && newPosition.y >= 0 && newPosition.y < height;
            }

            private boolean isObstacle(Set<Cell> obstacles, Cell newPosition) {
                return obstacles.contains(newPosition);
            }

            public void takeDamage() {
                this.health -= 1;
            }

            public void clearProjectiles(Set<Cell> allProjectiles) {
                for (Projectile projectile : getProjectiles()) {
                    projectileOwners.remove(new Cell(projectile.getX(), projectile.getY()));
                    allProjectiles.remove(new Cell(projectile.getX(), projectile.getY()));
                }
            }

            public void fireProjectile(Set<Cell> allProjectiles, Set<Cell> obstacles) {
                Cell newPosition = getNextProjectileCell();
                if (isInBounds(WIDTH, HEIGHT, newPosition) && !isObstacle(OBSTACLES, newPosition)) {
                    projectileOwners.put(newPosition, this.id);
                    allProjectiles.add(newPosition);
                }
            }

            private Cell getNextProjectileCell() {
                return this.position.moveInDirection(this.direction);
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

            public void reset() {
                if (id == 1) {
                    position = new Cell(1, 1);
                    direction = Direction.EAST;
                } else if (id == 2) {
                    position = new Cell(5, 1);
                    direction = Direction.WEST;
                }
                health = 2;
            }
        }

        public static class Cell {
            public final int x;
            public final int y;

            public Cell(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public Cell moveInDirection(Direction direction) {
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
                        throw new IllegalStateException("Unsupported direction");
                }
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
            NORTH, EAST, SOUTH, WEST;

            public Direction rotateLeft() {
                switch (this) {
                    case NORTH:
                        return WEST;
                    case WEST:
                        return SOUTH;
                    case SOUTH:
                        return EAST;
                    case EAST:
                        return NORTH;
                }
                throw new IllegalStateException("Unsupported direction");
            }

            public Direction rotateRight() {
                switch (this) {
                    case NORTH:
                        return EAST;
                    case EAST:
                        return SOUTH;
                    case SOUTH:
                        return WEST;
                    case WEST:
                        return NORTH;
                }
                throw new IllegalStateException("Unsupported direction");
            }
        }
    }
}