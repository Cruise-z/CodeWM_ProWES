#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank
     * 
     * This method handles the tank's movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a new projectile.
     * 
     * @return Projectile* pointer to the newly created projectile
     */
    Projectile* fire();

private:
    // Tank position and state variables could be added here
    // For now, keeping it minimal as per the design
};

#endif // TANK_H