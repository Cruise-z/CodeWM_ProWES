#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at default position (0, 0) with default velocity (0, 0)
     */
    Projectile();

    /**
     * @brief Construct a new Projectile object at specified position with specified velocity
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param vel_x Velocity in x direction
     * @param vel_y Velocity in y direction
     */
    Projectile(float x, float y, float vel_x, float vel_y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile according to its velocity
     */
    void move();

    /**
     * @brief Check if this projectile collides with another projectile
     * 
     * @param other The other projectile to check collision with
     * @return true if collides, false otherwise
     */
    bool check_collision(const Projectile& other) const;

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
    // Projectile position
    float x_;
    float y_;
    
    // Projectile velocity
    float vel_x_;
    float vel_y_;
};

#endif // PROJECTILE_H