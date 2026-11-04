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
     * This method updates the projectile's position based on its movement logic.
     */
    void move();

    /**
     * @brief Check for collision with another entity
     * 
     * This method determines whether the projectile has collided with the specified entity.
     * 
     * @param other The entity to check collision against
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const class Tank& other);

private:
    // Projectile position and state variables
    float x_position_;    ///< X coordinate of projectile position
    float y_position_;    ///< Y coordinate of projectile position
    float speed_;         ///< Movement speed of the projectile
    bool is_active_;      ///< Whether the projectile is currently active
};

#endif // PROJECTILE_H