#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at the specified position with velocity
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param dx The change in x-coordinate per move
     * @param dy The change in y-coordinate per move
     */
    Projectile(int x, int y, int dx, int dy);

    /**
     * @brief Moves the projectile by its velocity
     */
    void move();

    /**
     * @brief Checks if this projectile collides with a tank
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile
     * 
     * @return The x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile
     * 
     * @return The y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< The x-coordinate of the projectile
    int y_;  ///< The y-coordinate of the projectile
    int dx_; ///< The change in x-coordinate per move
    int dy_; ///< The change in y-coordinate per move
};

#endif // PROJECTILE_H