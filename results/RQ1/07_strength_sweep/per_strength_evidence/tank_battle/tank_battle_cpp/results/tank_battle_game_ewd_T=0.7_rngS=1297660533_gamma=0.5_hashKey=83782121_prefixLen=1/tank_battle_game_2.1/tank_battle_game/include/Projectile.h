#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides methods to control the 
 * projectile's actions within the game environment.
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
     * and direction. The actual implementation depends on the game's 
     * physics and movement rules.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided with an obstacle or target
     * 
     * This method determines whether the projectile has intersected with 
     * any game object such as a tank or barrier. The collision detection
     * logic is implemented based on the game's rules.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H