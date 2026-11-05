#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * Initializes the projectile at a given position with a direction.
     * 
     * @param x Initial x position
     * @param y Initial y position
     */
    Projectile(float x, float y);

    /**
     * @brief Destroy the Projectile object
     * 
     * Cleans up any resources held by the projectile.
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * Updates the projectile's position based on its movement logic.
     */
    void move();

    /**
     * @brief Check for collisions with other objects
     * 
     * Determines if the projectile has collided with any other game objects.
     * 
     * @return true if collision occurred
     * @return false if no collision
     */
    bool check_collision();

    /**
     * @brief Get the projectile's current x position
     * 
     * @return float The x coordinate of the projectile's position
     */
    float get_x() const;

    /**
     * @brief Get the projectile's current y position
     * 
     * @return float The y coordinate of the projectile's position
     */
    float get_y() const;

    /**
     * @brief Check if the projectile is active
     * 
     * @return true if the projectile is still active (not expired or hit)
     * @return false if the projectile has been destroyed
     */
    bool is_active() const;

private:
    // Projectile position
    float x_;
    float y_;
    
    // Movement speed
    static constexpr float kMovementSpeed = 10.0f;
    
    // Active status
    bool active_;
};

#endif // PROJECTILE_H