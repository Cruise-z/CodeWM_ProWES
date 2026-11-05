#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including
 * movement and firing capabilities.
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
     * Implements the tank's movement logic. This could include
     * changing position, orientation, or other movement-related properties.
     */
    void move();

    /**
     * @brief Fire a projectile
     * 
     * Creates and launches a projectile from the tank's position.
     * This method may return a pointer to the created projectile
     * or handle the creation internally.
     */
    void fire();
};

#endif // TANK_H