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
        private static final Set<Cell> OBSTACLES = initializeObstacles();

        private final Map<Integer, Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            this.reset();
        }

        public void reset() {
            this.resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            tanks.clear();
            projectiles.clear();
            tanks.put(1, new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.put(2, new Tank(2, 5, 1, Direction.WEST, 2));
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().counterClockwise());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().clockwise());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null && !isObstacle(tank.getX(), tank.getY()) && isWithinBounds(getNextPositionX(tank), getNextPositionY(tank))) {
                tank.setPosition(getNextPositionX(tank), getNextPositionY(tank));
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                int x = getNextPositionX(tank);
                int y = getNextPositionY(tank);
                if (!isObstacle(x, y) && isWithinBounds(x, y)) {
                    projectiles.add(new Projectile(tankId, x, y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            Iterator<Projectile> it = projectiles.iterator();
            while (it.hasNext()) {
                Projectile projectile = it.next();
                int x = getNextProjectileX(projectile);
                int y = getNextProjectileY(projectile);
                if (!isObstacle(x, y) && isWithinBounds(x, y)) {
                    projectile.setPosition(x, y);
                    if (collideWithTank(projectile, it)) {
                        continue;
                    }
                } else {
                    it.remove();
                }
            }
            if (tanks.size() == 1) {
                for (Tank tank : tanks.values()) {
                    winnerId = tank.getId();
                    break;
                }
            }
        }

        public List<Tank> getTanks() {
            return new ArrayList<>(Collections.unmodifiableCollection(tanks.values()));
        }

        public Tank getTank(int tankId) {
            return tanks.getOrDefault(tankId, null);
        }

        public List<Projectile> getProjectiles() {
            return new ArrayList<>(Collections.unmodifiableCollection(projectiles));
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Cell(x, y));
        }

        private static Set<Cell> initializeObstacles() {
            Set<Cell> obstacles = new HashSet<>();
            obstacles.add(new Cell(1, 2));
            obstacles.add(new Cell(3, 3));
            obstacles.add(new Cell(0, 5));
            return Set.copyOf(obstacles);
        }

        private boolean collideWithTank(Projectile projectile, Iterator<Projectile> it) {
            for (Tank tank : tanks.values()) {
                if (tank.isAlive() && tank.getId() != projectile.getOwnerId() && tank.getX() == projectile.getX() && tank.getY() == projectile.getY()) {
                    it.remove();
                    tank.setHealth(tank.getHealth() - 1);
                    if (tank.getHealth() <= 0) {
                        tanks.remove(tank.getId());
                    }
                    return true;
                }
            }
            return false;
        }

        private int getNextProjectileX(Projectile projectile) {
            switch (projectile.getDirection()) {
                case.NORTH:
                    return projectile.getX();
                case.EAST:
                    return projectile.getX() + 1;
                case.SOUTH:
                    return projectile.getX();
                case.WEST:
                    return projectile.getX() - 1;
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private int getNextProjectileY(Projectile projectile) {
            switch (projectile.getDirection()) {
                case.NORTH:
                    return projectile.getY() - 1;
                case.EAST:
                    return projectile.getY();
                case.SOUTH:
                    return projectile.getY() + 1;
                case.WEST:
                    return projectile.getY();
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private int getNextPositionX(Tank tank) {
            switch (tank.getDirection()) {
                case.NORTH:
                    return tank.getX();
                case.EAST:
                    return tank.getX() + 1;
                case.SOUTH:
                    return tank.getX();
                case.WEST:
                    return tank.getX() - 1;
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private int getNextPositionY(Tank tank) {
            switch (tank.getDirection()) {
                case.NORTH:
                    return tank.getY() - 1;
                case.EAST:
                    return tank.getY();
                case.SOUTH:
                    return tank.getY() + 1;
                case.WEST:
                    return tank.getY();
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private boolean isWithinBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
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

        public static class Tank {
            private final int id;
            private int x;
            private int y;
            private Direction direction;
            private int health;

            public Tank(int id, int x, int y, Direction direction, int health) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.direction = direction;
                this.health = health;
            }

            public int getId() {
                return id;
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

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void setHealth(int health) {
                this.health = health;
            }

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private int x;
            private int y;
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

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST;

            public Direction clockwise() {
                switch (this) {
                    case.NORTH:
                        return EAST;
                    case.EAST:
                        return SOUTH;
                    case.SOUTH:
                        return WEST;
                    case.WEST:
                        return NORTH;
                }
                throw new IllegalStateException("Invalid direction");
            }

            public Direction counterClockwise() {
                switch (this) {
                    case.NORTH:
                        return WEST;
                    case.WEST:
                        return SOUTH;
                    case.SOUTH:
                        return EAST;
                    case.EAST:
                        return NORTH;
                }
                throw new IllegalStateException("Invalid direction");
            }
        }
    }
}