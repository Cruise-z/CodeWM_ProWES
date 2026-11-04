#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * This class encapsulates the behavior of a projectile including movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     */
    Projectile();

    /**
     * @brief Moves the projectile forward.
     * 
     * This method updates the projectile's position based on its current direction and speed.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided with something.
     * 
     * @return True if a collision has occurred, false otherwise.
     */
    bool check_collision();

    /**
     * @brief Gets the x-coordinate of the projectile's position.
     * 
     * @return The x-coordinate of the projectile's current position.
     */
    int get_position_x() const;

    /**
     * @brief Gets the y-coordinate of the projectile's position.
     * 
     * @return The y-coordinate of the projectile's current position.
     */
    int get_position_y() const;

private:
    int x_;      ///< X-coordinate of the projectile's position
    int y_;      ///< Y-coordinate of the projectile's position
    int direction_; ///< Direction the projectile is traveling (in degrees)
    bool collided_; ///< Flag indicating if the projectile has collided
};

#endif // PROJECTILE_H