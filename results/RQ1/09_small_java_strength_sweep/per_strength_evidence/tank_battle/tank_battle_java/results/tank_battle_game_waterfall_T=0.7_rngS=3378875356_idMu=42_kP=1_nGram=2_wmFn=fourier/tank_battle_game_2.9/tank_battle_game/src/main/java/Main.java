import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Map<Integer, Tank> tanksById;
        private static final List<Tank> tanks;
        private static final List<Projectile> projectiles;
        private static final Map<String, Boolean> obstacles;
        private int winnerId;

        static {
            obstacles = new EnumMap<>(Direction.class);
            obstacles.put("1,2", true);
            obstacles.put("3,3", true);
            obstacles.put("0,5", true);

            tanksById = new EnumMap<>(Direction.class);
            Tank tank1 = new Tank(1, 1, 1, Direction.EAST, 2);
            Tank tank2 = new Tank(2, 5, 1, Direction.WEST, 2);
            tanksById.put(tank1.getId(), tank1);
            tanksById.put(tank2.getId(), tank2);

            tanks = new ArrayList<>();
            tanks.add(tank1);
            tanks.add(tank2);

            projectiles = new ArrayList<>();
        }

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            for (Tank tank : tanks) {
                tank.setPosition(tanksById.get(tank.getId()).getX(), tanksById.get(tank.getId()).getY());
                tank.setDirection(tanksById.get(tank.getId()).getDirection());
                tank.setHealth(2);
            }
            projectiles.clear();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = tanksById.get(tankId);
            Direction currentDirection = tank.getDirection();
            switch (currentDirection) {
                case NORTH:
                    tank.setDirection(Direction.WEST);
                    break;
                case EAST:
                    tank.setDirection(Direction.NORTH);
                    break;
                case SOUTH:
                    tank.setDirection(Direction.EAST);
                    break;
                case WEST:
                    tank.setDirection(Direction.SOUTH);
                    break;
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanksById.get(tankId);
            Direction currentDirection = tank.getDirection();
            switch (currentDirection) {
                case NORTH:
                    tank.setDirection(Direction.EAST);
                    break;
                case EAST:
                    tank.setDirection(Direction.SOUTH);
                    break;
                case SOUTH:
                    tank.setDirection(Direction.WEST);
                    break;
                case WEST:
                    tank.setDirection(Direction.NORTH);
                    break;
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanksById.get(tankId);
            int newX = tank.getX();
            int newY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH:
                    newY -= 1;
                    break;
                case EAST:
                    newX += 1;
                    break;
                case SOUTH:
                    newY += 1;
                    break;
                case WEST:
                    newX -= 1;
                    break;
            }

            if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                tank.setPosition(newX, newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = tanksById.get(tankId);
            int projectileX = tank.getX();
            int projectileY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH:
                    projectileY -= 1;
                    break;
                case EAST:
                    projectileX += 1;
                    break;
                case SOUTH:
                    projectileY += 1;
                    break;
                case WEST:
                    projectileX -= 1;
                    break;
            }

            if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                projectiles.add(new Projectile(tankId, projectileX, projectileY, tank.getDirection()));
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int newX = projectile.getX();
                int newY = projectile.getY();

                switch (projectile.getDirection()) {
                    case NORTH:
                        newY -= 1;
                        break;
                    case EAST:
                        newX += 1;
                        break;
                    case SOUTH:
                        newY += 1;
                        break;
                    case WEST:
                        newX -= 1;
                        break;
                }

                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    projectiles.remove(projectile);
                } else {
                    projectile.setPosition(newX, newY);

                    for (Tank tank : tanks) {
                        if (tank.getX() == newX && tank.getY() == newY) {
                            projectiles.remove(projectile);
                            tank.takeDamage();
                            if (!tank.isAlive()) {
                                winnerId = tank.getId() == 1 ? 2 : 1;
                                tanks.remove(tank);
                            }
                            break;
                        }
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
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
            return obstacles.containsKey(x + "," + y);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
        }

        public void takeDamage() {
            health -= 1;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private Direction direction;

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
        NORTH, EAST, SOUTH, WEST
    }
}