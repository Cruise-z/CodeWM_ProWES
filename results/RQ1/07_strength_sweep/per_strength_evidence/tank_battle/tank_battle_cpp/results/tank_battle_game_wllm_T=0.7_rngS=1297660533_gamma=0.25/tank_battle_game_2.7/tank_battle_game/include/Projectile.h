#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param dx The change in x-coordinate per update
     * @param dy The change in y-coordinate per update
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Moves the projectile to a new position based on its velocity.
     * 
     * Updates the projectile's position using its velocity components.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided with a target.
     * 
     * This is a simplified collision detection method. In a real game,
     * this might check against tanks, walls, or other objects.
     * 
     * @param target_x The x-coordinate of the target
     * @param target_y The y-coordinate of the target
     * @param tolerance The acceptable distance for a collision
     * @return True if a collision occurred, false otherwise
     */
    bool check_collision(float target_x, float target_y, float tolerance = 5.0f) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate
     */
    float get_y() const;

    /**
     * @brief Gets the velocity in the x-direction.
     * 
     * @return The x-velocity
     */
    float get_dx() const;

    /**
     * @brief Gets the velocity in the y-direction.
     * 
     * @return The y-velocity
     */
    float get_dy() const;

private:
    float x_;      ///< The current x-coordinate of the projectile
    float y_;      ///< The current y-coordinate of the projectile
    float dx_;     ///< The change in x-coordinate per update
    float dy_;     ///< The change in y-coordinate per update
};

#endif // PROJECTILE_H