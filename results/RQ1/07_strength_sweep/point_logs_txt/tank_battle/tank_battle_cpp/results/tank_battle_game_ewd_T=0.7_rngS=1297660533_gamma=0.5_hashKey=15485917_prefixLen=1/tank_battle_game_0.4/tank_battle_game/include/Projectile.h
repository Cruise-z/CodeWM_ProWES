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
     * @param dx Directional change in x
     * @param dy Directional change in y
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Destroy the Projectile object
     * 
     * Cleans up any resources held by the projectile.
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * Updates the projectile's position based on its velocity.
     */
    void move();

    /**
     * @brief Check for collision with a tank
     * 
     * Determines if the projectile has collided with a tank at the given position.
     * 
     * @param tank_x X position of the tank
     * @param tank_y Y position of the tank
     * @return true if collision occurred
     * @return false if no collision
     */
    bool check_collision(float tank_x, float tank_y) const;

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
     * @brief Check if the projectile is still active
     * 
     * A projectile is considered inactive when it goes off-screen or
     * has hit a target.
     * 
     * @return true if the projectile is still active
     * @return false if the projectile is inactive
     */
    bool is_active() const;

private:
    // Projectile position
    float x_;
    float y_;
    
    // Projectile velocity
    float dx_;
    float dy_;
    
    // Active status
    bool active_;
    
    // Movement speed
    static constexpr float kMovementSpeed = 10.0f;
    
    // Screen boundaries for activity check
    static constexpr float kScreenBoundary = 1000.0f;
};

#endif // PROJECTILE_H