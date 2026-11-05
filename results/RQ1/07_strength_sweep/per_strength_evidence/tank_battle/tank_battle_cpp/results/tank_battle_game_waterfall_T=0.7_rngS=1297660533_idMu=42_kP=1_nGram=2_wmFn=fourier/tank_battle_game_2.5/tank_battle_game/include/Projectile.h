#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile entity representing a projectile fired by a tank
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection with other game objects.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x coordinate of the projectile
     * @param y Initial y coordinate of the projectile
     */
    Projectile(int x, int y);

    /**
     * @brief Move the projectile forward by one unit
     * 
     * Updates the projectile's position based on its current trajectory
     */
    void move();

    /**
     * @brief Check if this projectile collides with another projectile
     * 
     * @param other Pointer to another projectile to check against
     * @return true if the projectiles are at the same position
     * @return false if the projectiles are at different positions
     */
    bool check_collision(const Projectile* other) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return int Current x coordinate
     */
    int getX() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return int Current y coordinate
     */
    int getY() const;

private:
    int x_;  ///< Current x coordinate of the projectile
    int y_;  ///< Current y coordinate of the projectile
};

#endif // PROJECTILE_H