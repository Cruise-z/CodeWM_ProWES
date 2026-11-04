#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Move the projectile
     * 
     * This method handles the projectile's movement logic.
     */
    void move();

    /**
     * @brief Check for collision with other objects
     * 
     * This method determines whether the projectile has collided
     * with any other game objects.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return int The x-position of the projectile
     */
    int get_position() const;

private:
    int position_;      ///< Current x-position of the projectile
    int velocity_;      ///< Velocity of the projectile
    bool active_;       ///< Whether the projectile is currently active
};

#endif // PROJECTILE_H