#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides methods to control the
 * projectile's actions within the game world.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance
     */
    Projectile();

    /**
     * @brief Destroys the Projectile instance
     */
    ~Projectile();

    /**
     * @brief Moves the projectile in the game world
     * 
     * This method updates the projectile's position based on its current
     * direction and speed. The actual implementation of movement logic
     * is left to the concrete implementation.
     */
    void move();

    /**
     * @brief Checks for collision with other game objects
     * 
     * This method determines whether the projectile has collided with
     * another object in the game world. The collision detection logic
     * is implemented based on the game's physics rules.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H