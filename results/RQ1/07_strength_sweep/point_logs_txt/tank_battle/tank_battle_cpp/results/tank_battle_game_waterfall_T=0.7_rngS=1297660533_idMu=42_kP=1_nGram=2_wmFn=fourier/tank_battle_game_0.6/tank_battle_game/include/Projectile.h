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
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile at the specified position with the given
     * velocity components.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Velocity in the x direction
     * @param dy Velocity in the y direction
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Moves the projectile based on its current velocity.
     * 
     * Updates the projectile's position by adding its velocity components
     * to its current coordinates.
     */
    void move();

    /**
     * @brief Checks for collision with other game objects.
     * 
     * Determines whether the projectile has collided with any other
     * game entities (e.g., tanks, obstacles).
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Gets the current x coordinate of the projectile.
     * 
     * @return Current x coordinate
     */
    float get_x() const;

    /**
     * @brief Gets the current y coordinate of the projectile.
     * 
     * @return Current y coordinate
     */
    float get_y() const;

private:
    float x_;      ///< X coordinate of the projectile's position
    float y_;      ///< Y coordinate of the projectile's position
    float dx_;     ///< Velocity in the x direction
    float dy_;     ///< Velocity in the y direction
};

#endif // PROJECTILE_H