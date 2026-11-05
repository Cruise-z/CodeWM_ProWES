#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides methods to update the
 * projectile's state and determine if it has collided with other objects.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance
     */
    Projectile();

    /**
     * @brief Moves the projectile according to its current trajectory
     * 
     * This method updates the projectile's position based on its velocity
     * and direction. The actual implementation depends on game physics
     * and movement rules.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided with another object
     * 
     * This method determines whether the projectile has intersected with
     * another game object (such as a tank). Collision detection logic
     * should be implemented based on game rules and object positions.
     * 
     * @return bool True if a collision occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H