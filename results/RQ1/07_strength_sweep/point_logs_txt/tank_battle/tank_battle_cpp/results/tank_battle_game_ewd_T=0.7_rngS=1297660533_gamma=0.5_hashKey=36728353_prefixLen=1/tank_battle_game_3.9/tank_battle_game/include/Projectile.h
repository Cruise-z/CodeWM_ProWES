#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at origin (0, 0)
     */
    Projectile();

    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile one step forward
     * 
     * The projectile moves upward by default (y increases)
     */
    void move();

    /**
     * @brief Get the current x position of the projectile
     * 
     * @return int Current x position
     */
    int get_position_x() const;

    /**
     * @brief Get the current y position of the projectile
     * 
     * @return int Current y position
     */
    int get_position_y() const;

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(const Tank& tank) const;

private:
    int x_; ///< X coordinate of the projectile's position
    int y_; ///< Y coordinate of the projectile's position
};

#endif // PROJECTILE_H