#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * movement and collision detection. It maintains the projectile's position
 * and trajectory and provides methods to update its state and check for
 * collisions with other objects.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile at a given position and with a specified
     * direction and speed.
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param angle Direction of the projectile in degrees
     * @param speed Speed of the projectile
     */
    Projectile(float x = 0.0f, float y = 0.0f, float angle = 0.0f, float speed = 1.0f);

    /**
     * @brief Moves the projectile forward.
     * 
     * Updates the projectile's position based on its current direction and speed.
     * This method should be called regularly to update the projectile's location
     * during the game loop.
     */
    void move();

    /**
     * @brief Checks for collision with other objects.
     * 
     * Determines whether the projectile has collided with any obstacles or targets.
     * This method should be called during each game loop iteration to detect
     * collisions.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();

private:
    float x_;      /**< X-coordinate of the projectile's position */
    float y_;      /**< Y-coordinate of the projectile's position */
    float angle_;  /**< Angle of the projectile's trajectory in degrees */
    float speed_;  /**< Speed of the projectile movement */
    bool active_;  /**< Flag indicating if the projectile is currently active */
};

#endif // PROJECTILE_H