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
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Move the projectile one unit forward
     * 
     * This method updates the projectile's position based on its current direction.
     */
    void move();

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * This method determines if the projectile's current position is close enough
     * to the tank's position to constitute a collision.
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision occurs, false otherwise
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
    int direction_; ///< Direction the projectile is moving (in degrees)
    static constexpr int SPEED = 1; ///< Speed of the projectile movement
};

#endif // PROJECTILE_H