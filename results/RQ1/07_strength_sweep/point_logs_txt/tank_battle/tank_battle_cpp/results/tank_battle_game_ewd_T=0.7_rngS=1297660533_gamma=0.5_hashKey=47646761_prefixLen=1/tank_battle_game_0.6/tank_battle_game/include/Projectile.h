#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including:
 * - Position tracking
 * - Movement capabilities
 * - Collision detection with tanks
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     */
    Projectile(float x = 0.0f, float y = 0.0f);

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
     * @param dx Delta x-coordinate
     * @param dy Delta y-coordinate
     */
    void move_by(float dx, float dy);

    /**
     * @brief Check if this projectile collides with a given tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return float Current x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return float Current y-coordinate
     */
    float get_y() const;

private:
    float x_; ///< Current x-coordinate of the projectile
    float y_; ///< Current y-coordinate of the projectile
};

#endif // PROJECTILE_H