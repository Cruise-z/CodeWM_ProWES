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
     * 
     * Initializes the projectile at position 0.
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile by a given distance
     * 
     * @param distance The distance to move the projectile (can be positive or negative)
     */
    void move(int distance);

    /**
     * @brief Get the current position of the projectile
     * 
     * @return int The x-coordinate position of the projectile
     */
    int get_position() const;

    /**
     * @brief Check if the projectile has collided with a target tank
     * 
     * @param target The tank to check collision against
     * @return true if the projectile and tank occupy the same position
     * @return false otherwise
     */
    bool check_collision(const Tank& target) const;

private:
    int position_;  ///< The x-coordinate position of the projectile
};

#endif // PROJECTILE_H