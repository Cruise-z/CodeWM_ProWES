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
     * 
     * Initializes the tank with default position and state.
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     * 
     * Cleans up any resources held by the tank.
     */
    ~Tank();

    /**
     * @brief Move the tank in the game world
     * 
     * Updates the tank's position based on its movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * Creates and launches a projectile from the tank's current position
     * in the direction the tank is facing.
     * 
     * @return true if projectile was fired successfully, false otherwise
     */
    bool fire();

private:
    // Tank position and state variables
    int x_;      ///< X coordinate of tank position
    int y_;      ///< Y coordinate of tank position
    int health_; ///< Current health of the tank
    bool alive_; ///< Whether the tank is currently active
};

#endif // TANK_H