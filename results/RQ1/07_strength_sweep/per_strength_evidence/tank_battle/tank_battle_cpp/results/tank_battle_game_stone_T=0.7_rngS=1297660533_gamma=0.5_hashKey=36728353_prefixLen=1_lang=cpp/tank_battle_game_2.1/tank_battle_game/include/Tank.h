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
     * This method updates the tank's position based on its movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile
     * 
     * This method creates and launches a projectile from the tank's position.
     * 
     * @return true if projectile was fired successfully, false otherwise
     */
    bool fire();

private:
    // Tank position and state variables
    float x_position_;    ///< X coordinate of tank position
    float y_position_;    ///< Y coordinate of tank position
    float speed_;         ///< Movement speed of the tank
    bool is_alive_;       ///< Whether the tank is currently active
};

#endif // TANK_H