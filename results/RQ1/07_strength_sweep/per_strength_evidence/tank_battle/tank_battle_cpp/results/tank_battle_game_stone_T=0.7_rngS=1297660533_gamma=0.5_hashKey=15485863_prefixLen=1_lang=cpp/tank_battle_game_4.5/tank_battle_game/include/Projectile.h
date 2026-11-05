#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position with velocity
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param dx The change in x-coordinate per update
     * @param dy The change in y-coordinate per update
     */
    Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

    /**
     * @brief Updates the projectile's position based on its velocity
     */
    void move();

    /**
     * @brief Checks for collision with a tank
     * 
     * @param tank The tank to check collision against
     * @return True if collision occurs, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile
     * 
     * @return The x-coordinate of the projectile
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile
     * 
     * @return The y-coordinate of the projectile
     */
    int get_y() const;

private:
    int x_;  ///< The x-coordinate of the projectile
    int y_;  ///< The y-coordinate of the projectile
    int dx_; ///< The change in x-coordinate per update
    int dy_; ///< The change in y-coordinate per update
};

#endif // PROJECTILE_H