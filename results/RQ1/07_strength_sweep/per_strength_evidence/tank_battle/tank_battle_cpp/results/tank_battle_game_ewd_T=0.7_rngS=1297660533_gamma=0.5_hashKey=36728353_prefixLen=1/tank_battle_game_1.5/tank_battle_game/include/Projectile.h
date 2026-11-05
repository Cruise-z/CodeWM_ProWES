#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including its position
 * and movement capabilities, as well as collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x The initial x coordinate
     * @param y The initial y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile one step forward
     * 
     * The projectile moves in its current direction (assumed to be along x-axis)
     */
    void move();

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return int The x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return int The y coordinate
     */
    int get_y() const;

    /**
     * @brief Check if the projectile collides with a target at given coordinates
     * 
     * @param target_x The x coordinate of the target
     * @param target_y The y coordinate of the target
     * @return true if collision occurs
     * @return false if no collision
     */
    bool check_collision(int target_x, int target_y) const;

private:
    int x_;  //!< Current x coordinate of the projectile
    int y_;  //!< Current y coordinate of the projectile
};

#endif // PROJECTILE_H