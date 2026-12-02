import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Arena arena = new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int[][] OBSTACLE_MAP = {{1, 2}, {3, 3}, {0, 5}};
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(42); // Use a default fixed seed for simplicity
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 0, 0)); // Tank 1 at (1,1) facing EAST, Health 0
            tanks.add(new Tank(2, 5, 0, 0)); // Tank 2 at (5,1) facing WEST, Health 0
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    tank.direction = (tank(direction == 0 ? 3 : tank.direction - 1);
                }
            }
        }

        public void turnRight(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    tank.direction = (tank(direction + 1) % 4);
                }
            }
        }

        public void moveForward(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    int newX = tank.x;
                    int newY = tank.y;
                    switch (tank.direction) {
                        case 0: // EAST
                            newX += 1;
                            break;
                        case 1: // SOUTH
                            newY += 1;
                            break;
                        case 2: // WEST
                            newX -= 1;
                            break;
                        case 3: // NORTH
                            newY -= 1;
                            break;
                    }
                    if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                        tank.x = newX;
                        tank.y = newY;
                    }
                }
            }
        }

        public void fire(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    int projectId = projectiles.size() + 1;
                    int px = tank.x;
                    int py = tank.y;
                    switch (tank.direction) {
                        case 0: // EAST
                            px += 1;
                            break;
                        case 1: // SOUTH
                            py += 1;
                            break;
                        case 2: // WEST
                            px -= 1;
                            break;
                        case 3: // NORTH
                            py -= 1;
                            break;
                    }
                    if (isValidPosition(px, py) && !isObstacle(px, py)) {
                        projectiles.add(new Projectile(projectId, tankId, px, py, tank.direction));
                    }
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>(this.projectiles);

            for (int j = 0; j < projectiles.size(); j++) {
                Projectile proj = projectiles.get(j);

                int px = proj.x;
                int py = proj.y;
                
                switch (proj.getDirection()) {
                    case 0: // EAST
                        px += 1;
                        break;
                    case 1: // SOUTH
                        py += 1;
                        break;
                    case 2: // WEST
                        px -= 1;
                        break;
                    case 3: // NORTH
                        py -= 1;
                        break;
                }

                boolean removeProjectile = false;
                
                if (!isValidPosition(px, py) || isObstacle(px, py)) {
                    removeProjectile = true;
                } else {
                    for (Tank tank : tanks) {
                        if (tank.x == px && tank.y == py) {
                            tank.health -= 1;
                            removeProjectile = true;
                        }
                    }
                }

                if (removeProjectile) {
                    newProjectiles.remove(proj);
                } else {
                    proj.setX(px);
                    proj.setY(py);
                }
            }

            this.projectiles = newProjectiles;

            int aliveTanks = 0;
            for (Tank tank : tanks) {
                if (tank.health > 0) {
                    winnerId = tank.getId();
                    aliveTanks++;
                }
                if (aliveTanks > 1) {
                    winnerId = -1;
                    break;
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(this.projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLE_MAP) {
                if (x == obstacle[0] && y == obstacle[1]) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }
        
        public static class Tank {
            private int id;
            private int x;
            private int y;
            private int health;
            private int direction; 

            public Tank(int id, int x, int y, int health) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.health = 2;
                this.direction = 0;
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
                return Direction.values()[direction];
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void setX(int x) {
                this.x = x;
            }

            public void setY(int y) {
                this.y = y;
            }
        }

        public static class Projectile {
            private int ownerId;
            private int x;
            private int y;
            private int direction;

            public Projectile(int id, int ownerId, int x, int y, int direction) {
                this.x = x;
                this.y = y;
                this.direction = direction;
                this.ownerId = ownerId;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public Direction getDirection() {
                return Direction.values()[direction];
            }

            public int getOwnerId() {
                return ownerId;
            }

            public void setX(int x) {
                this.x = x;
            }

            public void setY(int y) {
                this.y = y;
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