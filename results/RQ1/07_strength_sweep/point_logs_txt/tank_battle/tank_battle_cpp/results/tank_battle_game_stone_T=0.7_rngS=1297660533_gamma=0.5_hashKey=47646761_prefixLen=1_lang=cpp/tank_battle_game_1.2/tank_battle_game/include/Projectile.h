#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class handles projectile movement and collision detection.
 * It maintains the projectile's position and provides methods for
 * moving and checking collisions with tanks.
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
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile by one unit in its current direction
     * 
     * This method updates the projectile's position based on its current direction.
     */
    void move();

    /**
     * @brief Check if the projectile collides with a given tank
     * 
     * This method determines whether the projectile's current position
     * intersects with the specified tank's position.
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
    int x_;      ///< Current x-coordinate of the projectile
    int y_;      ///< Current y-coordinate of the projectile
    int direction_; ///< Direction the projectile is moving (0-360 degrees)
    int speed_;  ///< Speed of the projectile movement
};

#endif // PROJECTILE_H