#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection capabilities.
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
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Move the projectile one step forward
     * 
     * This method moves the projectile in its current direction by one unit.
     */
    void move();

    /**
     * @brief Check if the projectile collides with a given position
     * 
     * @param x X coordinate to check collision against
     * @param y Y coordinate to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(int x, int y) const;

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
    int x_;  ///< Current x coordinate
    int y_;  ///< Current y coordinate
};

#endif // PROJECTILE_H