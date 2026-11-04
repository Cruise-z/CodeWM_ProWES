#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object
     * 
     * Initializes the projectile with default position and state.
     */
    Projectile();

    /**
     * @brief Moves the projectile
     * 
     * Updates the projectile's position based on its current direction
     * and speed.
     */
    void move();

    /**
     * @brief Checks for collision with other game objects
     * 
     * Determines whether the projectile has collided with any obstacles
     * or targets in the game world.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();

private:
    int x_;           ///< X coordinate of the projectile's position
    int y_;           ///< Y coordinate of the projectile's position
    int direction_;   ///< Direction the projectile is traveling (in degrees)
    int speed_;       ///< Speed of the projectile movement
    bool active_;     ///< Flag indicating if the projectile is currently active
};

#endif // PROJECTILE_H