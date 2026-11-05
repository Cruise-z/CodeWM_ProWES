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
     * Updates the tank's position based on its current direction and speed.
     */
    void move();

    /**
     * @brief Fire a projectile
     * 
     * Creates and launches a projectile from the tank's position.
     * 
     * @return true if projectile was successfully fired, false otherwise
     */
    bool fire();

    /**
     * @brief Get the tank's x coordinate
     * 
     * @return float the x coordinate of the tank's position
     */
    float get_x() const;

    /**
     * @brief Get the tank's y coordinate
     * 
     * @return float the y coordinate of the tank's position
     */
    float get_y() const;

private:
    float x_;       ///< X coordinate of the tank's position
    float y_;       ///< Y coordinate of the tank's position
    float speed_;   ///< Movement speed of the tank
    float direction_; ///< Direction the tank is facing (in degrees)
};

#endif // TANK_H