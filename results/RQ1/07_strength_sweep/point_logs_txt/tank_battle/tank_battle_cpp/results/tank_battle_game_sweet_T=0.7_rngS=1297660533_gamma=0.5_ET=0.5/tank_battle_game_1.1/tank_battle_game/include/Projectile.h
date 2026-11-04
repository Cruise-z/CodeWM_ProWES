#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including:
 * - Movement within the game world
 * - Collision detection with tanks
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param dx Horizontal velocity component
     * @param dy Vertical velocity component
     */
    Projectile(int x, int y, int dx, int dy);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * This method updates the projectile's position based on its velocity
     */
    void move();

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return int The x-coordinate of the projectile
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return int The y-coordinate of the projectile
     */
    int get_y() const;

private:
    int x_; ///< Current x-coordinate of the projectile
    int y_; ///< Current y-coordinate of the projectile
    int dx_; ///< Horizontal velocity component
    int dy_; ///< Vertical velocity component
};

#endif // PROJECTILE_H