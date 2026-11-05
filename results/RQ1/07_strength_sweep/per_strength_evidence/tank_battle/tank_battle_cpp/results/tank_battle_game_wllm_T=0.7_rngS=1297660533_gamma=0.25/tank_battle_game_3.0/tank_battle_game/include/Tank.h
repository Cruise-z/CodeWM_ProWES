#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank, including movement
 * and firing capabilities. It provides methods to control the tank's actions
 * within the game world.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank with default properties such as position,
     * orientation, and health.
     */
    Tank();

    /**
     * @brief Moves the tank forward in its current direction.
     * 
     * Updates the tank's position based on its current velocity and orientation.
     * This method should be called each frame to update the tank's location.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates a new projectile at the tank's current position and orientation.
     * The projectile will travel in the direction the tank is facing.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

private:
    // Tank properties
    float x_;          ///< X coordinate of the tank's position
    float y_;          ///< Y coordinate of the tank's position
    float angle_;      ///< Angle of the tank's orientation in radians
    float speed_;      ///< Movement speed of the tank
    int health_;       ///< Current health points of the tank
};

#endif // TANK_H