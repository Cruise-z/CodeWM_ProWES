#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities.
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
     * This method updates the tank's position based on its current direction
     * and speed. The actual implementation depends on game rules.
     */
    void move();

    /**
     * @brief Fire a projectile
     * 
     * This method creates and launches a projectile from the tank's position
     * in the tank's current direction. The projectile will then move according
     * to game physics until it collides with something or goes out of bounds.
     */
    void fire();
};

#endif // TANK_H