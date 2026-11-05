#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     */
    Tank();

    /**
     * @brief Moves the tank.
     * 
     * Implements the tank's movement logic.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile object.
     * 
     * @return A pointer to the newly created projectile.
     */
    Projectile* fire();

private:
    // Tank position and state variables could be added here
    // For now, keeping it simple as per the design
};

#endif // TANK_H