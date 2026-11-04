#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x The initial x coordinate
     * @param y The initial y coordinate
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile one step forward
     * 
     * Assumes upward movement by default (y increases)
     */
    void move();

    /**
     * @brief Get the current x position of the projectile
     * 
     * @return int The x coordinate
     */
    int get_position_x() const;

    /**
     * @brief Get the current y position of the projectile
     * 
     * @return int The y coordinate
     */
    int get_position_y() const;

    /**
     * @brief Check if the projectile collides with a target at given position
     * 
     * @param target_x The x coordinate of the target
     * @param target_y The y coordinate of the target
     * @return true if collision occurs
     * @return false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

private:
    int x_; ///< Current x position of the projectile
    int y_; ///< Current y position of the projectile
};

#endif // PROJECTILE_H