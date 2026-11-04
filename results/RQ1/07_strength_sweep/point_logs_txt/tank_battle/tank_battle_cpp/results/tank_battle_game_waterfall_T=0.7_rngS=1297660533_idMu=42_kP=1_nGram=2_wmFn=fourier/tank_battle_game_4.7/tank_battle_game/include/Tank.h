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
     * This method updates the tank's position based on game rules.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return Projectile* Pointer to the newly fired projectile
     */
    Projectile* fire();

private:
    // Tank position and state could be added here if needed
    // For now, keeping it simple as per the design
};

#endif // TANK_H