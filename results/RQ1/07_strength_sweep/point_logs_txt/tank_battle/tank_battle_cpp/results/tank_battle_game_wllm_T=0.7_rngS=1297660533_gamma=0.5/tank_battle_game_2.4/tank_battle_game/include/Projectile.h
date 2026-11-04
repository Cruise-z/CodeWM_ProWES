#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior and state of a projectile,
 * including its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position with velocity.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     * @param dx The change in x per move (velocity).
     * @param dy The change in y per move (velocity).
     */
    Projectile(int x, int y, int dx, int dy);

    /**
     * @brief Destroys the Projectile instance.
     */
    ~Projectile();

    /**
     * @brief Moves the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Checks if the projectile collides with a given point.
     * 
     * @param x The x-coordinate of the point to check.
     * @param y The y-coordinate of the point to check.
     * @return True if the projectile is at the given point, false otherwise.
     */
    bool check_collision(int x, int y) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate.
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate.
     */
    int get_y() const;

private:
    int x_;  ///< The x-coordinate of the projectile's position
    int y_;  ///< The y-coordinate of the projectile's position
    int dx_; ///< The change in x per move (velocity)
    int dy_; ///< The change in y per move (velocity)
};

#endif // PROJECTILE_H