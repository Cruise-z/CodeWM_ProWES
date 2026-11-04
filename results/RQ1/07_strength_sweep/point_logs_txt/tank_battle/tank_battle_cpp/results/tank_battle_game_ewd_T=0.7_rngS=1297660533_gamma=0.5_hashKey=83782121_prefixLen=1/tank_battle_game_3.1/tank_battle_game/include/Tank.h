#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including
 * movement and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object
     * 
     * Initializes the tank with default position and state.
     */
    Tank();

    /**
     * @brief Moves the tank in the current direction
     * 
     * Updates the tank's position based on its current direction
     * and speed. This method should be called regularly during
     * the game loop.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank
     * 
     * Creates and launches a projectile in the direction the tank
     * is currently facing. The projectile will then travel until
     * it either hits something or goes out of bounds.
     * 
     * @return true if projectile was successfully fired, false otherwise
     */
    bool fire();

private:
    // Tank position and state variables would typically be here
    // For this minimal implementation, we'll keep it simple
    int x_;
    int y_;
    int direction_;
    bool is_firing_;
};

#endif // TANK_H