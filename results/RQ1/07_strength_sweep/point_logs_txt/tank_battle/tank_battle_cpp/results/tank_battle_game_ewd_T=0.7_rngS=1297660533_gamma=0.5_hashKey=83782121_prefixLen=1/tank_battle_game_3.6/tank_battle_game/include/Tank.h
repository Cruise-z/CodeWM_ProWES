#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior and properties of a tank,
 * including movement capabilities and firing mechanics.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank with default properties such as position and health.
     */
    Tank();

    /**
     * @brief Moves the tank in the current direction.
     * 
     * Updates the tank's position based on its current direction and speed.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and launches a projectile in the direction the tank is facing.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

private:
    // Tank properties would typically be defined here
    // For this minimal implementation, we'll keep it simple
    int x_position_;
    int y_position_;
    int health_;
};

#endif // TANK_H