#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides methods to update the
 * projectile's state and determine if it has collided with other game objects.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroys the Projectile object
     */
    ~Projectile();

    /**
     * @brief Updates the projectile's position in the game world
     * 
     * This method moves the projectile according to its current velocity
     * and direction. The actual implementation of movement logic is left
     * to the concrete implementation.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided with another object
     * 
     * This method determines whether the projectile has intersected with
     * another game object such as a tank or obstacle. The collision
     * detection logic is implemented in the concrete class.
     * 
     * @return true if a collision has occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H