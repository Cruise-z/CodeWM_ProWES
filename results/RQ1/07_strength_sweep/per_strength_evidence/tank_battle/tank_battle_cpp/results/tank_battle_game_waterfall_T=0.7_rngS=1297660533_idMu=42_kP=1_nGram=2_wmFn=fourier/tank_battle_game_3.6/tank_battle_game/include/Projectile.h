#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile represents a projectile entity in the game.
 *        It handles projectile movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    explicit Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Move the projectile to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(float x, float y);

    /**
     * @brief Check if this projectile collides with another projectile
     * 
     * @param other The other projectile to check against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(const Projectile& other) const;

    /**
     * @brief Get the current position of the projectile
     * 
     * @return float X coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current position of the projectile
     * 
     * @return float Y coordinate
     */
    float get_y() const;

private:
    float x_;
    float y_;
};

#endif // PROJECTILE_H