#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * Represents a projectile entity in the game
 * Encapsulates projectile movement and collision behavior
 */
class Projectile {
private:
    std::pair<int, int> position_;  ///< Current position of the projectile (x, y)
    bool active_;                   ///< Whether the projectile is currently active

public:
    /**
     * Default constructor
     * Initializes projectile at position (0, 0) and sets it as active
     */
    Projectile();

    /**
     * Constructor with initial position
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x, int y);

    /**
     * Move the projectile one step forward
     * Assumes default movement is to the right (increasing x)
     */
    void move();

    /**
     * Get current projectile position
     * @return Pair containing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * Check if projectile has collided with something
     * @param target_x X coordinate of target to check collision against
     * @param target_y Y coordinate of target to check collision against
     * @return True if collision occurred, false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

    /**
     * Mark projectile as inactive (e.g., after hitting a target)
     */
    void deactivate();

    /**
     * Check if projectile is still active
     * @return True if active, false otherwise
     */
    bool is_active() const;
};

#endif // PROJECTILE_H