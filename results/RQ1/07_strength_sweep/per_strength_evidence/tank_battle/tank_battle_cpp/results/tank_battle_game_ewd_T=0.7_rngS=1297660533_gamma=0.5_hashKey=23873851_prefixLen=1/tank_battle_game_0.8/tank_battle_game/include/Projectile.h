#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including movement dynamics and collision detection mechanisms.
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
     * @brief Move the projectile according to its velocity
     * 
     * This method updates the projectile's position based on its current velocity
     * and direction. It handles basic movement logic within the game world.
     */
    void move();

    /**
     * @brief Check for collisions with other game objects
     * 
     * This method determines whether the projectile has collided with any
     * obstacles or targets in the game world. It handles collision detection
     * logic and can trigger appropriate responses.
     */
    void check_collision();

private:
    // Projectile position and state variables
    float x_;
    float y_;
    float direction_;
    float speed_;
    bool active_;
};

#endif // PROJECTILE_H