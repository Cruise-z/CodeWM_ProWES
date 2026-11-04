#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It maintains its position and provides
 * methods to update its state and check for collisions with other entities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * Updates the projectile's position based on its current velocity
     * or movement logic.
     */
    void move();

    /**
     * @brief Check if this projectile collides with a given tank
     * 
     * @param tank The tank to check collision against
     * @return true if collision detected
     * @return false if no collision detected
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
    float x_; //!< Current x-coordinate of the projectile
    float y_; //!< Current y-coordinate of the projectile
};

#endif // PROJECTILE_H