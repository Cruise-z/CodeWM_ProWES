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
     * @param x Initial X coordinate of the projectile
     * @param y Initial Y coordinate of the projectile
     * @param target_x Target X coordinate for the projectile
     * @param target_y Target Y coordinate for the projectile
     */
    Projectile(float x = 0.0f, float y = 0.0f, float target_x = 0.0f, float target_y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile towards its target
     * 
     * Updates the projectile's position based on its velocity and target direction
     */
    void move();

    /**
     * @brief Check if the projectile collides with a given tank
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Get the current X coordinate of the projectile
     * 
     * @return float Current X coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current Y coordinate of the projectile
     * 
     * @return float Current Y coordinate
     */
    float get_y() const;

private:
    float x_;           ///< Current X coordinate of the projectile
    float y_;           ///< Current Y coordinate of the projectile
    float target_x_;    ///< Target X coordinate for the projectile
    float target_y_;    ///< Target Y coordinate for the projectile
    float speed_;       ///< Speed of the projectile movement
    float distance_;    ///< Distance to target
    float dx_;          ///< Delta X for movement calculation
    float dy_;          ///< Delta Y for movement calculation
};

#endif // PROJECTILE_H