#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <memory>

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class handles projectile movement and collision detection.
 * It maintains the projectile's position and provides methods for
 * moving and checking collisions with other game entities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     */
    Projectile(float x, float y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void move(float x, float y);

    /**
     * @brief Move the projectile by a relative amount
     * 
     * @param dx Change in x-coordinate
     * @param dy Change in y-coordinate
     */
    void move_by(float dx, float dy);

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * @param tank The tank to check collision against
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return float The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return float The y-coordinate
     */
    float get_y() const;

private:
    float x_; ///< Current x-coordinate of the projectile
    float y_; ///< Current y-coordinate of the projectile
};

#endif // PROJECTILE_H