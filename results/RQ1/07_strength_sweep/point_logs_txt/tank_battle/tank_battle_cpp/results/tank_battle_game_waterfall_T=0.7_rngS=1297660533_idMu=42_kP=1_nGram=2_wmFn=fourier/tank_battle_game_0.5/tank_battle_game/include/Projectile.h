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
     * velocity vector.
     * 
     * @param x Initial x position
     * @param y Initial y position
     * @param dx Velocity in x direction
     * @param dy Velocity in y direction
     */
    Projectile(int x, int y, int dx, int dy);

    /**
     * @brief Moves the projectile based on its velocity.
     * 
     * Updates the projectile's position according to its current velocity.
     */
    void move();

    /**
     * @brief Checks for collisions with other game objects.
     * 
     * Determines if the projectile has collided with any obstacles or targets.
     * 
     * @return True if collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Gets the current x position of the projectile.
     * 
     * @return Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y position of the projectile.
     * 
     * @return Current y coordinate
     */
    int get_y() const;

private:
    int x_;      ///< Current x position of the projectile
    int y_;      ///< Current y position of the projectile
    int dx_;     ///< Velocity in x direction
    int dy_;     ///< Velocity in y direction
    bool active_;///< Whether the projectile is currently active
};

#endif // PROJECTILE_H