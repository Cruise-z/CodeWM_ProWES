#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank, including movement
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
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's position.
     * 
     * @return true if projectile was successfully fired, false otherwise
     */
    bool fire();

private:
    // Tank position and state variables
    int x_position_;
    int y_position_;
    bool is_firing_;
};

#endif // TANK_H