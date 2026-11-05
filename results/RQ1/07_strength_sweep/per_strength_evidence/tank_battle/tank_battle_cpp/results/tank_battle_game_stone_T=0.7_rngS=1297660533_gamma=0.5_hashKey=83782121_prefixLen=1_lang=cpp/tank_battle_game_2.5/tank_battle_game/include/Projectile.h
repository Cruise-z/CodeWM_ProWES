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
     * @brief Constructs a new Projectile object
     * 
     * Initializes the projectile with default position and state.
     */
    Projectile();

    /**
     * @brief Moves the projectile forward
     * 
     * Updates the projectile's position based on its current direction
     * and speed.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided
     * 
     * Determines whether the projectile has collided with an obstacle
     * or target. Initially returns false as no collision has occurred.
     * 
     * @return true if collision has occurred
     * @return false if no collision has occurred
     */
    bool check_collision();

private:
    int x_;          ///< X coordinate of the projectile's position
    int y_;          ///< Y coordinate of the projectile's position
    int speed_;      ///< Movement speed of the projectile
    bool collided_;  ///< Flag indicating if the projectile has collided
};

#endif // PROJECTILE_H