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
     * @brief Checks if the projectile has collided
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

private:
    int x_;      ///< X coordinate of the projectile
    int y_;      ///< Y coordinate of the projectile
    bool active_;///< Whether the projectile is currently active
};

#endif // PROJECTILE_H