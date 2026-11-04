#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     * 
     * Initializes the tank at a default position.
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     * 
     * Cleans up any resources held by the tank.
     */
    ~Tank();

    /**
     * @brief Move the tank
     * 
     * Updates the tank's position based on its movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile
     * 
     * Creates and launches a projectile from the tank's position.
     * 
     * @return true if projectile was fired successfully
     * @return false if unable to fire (e.g., cooldown period)
     */
    bool fire();

    /**
     * @brief Get the tank's current x position
     * 
     * @return float The x coordinate of the tank's position
     */
    float get_x() const;

    /**
     * @brief Get the tank's current y position
     * 
     * @return float The y coordinate of the tank's position
     */
    float get_y() const;

private:
    // Tank position
    float x_;
    float y_;
    
    // Movement speed
    static constexpr float kMovementSpeed = 5.0f;
    
    // Fire cooldown
    int fire_cooldown_;
    static constexpr int kMaxFireCooldown = 30;
};

#endif // TANK_H