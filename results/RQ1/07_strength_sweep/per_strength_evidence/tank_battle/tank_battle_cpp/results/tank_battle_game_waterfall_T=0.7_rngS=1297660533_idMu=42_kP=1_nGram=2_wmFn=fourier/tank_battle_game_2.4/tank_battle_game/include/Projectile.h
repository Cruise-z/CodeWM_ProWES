#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile represents a game entity that moves and can collide with objects.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param direction Direction in degrees (0 = right, 90 = up, 180 = left, 270 = down)
     * @param speed Speed in units per second
     */
    Projectile(float x = 0.0f, float y = 0.0f, float direction = 0.0f, float speed = 1.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile based on its current direction and speed
     * 
     * This method updates the projectile's position based on its velocity and direction.
     */
    void move();

    /**
     * @brief Check if the projectile collides with another object
     * 
     * @param other_x X coordinate of the other object
     * @param other_y Y coordinate of the other object
     * @param radius Radius of the other object for collision detection
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(float other_x, float other_y, float radius) const;

    /**
     * @brief Get the current x coordinate
     * 
     * @return float X coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return float Y coordinate
     */
    float get_y() const;

    /**
     * @brief Get the current direction
     * 
     * @return float Direction in degrees
     */
    float get_direction() const;

    /**
     * @brief Get the speed
     * 
     * @return float Speed in units per second
     */
    float get_speed() const;

private:
    // Projectile position coordinates
    float x_;
    float y_;
    
    // Projectile direction in degrees (0 = right, 90 = up, 180 = left, 270 = down)
    float direction_;
    
    // Projectile speed in units per second
    float speed_;
};

#endif // PROJECTILE_H