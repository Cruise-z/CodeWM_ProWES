#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior and properties of a tank,
 * including movement and firing capabilities.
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
     * and speed. Implementation details are left to the specific tank behavior.
     */
    void move();

    /**
     * @brief Fire a projectile
     * 
     * This method creates and launches a projectile from the tank's current
     * position and orientation. The projectile will then follow its own
     * trajectory until it collides with something or goes out of bounds.
     */
    void fire();

private:
    // Tank position and state variables would typically be here
    // For now, we're keeping this minimal to match the design
    int x_position_;
    int y_position_;
    int direction_;  // Could be 0-360 degrees
    int speed_;      // Pixels per update
};

#endif // TANK_H