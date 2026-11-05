#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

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
     * @brief Constructs a new Tank object
     * 
     * Initializes the tank with default properties such as position,
     * direction, and health.
     */
    Tank();

    /**
     * @brief Moves the tank in the current direction
     * 
     * Updates the tank's position based on its current direction and speed.
     * This method should be called regularly during the game loop to
     * simulate continuous movement.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank
     * 
     * Creates and returns a new projectile object that originates from
     * the tank's current position and direction. The caller is responsible
     * for managing the lifetime of the returned projectile.
     * 
     * @return std::unique_ptr<Projectile> A pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

private:
    // Tank properties would typically be defined here
    // For this implementation, we'll keep it minimal as per the design
    int x_position_;    ///< X coordinate of the tank's position
    int y_position_;    ///< Y coordinate of the tank's position
    int direction_;     ///< Direction the tank is facing (in degrees)
    int speed_;         ///< Movement speed of the tank
};

#endif // TANK_H