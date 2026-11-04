#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior and state of a projectile,
 * including its position and movement capabilities.
 */
class Projectile {
private:
    std::pair<int, int> position_;  ///< Current position of the projectile (x, y)

public:
    /**
     * Default constructor
     * 
     * Initializes the projectile at position (0, 0)
     */
    Projectile();

    /**
     * Get the current position of the projectile
     * 
     * @return Pair containing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * Set the position of the projectile
     * 
     * @param position New position as (x, y) pair
     */
    void set_position(std::pair<int, int> position);

    /**
     * Move the projectile one unit up
     */
    void move();

    /**
     * Check if the projectile has collided with a tank
     * 
     * @param tank Tank to check collision against
     * @return True if collision occurred, false otherwise
     */
    bool check_collision(const Tank& tank) const;
};

#endif // PROJECTILE_H