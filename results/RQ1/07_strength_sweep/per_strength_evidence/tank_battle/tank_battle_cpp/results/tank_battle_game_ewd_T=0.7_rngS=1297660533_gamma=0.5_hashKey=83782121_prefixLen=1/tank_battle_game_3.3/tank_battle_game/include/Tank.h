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
     * @brief Constructs a new Tank instance
     */
    Tank();

    /**
     * @brief Destroys the Tank instance
     */
    ~Tank();

    /**
     * @brief Moves the tank in the game world
     * 
     * This method updates the tank's position based on its current direction
     * and speed. The actual implementation of movement logic is left to
     * the concrete implementation.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank
     * 
     * This method creates and launches a projectile from the tank's current
     * position and orientation. The projectile will travel according to the
     * game's physics rules.
     */
    void fire();
};

#endif // TANK_H