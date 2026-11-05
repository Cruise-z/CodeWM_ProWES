#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection within the game environment.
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
     * @brief Move the projectile in the game world
     * 
     * This method handles the projectile's movement logic, updating its position
     * based on game rules and constraints.
     */
    void move();

    /**
     * @brief Check for collisions with other game entities
     * 
     * This method determines whether the projectile has collided with any
     * other entities in the game world, such as tanks or obstacles.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();

private:
    // Projectile properties could be added here if needed
    // For example: position, velocity, damage, etc.
};

#endif // PROJECTILE_H