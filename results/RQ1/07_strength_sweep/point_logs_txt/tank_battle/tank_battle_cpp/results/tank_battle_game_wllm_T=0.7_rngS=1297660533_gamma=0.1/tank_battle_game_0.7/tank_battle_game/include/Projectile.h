#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection with tanks.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile by one step
     * 
     * Updates the projectile's position based on its velocity.
     */
    void move();

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * @param tank The tank to check collision against
     * @return true If the projectile and tank are close enough to collide
     * @return false If the projectile and tank are too far apart to collide
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return float Current x coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return float Current y coordinate
     */
    float get_y() const;

private:
    float x_;  ///< Current x coordinate
    float y_;  ///< Current y coordinate
    float vx_; ///< Velocity in x direction
    float vy_; ///< Velocity in y direction
};

#endif // PROJECTILE_H