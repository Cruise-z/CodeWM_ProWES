#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection with tanks.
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
     * @brief Move the projectile by a given distance
     * 
     * @param distance The distance to move the projectile (can be positive or negative)
     */
    void move(int distance);

    /**
     * @brief Check if the projectile has collided with a tank
     * 
     * @param tank The tank to check collision against
     * @return true If the projectile and tank are at the same position
     * @return false If the projectile and tank are at different positions
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Get the current position of the projectile
     * 
     * @return int The x-coordinate position of the projectile
     */
    int get_position() const;

private:
    int position_;  ///< Current x-coordinate position of the projectile
};

#endif // PROJECTILE_H