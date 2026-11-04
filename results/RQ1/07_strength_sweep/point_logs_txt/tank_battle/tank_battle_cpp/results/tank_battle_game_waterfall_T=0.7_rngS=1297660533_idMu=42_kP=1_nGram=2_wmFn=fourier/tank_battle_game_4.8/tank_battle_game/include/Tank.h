#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Tank represents a tank entity in the game.
 *        It handles tank movement and firing behavior.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     */
    Tank();

    /**
     * @brief Move the tank in the game world
     * 
     * This method should implement the tank's movement logic,
     * such as updating position based on input or AI decisions.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a new projectile object
     * that will be launched from the tank's current position.
     * 
     * @return Projectile* pointer to the newly created projectile
     */
    Projectile* fire();

private:
    // Tank position and state variables could be added here
    // For now, keeping it simple as per the interface design
};

#endif // TANK_H