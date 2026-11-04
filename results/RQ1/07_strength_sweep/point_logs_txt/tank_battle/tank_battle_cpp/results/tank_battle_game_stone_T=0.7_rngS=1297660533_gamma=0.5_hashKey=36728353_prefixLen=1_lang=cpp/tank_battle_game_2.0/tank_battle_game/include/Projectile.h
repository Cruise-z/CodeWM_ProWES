#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Direction vector x component
     * @param dy Direction vector y component
     */
    Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

    /**
     * @brief Move the projectile according to its direction vector
     */
    void move();

    /**
     * @brief Check if this projectile collides with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(const class Tank& tank) const;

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
    int x_; //!< Current x coordinate
    int y_; //!< Current y coordinate
    int dx_; //!< Direction vector x component
    int dy_; //!< Direction vector y component
};

#endif // PROJECTILE_H