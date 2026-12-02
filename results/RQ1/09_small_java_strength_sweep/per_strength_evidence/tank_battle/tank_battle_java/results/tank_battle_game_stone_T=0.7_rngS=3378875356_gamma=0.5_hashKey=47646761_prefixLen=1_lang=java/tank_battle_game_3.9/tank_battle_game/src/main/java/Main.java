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
                    projectileOwners.remove(nextPosition);
                    applyDamageTo(hitTank, ownerId);
                    if (!hitTank.isAlive()) {
                        if (TANKS.contains(TANKS.stream().filter(t -> t.getId() != hitTank.getId()).findFirst().orElseThrow())) {
                            winnerId = TANKS.stream().filter(t -> t.getId() != hitTank.getId()).findFirst().get().getId();
                        }
                    }
                }
            }
        }

        private Cell getNextProjectilePosition(Cell currentPosition, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Cell(currentPosition.x, currentPosition.y - 1);
                case SOUTH:
                    return new Cell(currentPosition.x, currentPosition.y + 1);
                case EAST:
                    return new Cell(currentPosition.x + 1, currentPosition.y);
                case WEST:
                    return new Cell(currentPosition.x - 1, currentPosition.y);
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private void applyDamageTo(Tank hitTank, int ownerId) {
            if (ownerId != hitTank.getId()) {
                hitTank.takeDamage(1);
            }
        }

        private Tank findTankAtPosition(int x, int y) {
            for (Tank tank : TANKS) {
                if (tank.isAtPosition(x, y) && tank.isAlive()) {
                    return tank;
                }
            }
            return null;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(TANKS);
        }

        public Tank getTank(int tankId) {
            return TANKS.stream()
                    .filter(t -> t.getId() == tankId)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Tank not found"));
        }

        public List<Projectile> getProjectiles() {
            List<Projectile> projectiles = new ArrayList<>();
            for (Map.Entry<Cell, Integer> entry : projectileOwners.entrySet()) {
                projectiles.add(new Projectile(entry.getValue(), entry.getKey().x, entry.getKey().y, getDirectionFromCell(entry.getKey())));
            }
            return projectiles;
        }

        private Direction getDirectionFromCell(Cell cell) {
            for (Tank tank : TANKS) {
                if (allProjectiles.stream().filter(c -> projectileOwners.get(c) == tank.getId()).anyMatch(c -> Objects.equals(c, cell))) {
                    return tank.getDirection();
                }
            }
            throw new IllegalStateException("Projectile without tank owner");
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Cell(x, y));
        }

        private boolean isValidPosition(Cell cell) {
            return cell.x >= 0 && cell.x < WIDTH && cell.y >= 0 && cell.y < HEIGHT;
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

            void setPosition(Cell position) {
                this.position = position;
            }

            void setDirection(Direction direction) {
                this.direction = direction;
            }

            void setHealth(int health) {
                this.health = health;
            }

            void takeDamage(int damage) {
                this.health -= damage;
            }

            void rotateLeft() {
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

            void rotateRight() {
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

            void reset() {
                setPosition(null);
                setDirection(Direction.EAST);
                setHealth(0);
            }

            boolean isAtPosition(int x, int y) {
                return getX() == x && getY() == y;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private final int x;
            private final int y;
            private final Direction direction;

            private Projectile(int ownerId, int x, int y, Direction direction) {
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
            WEST
        }
    }
}