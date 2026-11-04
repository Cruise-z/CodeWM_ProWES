#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object
     */
    Projectile();

    /**
     * @brief Moves the projectile
     */
    void move();

    /**
     * @brief Checks for collision with other objects
     * @return true if collision detected, false otherwise
     */
    bool check_collision();

private:
    // Projectile position and state could be added here if needed
    // For now, keeping it minimal as per the design
};

#endif // PROJECTILE_H