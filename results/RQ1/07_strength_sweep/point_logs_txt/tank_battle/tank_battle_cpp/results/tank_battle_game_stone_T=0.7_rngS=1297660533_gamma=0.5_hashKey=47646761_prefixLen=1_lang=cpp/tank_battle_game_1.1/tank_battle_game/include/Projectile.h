#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class handles projectile movement and collision detection.
 * It maintains the projectile's position and can detect collisions with tanks.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Move the projectile one step forward
     * 
     * This method moves the projectile in its current direction by one unit.
     */
    void move();

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true If the projectile and tank occupy the same position
     * @return false If the projectile and tank are at different positions
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return int X-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return int Y-coordinate
     */
    int get_y() const;

private:
    int x_; ///< Current x-coordinate
    int y_; ///< Current y-coordinate
};

#endif // PROJECTILE_H