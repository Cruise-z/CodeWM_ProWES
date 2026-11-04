#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement and firing capabilities.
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
     * This method creates and launches a projectile from the tank's position.
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();
};

#endif // TANK_H