#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank at position (0, 0) with no velocity.
     */
    Tank();

    /**
     * @brief Moves the tank based on its current velocity.
     * 
     * Updates the tank's position by adding its velocity components
     * to its current coordinates.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile with initial velocity
     * based on the tank's orientation and position.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

private:
    float x_;      ///< X coordinate of the tank's position
    float y_;      ///< Y coordinate of the tank's position
    float dx_;     ///< Velocity in the x direction
    float dy_;     ///< Velocity in the y direction
};

#endif // TANK_H