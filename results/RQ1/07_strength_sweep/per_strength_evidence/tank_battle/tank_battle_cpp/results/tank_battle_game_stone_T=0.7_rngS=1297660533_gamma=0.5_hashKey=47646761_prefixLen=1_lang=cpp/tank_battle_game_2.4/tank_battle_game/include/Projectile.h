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
     * @brief Checks for collision with target
     */
    void check_collision();

    /**
     * @brief Checks if the projectile is active
     * @return true if projectile is active, false otherwise
     */
    bool is_active() const;

private:
    bool active_;
};

#endif // PROJECTILE_H