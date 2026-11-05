#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank, including
 * its movement and firing capabilities.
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
     * @brief Fire a projectile
     * 
     * This method creates and launches a projectile from the tank.
     * 
     * @return true if successfully fired, false otherwise
     */
    bool fire();
};

#endif // TANK_H