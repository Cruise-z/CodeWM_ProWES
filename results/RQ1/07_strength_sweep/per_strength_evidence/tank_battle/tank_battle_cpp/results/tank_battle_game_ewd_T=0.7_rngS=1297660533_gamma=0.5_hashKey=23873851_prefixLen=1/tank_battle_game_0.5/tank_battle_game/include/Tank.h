#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It provides methods to control the tank's
 * actions within the game world.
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
     * This method updates the tank's position based on its current
     * direction and speed. It's called during each frame of the game loop.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's
     * current position and direction. It's typically called when the
     * player presses the fire button.
     * 
     * @return bool True if projectile was successfully fired, false otherwise
     */
    bool fire();
};

#endif // TANK_H