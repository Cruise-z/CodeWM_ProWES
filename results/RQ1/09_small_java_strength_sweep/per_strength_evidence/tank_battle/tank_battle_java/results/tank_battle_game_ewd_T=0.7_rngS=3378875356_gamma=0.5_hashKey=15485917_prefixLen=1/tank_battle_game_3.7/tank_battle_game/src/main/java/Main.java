import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private Set<Point> obstacles;
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            obstacles = EnumSet.of(
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
            );

            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));

            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, we ignore the seed as it behaves the same way as reset()
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction newDirection;
                switch (tank.getDirection()) {
                    case NORTH: newDirection = Direction.WEST; break;
                    case WEST: newDirection = Direction.SOUTH; break;
                    case SOUTH: newDirection = Direction.EAST; break;
                    default: newDirection = Direction.NORTH; break; // EAST
                }
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction newDirection;
                switch (tank.getDirection()) {
                    case NORTH: newDirection = Direction.EAST; break;
                    case EAST: newDirection = Direction.SOUTH; break;
                    case SOUTH: newDirection = Direction.WEST; break;
                    default: newDirection = Direction.NORTH; break; // WEST
                }
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point nextPosition = getNextPosition(tank);
                if (!isOutOfBound(nextPosition) && !isObstacle(nextPosition)) {
                    tank.setPosition(nextPosition.x, nextPosition.y);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point projectilePosition = getNextPosition(tank);
                if (!isOutOfBound(projectilePosition) && !isObstacle(projectilePosition)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePosition.x, projectilePosition.y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = getNextProjectilePosition(projectile);
                if (!isOutOfBound(newPosition) && !isObstacle(newPosition)) {
                    projectile.setPosition(newPosition.x, newPosition.y);
                    
                    for (Tank tank : tanks) {
                        if (!tank.isAlive()) {
                            continue;
                        }
                        
                        if (tank.getX() == newPosition.x && tank.getY() == newPosition.y) {
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                determineWinner();
                            }
                            toRemove.add(projectile);
                            break;
                        }
                    }
                } else {
                    toRemove.add(projectile);
                }
            }
            projectiles.removeAll(toRemove);
        }

        private void determineWinner() {
            if (tanks.size() == 1 && tanks.get(0).isAlive()) {
                winnerId = tanks.get(0).getId();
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
            return obstacles.contains(new Point(x, y));
        }

        private Point getNextPosition(Tank tank) {
            Direction direction = tank.getDirection();
            switch (direction) {
                case NORTH: return new Point(tank.getX(), tank.getY() - 1);
                case SOUTH: return new Point(tank.getX(), tank.getY() + 1);
                case WEST: return new Point(tank.getX() - 1, tank.getY());
                default: return new Point(tank.getX() + 1, tank.getY()); // EAST
            }
        }

        private Point getNextProjectilePosition(Projectile projectile) {
            Direction direction = projectile.getDirection();
            switch (direction) {
                case NORTH: return new Point(projectile.getX(), projectile.getY() - 1);
                case SOUTH: return new Point(projectile.getX(), projectile.getY() + 1);
                case WEST: return new Point(projectile.getX() - 1, projectile.getY());
                default: return new Point(projectile.getX() + 1, projectile.getY()); // EAST
            }
        }

        private boolean isOutOfBound(Point point) {
            return point.x < 0 || point.x >= WIDTH || point.y < 0 || point.y >= HEIGHT;
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private static class Point {
            private int x, y;

            private Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Point)) return false;
                Point point = (Point) o;
                return x == point.x &&
                       y == point.y;
            }

            @Override
            public int hashCode() {
                int result = Integer.hashCode(x);
                result = 31 * result + Integer.hashCode(y);
                return result;
            }
        }

        public static class Tank {
            private int id, x, y;
            private int health = 2;
            private Direction direction;

            private Tank(int id, int x, int y, Direction direction) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.direction = direction;
            }

            private void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            private void setDirection(Direction direction) {
                this.direction = direction;
            }

            private void takeDamage(int damage) {
                this.health = Math.max(0, health - damage);
            }

            private boolean isAlive() {
                return health > 0;
            }

            private int getId() {
                return id;
            }

            private int getX() {
                return x;
            }

            private int getY() {
                return y;
            }

            private Direction getDirection() {
                return direction;
            }

            private int getHealth() {
                return health;
            }
        }

        public static class Projectile {
            private int ownerId, x, y;
            private Direction direction;

            private Projectile(int ownerId, int x, int y, Direction direction) {
                this.ownerId = ownerId;
                this.x = x;
                this.y = y;
                this.direction = direction;
            }

            private void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            private int getOwnerId() {
                return ownerId;
            }

            private int getX() {
                return x;
            }

            private int getY() {
                return y;
            }

            private Direction getDirection() {
                return direction;
            }
        }

        public static enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST
        }
    }

    public static void main(String[] args) {
        // Constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }
}