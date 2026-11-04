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
     * This method handles the tank's movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile
     * 
     * Creates and launches a projectile from the tank's position.
     * 
     * @return true if projectile was successfully fired
     * @return false otherwise
     */
    bool fire();

private:
    int x_position_;    ///< X coordinate of the tank's position
    int y_position_;    ///< Y coordinate of the tank's position
    int health_;        ///< Current health points of the tank
};

#endif // TANK_H