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
     * and speed. This method should be called regularly during
     * the game loop.
     */
    void move();

    /**
     * @brief Checks for collision with other game objects
     * 
     * Determines whether the projectile has collided with any obstacles
     * or targets. This method should be called during each frame to
     * detect interactions.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();

private:
    // Projectile position and state variables would typically be here
    // For this minimal implementation, we'll keep it simple
    int x_;
    int y_;
    int direction_;
    bool active_;
};

#endif // PROJECTILE_H