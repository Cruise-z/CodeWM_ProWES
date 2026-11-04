#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at the specified position with velocity
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param dx Velocity in x-direction
     * @param dy Velocity in y-direction
     */
    Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

    /**
     * @brief Moves the projectile based on its velocity
     */
    void move();

    /**
     * @brief Checks for collision with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile
     * 
     * @return Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile
     * 
     * @return Current y-coordinate
     */
    int get_y() const;

private:
    int x_; //!< X-coordinate of the projectile
    int y_; //!< Y-coordinate of the projectile
    int dx_; //!< Velocity in x-direction
    int dy_; //!< Velocity in y-direction
};

#endif // PROJECTILE_H