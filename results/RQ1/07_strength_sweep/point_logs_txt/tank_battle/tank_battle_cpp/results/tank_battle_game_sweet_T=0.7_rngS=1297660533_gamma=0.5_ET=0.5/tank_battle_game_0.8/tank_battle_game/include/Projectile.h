#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position with velocity.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     * @param dx The change in x-coordinate per move.
     * @param dy The change in y-coordinate per move.
     */
    Projectile(int x = 0, int y = 0, int dx = 0, int dy = 0);

    /**
     * @brief Moves the projectile by its velocity.
     */
    void move();

    /**
     * @brief Checks if this projectile collides with the given tank.
     * 
     * @param tank The tank to check collision against.
     * @return true if the projectile and tank occupy the same position, false otherwise.
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate of the projectile.
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate of the projectile.
     */
    int get_y() const;

private:
    int x_;  //!< The x-coordinate of the projectile.
    int y_;  //!< The y-coordinate of the projectile.
    int dx_; //!< The change in x-coordinate per move.
    int dy_; //!< The change in y-coordinate per move.
};

#endif // PROJECTILE_H