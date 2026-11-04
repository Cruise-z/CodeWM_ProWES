#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param target_x The target x-coordinate the projectile is moving towards
     * @param target_y The target y-coordinate the projectile is moving towards
     */
    Projectile(float x = 0.0f, float y = 0.0f, float target_x = 0.0f, float target_y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile towards its target
     * 
     * Updates the projectile's position based on its velocity towards the target
     */
    void move();

    /**
     * @brief Check if the projectile collides with a given tank
     * 
     * @param tank The tank to check collision against
     * @return true If the projectile and tank are close enough to be considered colliding
     * @return false If there is no collision
     */
    bool check_collision(const Tank& tank) const;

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
    float x_;         ///< Current x-coordinate of the projectile
    float y_;         ///< Current y-coordinate of the projectile
    float target_x_;  ///< Target x-coordinate the projectile is moving towards
    float target_y_;  ///< Target y-coordinate the projectile is moving towards
    float speed_;     ///< Speed of the projectile movement
    float distance_;  ///< Distance to target (used for movement calculation)
};

#endif // PROJECTILE_H