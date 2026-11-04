#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection logic.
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
     * This method updates the projectile's position based on its velocity.
     */
    void move();

    /**
     * @brief Check for collisions with other entities
     * 
     * Determines if the projectile has collided with any other game entities.
     * 
     * @return true if a collision occurred
     * @return false otherwise
     */
    bool check_collision();

    /**
     * @brief Get the projectile's x position
     * 
     * @return int x coordinate of the projectile's position
     */
    int get_x_position() const;

    /**
     * @brief Get the projectile's y position
     * 
     * @return int y coordinate of the projectile's position
     */
    int get_y_position() const;

private:
    int x_position_;    ///< X coordinate of the projectile's position
    int y_position_;    ///< Y coordinate of the projectile's position
    int x_velocity_;    ///< X velocity of the projectile
    int y_velocity_;    ///< Y velocity of the projectile
    bool active_;       ///< Whether the projectile is currently active
};

#endif // PROJECTILE_H