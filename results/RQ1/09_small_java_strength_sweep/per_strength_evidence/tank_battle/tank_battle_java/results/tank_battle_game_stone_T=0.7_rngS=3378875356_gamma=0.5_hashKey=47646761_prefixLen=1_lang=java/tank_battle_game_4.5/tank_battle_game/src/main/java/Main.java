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
                it.add(newPosition);

                Tank hitTank = findTankAt(newPosition.x, newPosition.y);
                if (hitTank != null) {
                    it.remove();
                    projectileOwners.remove(newPosition);
                    hitTank.takeDamage();
                    if (!hitTank.isAlive()) {
                        setWinner(hitTank.id ^ 3);  // Assuming only two tanks with ids 1 and 2
                    }
                }
            }
        }

        private void setWinner(int winnerId) {
            this.winnerId = winnerId;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(TANKS);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : TANKS) {
                if (tank.id == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Tank not found with id: " + tankId);
        }

        public List<Projectile> getProjectiles() {
            List<Projectile> projectiles = new ArrayList<>();
            for (Map.Entry<Cell, Integer> entry : projectileOwners.entrySet()) {
                projectiles.add(new Projectile(entry.getValue(), entry.getKey().x, entry.getKey().y, entry.getKey().direction));
            }
            return projectiles;
        }

        public int getWinnerId() {
            return winnerId == null ? -1 : winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return isObstacle(new Cell(x, y));
        }

        private boolean isObstacle(Cell cell) {
            return OBSTACLES.contains(cell);
        }

        private Tank findTankAt(int x, int y) {
            for (Tank tank : TANKS) {
                if (tank.isAt(x, y) && tank.isAlive()) {
                    return tank;
                }
            }
            return null;
        }

        private boolean isInBounds(Cell cell) {
            return cell.x >= 0 && cell.x < WIDTH && cell.y >= 0 && cell.y < HEIGHT;
        }

        private static class Cell {
            final int x;
            final int y;
            final Direction direction;

            Cell(int x, int y) {
                this(x, y, null);
            }

            Cell(int x, int y, Direction direction) {
                this.x = x;
                this.y = y;
                this.direction = direction;
            }

            Cell moveInDirection() {
                Objects.requireNonNull(direction, "Cell direction is not defined");
                switch (direction) {
                    case NORTH:
                        return new Cell(x, y - 1);
                    case EAST:
                        return new Cell(x + 1, y);
                    case SOUTH:
                        return new Cell(x, y + 1);
                    case WEST:
                        return new Cell(x - 1, y);
                    default:
                        throw new IllegalStateException("Invalid direction: " + direction);
                }
            }

            @Override
            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (obj == null || getClass() != obj.getClass()) return false;
                Cell that = (Cell) obj;
                return x == that.x && y == that.y && direction == that.direction;
            }

            @Override
            public int hashCode() {
                return Objects.hash(x, y, direction);
            }
        }

        private static class Tank {
            final int id;
            Cell position;
            int health;

            private final Set<Cell> myProjectiles;

            Tank(int id, Cell position, Direction direction, int health) {
                this.id = id;
                this.position = new Cell(position.x, position.y, direction);
                this.health = health;
                this.myProjectiles = new LinkedHashSet<>();
            }

            void rotateLeft() {
                position.direction = Direction.valueOf((position.direction.ordinal() + 3) % 4);
            }

            void rotateRight() {
                position.direction = Direction.valueOf((position.direction.ordinal() + 1) % 4);
            }

            void moveForward(int width, int height, Set<Cell> obstacles) {
                Cell newPosition = position.moveInDirection();
                if (isInBounds(width, height, newPosition) && !isObstacle(obstacles, newPosition)) {
                    clearProjectiles(allProjectiles);
                    clearProjectileOwner(newPosition);
                    position = newPosition;
                }
            }

            private void takeDamage() {
                this.health--;
            }

            boolean isAt(int x, int y) {
                return x == position.x && y == position.y;
            }

            boolean isAlive() {
                return health > 0;
            }

            void fireProjectile(Set<Cell> allProjectiles, Set<Cell> obstacles) {
                if (isInBounds(WIDTH, HEIGHT, nextCell()) && !isObstacle(obstacles, nextCell())) {
                    Cell projectilePosition = nextCell();
                    projectileOwners.put(projectilePosition, id);
                    projectilePosition.direction = position.direction;
                    allProjectiles.add(projectilePosition);
                    myProjectiles.add(projectilePosition);
                }
            }

            private Cell nextCell() {
                return new Cell(this.getX(), this.getY()).moveInDirection();
            }

            private boolean isInBounds(int width, int height, Cell newPosition) {
                return newPosition.x >= 0 && newPosition.x < width && newPosition.y >= 0 && newPosition.y < height;
            }

            private boolean isObstacle(Set<Cell> obstacles, Cell newPosition) {
                return obstacles.contains(newPosition);
            }

            private void clearProjectileOwner(Cell position) {
                projectileOwners.remove(position);
            }

            void clearProjectiles(Set<Cell> allProjectiles) {
                for (Cell projectile : myProjectiles) {
                    projectileOwners.remove(projectile);
                    allProjectiles.remove(projectile);
                }
                myProjectiles.clear();
            }

            void reset() {
                clearProjectiles(allProjectiles);

                switch (id) {
                    case 1:
                        this.position = new Cell(DEFAULT_TANK_1.getX(), DEFAULT_TANK_1.getY(), DEFAULT_TANK_1.getDirection());
                        break;
                    case 2:
                        this.position = new Cell(DEFAULT_TANK_2.getX(), DEFAULT_TANK_2.getY(), DEFAULT_TANK_2.getDirection());
                        break;
                }

                this.health = 2;
            }

            public int getX() {
                return position.x;
            }

            public int getY() {
                return position.y;
            }

            public Direction getDirection() {
                return position.direction;
            }

            public int getHealth() {
                return health;
            }
        }

        private static class Projectile {
            private final int ownerId;
            private final int x;
            private final int y;
            private final Direction direction;

            Projectile(int ownerId, int x, int y, Direction direction) {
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
            NORTH,
            EAST,
            SOUTH,
            WEST;

            static Direction valueOf(int index) {
                return values()[index];
            }
        }
    }
}