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
     * @brief Construct a new Projectile object at specified coordinates
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Move the projectile to a new position
     * 
     * @param new_x New x coordinate
     * @param new_y New y coordinate
     */
    void move(int new_x, int new_y);

    /**
     * @brief Move the projectile by a relative amount
     * 
     * @param dx Delta x coordinate
     * @param dy Delta y coordinate
     */
    void move_by(int dx, int dy);

    /**
     * @brief Check if this projectile collides with a given tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return Current y coordinate
     */
    int get_y() const;

private:
    int x_; ///< Current x coordinate
    int y_; ///< Current y coordinate
};

#endif // PROJECTILE_H