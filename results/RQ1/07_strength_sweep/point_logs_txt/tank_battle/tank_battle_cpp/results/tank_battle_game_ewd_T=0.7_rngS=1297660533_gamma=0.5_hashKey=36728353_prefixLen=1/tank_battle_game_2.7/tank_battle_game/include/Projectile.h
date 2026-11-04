#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * Updates the projectile's position based on its velocity and direction.
     */
    void move();

    /**
     * @brief Check for collisions with other entities
     * 
     * Determines if the projectile has collided with any other game entities.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Get the projectile's x coordinate
     * 
     * @return float the x coordinate of the projectile's position
     */
    float get_x() const;

    /**
     * @brief Get the projectile's y coordinate
     * 
     * @return float the y coordinate of the projectile's position
     */
    float get_y() const;

    /**
     * @brief Get the projectile's velocity
     * 
     * @return float the velocity of the projectile
     */
    float get_velocity() const;

private:
    float x_;           ///< X coordinate of the projectile's position
    float y_;           ///< Y coordinate of the projectile's position
    float velocity_;    ///< Speed of the projectile
    float direction_;   ///< Direction the projectile is moving (in degrees)
    bool active_;       ///< Whether the projectile is currently active/in play
};

#endif // PROJECTILE_H