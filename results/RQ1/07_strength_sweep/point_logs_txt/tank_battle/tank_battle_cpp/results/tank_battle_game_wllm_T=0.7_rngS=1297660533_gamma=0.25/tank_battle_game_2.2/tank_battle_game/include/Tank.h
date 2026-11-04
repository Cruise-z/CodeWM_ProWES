#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank, including movement
 * and firing capabilities. It manages its own state and provides methods
 * to interact with the game world.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank with default properties such as position,
     * health, and orientation.
     */
    Tank();

    /**
     * @brief Moves the tank in the current direction.
     * 
     * This method updates the tank's position based on its current
     * velocity and orientation. It performs boundary checks to ensure
     * the tank stays within the game area.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile object that is initialized
     * with the tank's current position and orientation. The projectile
     * will be managed by the game engine after firing.
     * 
     * @return A unique pointer to the newly fired projectile.
     */
    std::unique_ptr<Projectile> fire();

private:
    // Tank properties would be defined here
    // For example: position, health, orientation, etc.
    int x_position_;
    int y_position_;
    int health_;
    double orientation_;  // In radians
};

#endif // TANK_H