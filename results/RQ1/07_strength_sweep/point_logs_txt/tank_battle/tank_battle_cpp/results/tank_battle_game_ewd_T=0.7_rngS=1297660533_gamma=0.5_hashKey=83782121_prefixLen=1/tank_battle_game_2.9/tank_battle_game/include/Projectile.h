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
     * @brief Moves the projectile in the game world
     * 
     * This method updates the projectile's position based on its current
     * velocity and direction. The actual implementation of movement logic
     * is left to the concrete implementation.
     */
    void move();

    /**
     * @brief Checks for collision with other game objects
     * 
     * This method determines whether the projectile has collided with
     * another object in the game world. The collision detection logic
     * is implemented based on the projectile's current position and
     * the positions of other game objects.
     * 
     * @return true if a collision has occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H