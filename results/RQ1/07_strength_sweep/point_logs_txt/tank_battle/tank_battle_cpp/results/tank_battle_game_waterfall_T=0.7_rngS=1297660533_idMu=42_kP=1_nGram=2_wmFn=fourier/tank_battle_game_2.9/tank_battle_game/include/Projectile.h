#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile represents a game entity that moves and can detect collisions.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Move the projectile by a fixed distance
     */
    void move();

    /**
     * @brief Check if this projectile collides with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return float X coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return float Y coordinate
     */
    float get_y() const;

private:
    float x_;
    float y_;
    static constexpr float speed_ = 5.0f;  // Pixels per move
    static constexpr float collision_distance_ = 5.0f;  // Distance threshold for collision
};

#endif // PROJECTILE_H