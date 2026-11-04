#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Tank represents a game entity that can move and fire projectiles.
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
     * @brief Move the tank in the game world
     * 
     * This method implements the tank's movement logic.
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
    // Tank position and state could be added here if needed
    // For now, keeping it simple as per the design
};

#endif // TANK_H