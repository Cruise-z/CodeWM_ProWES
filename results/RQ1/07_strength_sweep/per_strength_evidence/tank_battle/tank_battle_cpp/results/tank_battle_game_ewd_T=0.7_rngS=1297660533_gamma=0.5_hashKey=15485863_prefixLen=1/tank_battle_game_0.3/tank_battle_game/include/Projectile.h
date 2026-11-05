#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection with tanks.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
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
     * @brief Move the projectile one step forward
     * 
     * This method moves the projectile one unit in its current direction
     */
    void move();

    /**
     * @brief Check if the projectile collides with a tank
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