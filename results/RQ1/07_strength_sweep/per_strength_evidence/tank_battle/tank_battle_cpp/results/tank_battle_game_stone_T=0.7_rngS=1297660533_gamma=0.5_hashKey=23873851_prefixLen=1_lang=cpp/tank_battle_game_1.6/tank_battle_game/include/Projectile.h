#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including its position, movement trajectory, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param start_x The starting X coordinate of the projectile
     * @param start_y The starting Y coordinate of the projectile
     * @param target_x The target X coordinate for the projectile
     * @param target_y The target Y coordinate for the projectile
     */
    Projectile(float start_x = 0.0f, float start_y = 0.0f, float target_x = 0.0f, float target_y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile along its trajectory
     * 
     * Updates the projectile's position based on its movement logic
     */
    void move();

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * Determines if the projectile's current position is close enough to a tank
     * to be considered a collision
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Get the current X coordinate of the projectile
     * 
     * @return float The X coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current Y coordinate of the projectile
     * 
     * @return float The Y coordinate
     */
    float get_y() const;

private:
    float x_;         ///< Current X coordinate of the projectile
    float y_;         ///< Current Y coordinate of the projectile
    float target_x_;  ///< Target X coordinate for the projectile
    float target_y_;  ///< Target Y coordinate for the projectile
    float speed_;     ///< Speed of the projectile movement
    float distance_;  ///< Distance traveled by the projectile
    float max_distance_; ///< Maximum distance the projectile can travel
};

#endif // PROJECTILE_H