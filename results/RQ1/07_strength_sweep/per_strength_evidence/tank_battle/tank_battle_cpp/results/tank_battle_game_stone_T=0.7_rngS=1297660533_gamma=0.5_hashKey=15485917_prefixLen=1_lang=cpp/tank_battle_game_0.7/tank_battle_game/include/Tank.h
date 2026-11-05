#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities within the game environment.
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
     * @brief Move the tank in the game world
     * 
     * This method handles the tank's movement logic, updating its position
     * based on game rules and constraints.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's current
     * position and orientation.
     * 
     * @return true if projectile was fired successfully, false otherwise
     */
    bool fire();

private:
    // Tank position and state variables
    int x_position_;
    int y_position_;
    int direction_;  // Angle in degrees
    bool is_active_;
};

#endif // TANK_H