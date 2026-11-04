#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It manages the tank's position and state
 * within the game world.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object
     */
    Tank();

    /**
     * @brief Destroys the Tank object
     */
    ~Tank();

    /**
     * @brief Moves the tank in the game world
     * 
     * This method updates the tank's position based on its current direction
     * and speed. The actual implementation would depend on game physics
     * and control schemes.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's current
     * position and orientation. The projectile will travel according to game
     * physics rules until it collides with something or expires.
     */
    void fire();

private:
    // Tank position and state variables
    int x_position_;
    int y_position_;
    int health_;
    bool is_moving_;
};

#endif // TANK_H