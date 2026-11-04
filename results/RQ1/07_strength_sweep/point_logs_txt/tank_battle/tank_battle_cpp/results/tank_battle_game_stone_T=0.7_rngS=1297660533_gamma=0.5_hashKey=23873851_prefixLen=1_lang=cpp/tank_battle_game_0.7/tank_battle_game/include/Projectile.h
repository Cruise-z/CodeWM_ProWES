#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class handles projectile movement and collision detection.
 * It tracks the projectile's position and velocity, and can detect collisions
 * with obstacles or boundaries.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Velocity in x direction
     * @param dy Velocity in y direction
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile based on its velocity
     * 
     * Updates the projectile's position by adding its velocity components
     * to its current coordinates.
     */
    void move();

    /**
     * @brief Check if the projectile collides with an obstacle
     * 
     * Determines whether the projectile has collided with an obstacle
     * at the specified position.
     * 
     * @param obstacle_x X coordinate of the obstacle
     * @param obstacle_y Y coordinate of the obstacle
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool check_collision(float obstacle_x, float obstacle_y) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return float Current x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return float Current y coordinate
     */
    float getY() const;

private:
    float x_;      ///< Current x coordinate of the projectile
    float y_;      ///< Current y coordinate of the projectile
    float dx_;     ///< Velocity in x direction
    float dy_;     ///< Velocity in y direction
};

#endif // PROJECTILE_H