#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection capabilities.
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
     * @brief Move the projectile
     * 
     * Implements the projectile's movement logic. This could include
     * updating position based on velocity or other movement-related properties.
     */
    void move();

    /**
     * @brief Check for collisions
     * 
     * Performs collision detection logic. This might involve checking
     * against boundaries, other game objects, or specific targets.
     */
    void check_collision();
};

#endif // PROJECTILE_H