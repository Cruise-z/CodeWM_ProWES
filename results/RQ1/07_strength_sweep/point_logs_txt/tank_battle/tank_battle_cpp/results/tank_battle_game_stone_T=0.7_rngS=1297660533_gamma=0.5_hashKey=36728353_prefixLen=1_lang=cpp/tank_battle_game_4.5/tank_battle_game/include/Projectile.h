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
     * @brief Construct a new Projectile object at the specified position with velocity
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Velocity in x direction
     * @param dy Velocity in y direction
     */
    Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile based on its velocity
     * 
     * This method updates the projectile's position based on its velocity.
     */
    void move();

    /**
     * @brief Check if the projectile collides with a given position
     * 
     * @param x X coordinate to check for collision
     * @param y Y coordinate to check for collision
     * @return true if the projectile collides with the given position
     * @return false if the projectile does not collide with the given position
     */
    bool check_collision(int x, int y) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return int The x coordinate
     */
    int x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return int The y coordinate
     */
    int y() const;

private:
    int x_; //!< Current x coordinate
    int y_; //!< Current y coordinate
    int dx_; //!< Velocity in x direction
    int dy_; //!< Velocity in y direction
};

#endif // PROJECTILE_H