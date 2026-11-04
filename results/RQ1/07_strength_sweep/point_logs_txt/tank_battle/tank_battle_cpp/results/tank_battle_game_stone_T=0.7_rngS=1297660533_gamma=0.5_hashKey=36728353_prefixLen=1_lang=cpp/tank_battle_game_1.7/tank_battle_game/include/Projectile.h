#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Change in x coordinate per move
     * @param dy Change in y coordinate per move
     */
    Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile by its velocity
     */
    void move();

    /**
     * @brief Check if this projectile collides with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision occurs
     * @return false if no collision
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return int Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return int Current y coordinate
     */
    int get_y() const;

private:
    int x_; ///< Current x coordinate
    int y_; ///< Current y coordinate
    int dx_; ///< Change in x coordinate per move
    int dy_; ///< Change in y coordinate per move
};

#endif // PROJECTILE_H