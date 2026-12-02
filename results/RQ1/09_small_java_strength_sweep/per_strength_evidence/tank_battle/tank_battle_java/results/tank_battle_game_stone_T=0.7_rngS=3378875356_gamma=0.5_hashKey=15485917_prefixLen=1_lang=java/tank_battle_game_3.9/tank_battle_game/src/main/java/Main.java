import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Map<Integer, Point> OBSTACLE_MAP = Map.of(
            1, new Point(1, 2),
            2, new Point(3, 3),
            3, new Point(0, 5)
        );
        
        private int winnerId;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private final Map<Integer, Tank> tankMap;

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.tankMap = new EnumMap<>(Integer.class);
            reset();
        }

        public void reset() {
            winnerId = -1;
            tanks.clear();
            projectiles.clear();

            // Initialize two tanks
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, 2));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, 2));

            // Initialize map
            tanks.forEach(tank -> tankMap.put(tank.getId(), tank));
        }

        public void resetWithSeed(long seed) {
            // This method currently behaves the same as reset() since we don't use randomness.
            // Seed storage can be used for future enhancements.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Point newPosition = calculateNextPosition(tank);
                if (!isObstacle(newPosition.x, newPosition.y)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Point projectilePos = calculateNextPosition(tank);
                if (!isObstacle(projectilePos.x, projectilePos.y)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePos, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            
            for (Projectile projectile : projectiles) {
                Point newPos = calculateNextPosition(projectile);
                
                if (isWithinBounds(newPos.x, newPos.y) && !isObstacle(newPos.x, newPos.y)) {
                    projectile.setPosition(newPos);

                    for (Tank tank : tanks) {
                        if (tank.getId() != projectile.getOwnerId() && tank.getPosition().equals(newPos)) {
                            // Collision detected
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                if (tank.getId() == 1) {
                                    winnerId = 2;
                                } else {
                                    winnerId = 1;
                                }
                            }
                            toRemove.add(projectile);
                            break;
                        }
                    }
                } else {
                    // Either hit an obstacle or reached edge of the map
                    toRemove.add(projectile);
                }
            }
            
            projectiles.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return tankMap.getOrDefault(tankId, null);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLE_MAP.containsValue(new Point(x, y));
        }

        private Point calculateNextPosition(MobileEntity entity) {
            Direction direction = entity.getDirection();
            Point currentPos = entity.getPosition();

            int newX = currentPos.x;
            int newY = currentPos.y;

            switch (direction) {
                case NORTH -> newY--;
                case EAST -> newX++;
                case SOUTH -> newY++;
                case WEST -> newX--;
            }

            return new Point(newX, newY);
        }

        private boolean isWithinBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }
    }

    public static class Tank extends MobileEntity {
        private int id;
        private int health;

        public Tank(int id, Point position, Direction direction, int health) {
            super(position, direction);
            this.id = id;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void takeDamage(int damage) {
            health -= damage;
        }
    }

    public static class Projectile extends MobileEntity {
        private int ownerId;

        public Projectile(int ownerId, Point position, Direction direction) {
            super(position, direction);
            this.ownerId = ownerId;
        }

        public int getOwnerId() {
            return ownerId;
        }
    }

    public static abstract class MobileEntity {
        protected Point position;
        protected Direction direction;

        protected MobileEntity(Point position, Direction direction) {
            this.position = position;
            this.direction = direction;
        }

        public Point getPosition() {
            return position;
        }

        public void setPosition(Point position) {
            this.position = position;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }
    }

    public static class Point {
        public int x;
        public int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = Integer.hashCode(x);
            result = 31 * result + Integer.hashCode(y);
            return result;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}