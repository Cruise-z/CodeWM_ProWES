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
     * This method handles the tank's movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile
     * 
     * This method creates and launches a projectile from the tank.
     * 
     * @return true if projectile was fired successfully
     * @return false if firing failed
     */
    bool fire();

private:
    // Tank position and state variables
    int x_position_;
    int y_position_;
    bool is_alive_;
};

#endif // TANK_H