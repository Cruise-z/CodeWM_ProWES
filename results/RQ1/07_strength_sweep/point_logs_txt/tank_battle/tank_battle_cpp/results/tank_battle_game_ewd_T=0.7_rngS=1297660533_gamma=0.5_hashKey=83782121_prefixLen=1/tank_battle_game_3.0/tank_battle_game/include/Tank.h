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
     * @brief Constructs a new Tank object
     * 
     * Initializes the tank with default position and state.
     */
    Tank();

    /**
     * @brief Moves the tank
     * 
     * Updates the tank's position based on its current direction
     * and movement speed.
     */
    void move();

    /**
     * @brief Fires a projectile
     * 
     * Creates and launches a projectile from the tank's current position
     * in the tank's current direction.
     */
    void fire();

private:
    int x_;      ///< X coordinate of the tank's position
    int y_;      ///< Y coordinate of the tank's position
    int direction_; ///< Direction the tank is facing (in degrees)
};

#endif // TANK_H