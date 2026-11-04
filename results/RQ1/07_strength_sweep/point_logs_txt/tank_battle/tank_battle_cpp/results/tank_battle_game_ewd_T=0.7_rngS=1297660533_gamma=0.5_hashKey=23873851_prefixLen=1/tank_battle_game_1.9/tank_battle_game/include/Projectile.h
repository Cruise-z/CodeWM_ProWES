#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior and state of a projectile,
 * including its position, direction, and movement mechanics.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Directional change in x per move
     * @param dy Directional change in y per move
     */
    Projectile(int x, int y, int dx, int dy);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return int Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return int Current y coordinate
     */
    int get_y() const;

    /**
     * @brief Move the projectile according to its velocity
     */
    void move();

    /**
     * @brief Check if the projectile has collided with a target
     * 
     * @param target_x X coordinate of target
     * @param target_y Y coordinate of target
     * @return true if collision occurred
     * @return false if no collision
     */
    bool check_collision(int target_x, int target_y) const;

private:
    int x_;  ///< Current x coordinate
    int y_;  ///< Current y coordinate
    int dx_; ///< Directional change in x per move
    int dy_; ///< Directional change in y per move
};

#endif // PROJECTILE_H