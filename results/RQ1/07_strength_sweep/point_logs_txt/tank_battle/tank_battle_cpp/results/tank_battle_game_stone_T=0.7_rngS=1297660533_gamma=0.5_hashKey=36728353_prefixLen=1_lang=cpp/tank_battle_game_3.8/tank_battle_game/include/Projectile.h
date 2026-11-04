#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position with velocity
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Velocity in x direction
     * @param dy Velocity in y direction
     */
    Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile according to its velocity
     */
    void move();

    /**
     * @brief Check if the projectile collides with a given position
     * @param x X coordinate to check collision against
     * @param y Y coordinate to check collision against
     * @return True if collision occurred, false otherwise
     */
    bool check_collision(int x, int y) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * @return X coordinate
     */
    int x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * @return Y coordinate
     */
    int y() const;

private:
    int x_;  //!< Current x coordinate
    int y_;  //!< Current y coordinate
    int dx_; //!< Velocity in x direction
    int dy_; //!< Velocity in y direction
};

#endif // PROJECTILE_H