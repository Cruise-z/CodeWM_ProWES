#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It provides an interface for interacting with
 * the tank's state and actions.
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
     * This method handles the tank's movement logic. The implementation
     * may include updating position based on direction and speed.
     */
    void move();

    /**
     * @brief Fire a projectile
     * 
     * This method initiates the firing action of the tank, creating a
     * projectile that will travel in the tank's current direction.
     * 
     * @return true if firing was successful, false otherwise
     */
    bool fire();

private:
    // Tank properties
    int x_position_;      ///< X coordinate of the tank's position
    int y_position_;      ///< Y coordinate of the tank's position
    int direction_;       ///< Direction the tank is facing (in degrees)
    int speed_;           ///< Movement speed of the tank
    bool is_alive_;       ///< Flag indicating if the tank is active
};

#endif // TANK_H