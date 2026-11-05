#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 *        Handles projectile movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     */
    Projectile();

    /**
     * @brief Moves the projectile to a new position.
     *        This method updates the projectile's internal state to reflect movement.
     */
    void move();

    /**
     * @brief Checks for collision with other game objects.
     * @return true if a collision occurred, false otherwise.
     */
    bool check_collision();

private:
    // Projectile position and state variables could be added here
    // For now, keeping it minimal as per the design
};

#endif // PROJECTILE_H