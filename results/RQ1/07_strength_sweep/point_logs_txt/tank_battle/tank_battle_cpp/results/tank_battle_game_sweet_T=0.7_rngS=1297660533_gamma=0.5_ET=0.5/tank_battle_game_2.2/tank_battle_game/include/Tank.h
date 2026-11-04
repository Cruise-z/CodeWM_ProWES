#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It can create projectiles when fired at.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank with default position and state.
     */
    Tank();

    /**
     * @brief Moves the tank in the game world.
     * 
     * This method handles the tank's movement logic, updating its position
     * based on game rules and constraints.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile instance that can be used
     * for collision detection and movement.
     * 
     * @return A pointer to the newly created projectile.
     */
    Projectile* fire();

private:
    // Tank position and state variables would typically be here
    // For this minimal implementation, we'll keep it simple
};

#endif // TANK_H