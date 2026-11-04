#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at given position
     * @param x X coordinate of projectile position
     * @param y Y coordinate of projectile position
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * @param dx Change in x coordinate
     * @param dy Change in y coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Check if this projectile collides with a tank
     * @param tank Tank to check collision against
     * @return True if collision occurs, false otherwise
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * @return X coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * @return Y coordinate
     */
    int get_y() const;

private:
    int x_; /**< Current x coordinate */
    int y_; /**< Current y coordinate */
};

#endif // PROJECTILE_H