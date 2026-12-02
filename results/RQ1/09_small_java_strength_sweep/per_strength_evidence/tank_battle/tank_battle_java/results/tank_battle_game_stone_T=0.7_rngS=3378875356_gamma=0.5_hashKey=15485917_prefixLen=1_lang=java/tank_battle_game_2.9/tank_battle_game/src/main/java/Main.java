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

            // Populate the tankMap for quick access
            for (Tank tank : tanks) {
                tankMap.put(tank.getId(), tank);
            }
        }

        public void resetWithSeed(long seed) {
            // This implementation does not use the seed for this fixed setup
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH -> tank.setDirection(Direction.WEST);
                    case EAST -> tank.setDirection(Direction.NORTH);
                    case SOUTH -> tank.setDirection(Direction.EAST);
                    case WEST -> tank.setDirection(Direction.SOUTH);
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH -> tank.setDirection(Direction.EAST);
                    case EAST -> tank.setDirection(Direction.SOUTH);
                    case SOUTH -> tank.setDirection(Direction.WEST);
                    case WEST -> tank.setDirection(Direction.NORTH);
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank == null || !tank.isAlive()) {
                return;
            }

            Point newPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (!isWithinBounds(newPosition) || isObstacle(newPosition.x, newPosition.y)) {
                return;
            }

            tank.setPosition(newPosition);
        }

        public void fire(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank == null || !tank.isAlive()) {
                return;
            }

            Point projectilePosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (isWithinBounds(projectilePosition) && !isObstacle(projectilePosition.x, projectilePosition.y)) {
                Projectile projectile = new Projectile(tank.getId(), projectilePosition, tank.getDirection());
                projectiles.add(projectile);
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point nextPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (!isWithinBounds(nextPosition) || isObstacle(nextPosition.x, nextPosition.y)) {
                    toRemove.add(projectile);
                } else {
                    projectile.setPosition(nextPosition);

                    // Check for collision with tanks
                    for (Tank tank : tanks) {
                        if (tank.isAlive() && tank.getX() == nextPosition.x && tank.getY() == nextPosition.y) {
                            tank.takeDamage();
                            if (!tank.isAlive()) {
                                determineWinner();
                            }
                            toRemove.add(projectile);
                            break;
                        }
                    }
                }
            }

            // Remove any projectiles that collided or left the arena
            projectiles.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return tankMap.get(tankId);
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

        private void determineWinner() {
            int aliveCount = 0;
            for (Tank tank : tanks) {
                if (tank.isAlive()) {
                    winnerId = tank.getId();
                    aliveCount++;
                }
                if (aliveCount > 1) {
                    winnerId = -1;
                    break;
                }
            }
        }

        private Point getNextPosition(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH -> y--;
                case EAST -> x++;
                case SOUTH -> y++;
                case WEST -> x--;
            }
            return new Point(x, y);
        }

        private boolean isWithinBounds(Point point) {
            return point.x >= 0 && point.x < WIDTH && point.y >= 0 && point.y < HEIGHT;
        }

        private static class Point {
            private final int x;
            private final int y;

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

        public static class Tank {
            private final int id;
            private Point position;
            private Direction direction;
            private int health;

            public Tank(int id, Point position, Direction direction, int health) {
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

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void setPosition(Point position) {
                this.position = position;
            }

            public void takeDamage() {
                health--;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private Point position;
            private final Direction direction;

            public Projectile(int ownerId, Point position, Direction direction) {
                this.ownerId = ownerId;
                this.position = position;
                this.direction = direction;
            }

            public int getOwnerId() {
                return ownerId;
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

            public void setPosition(Point position) {
                this.position = position;
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}