#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param dx The change in x-coordinate per move
     * @param dy The change in y-coordinate per move
     */
    Projectile(int x, int y, int dx = 1, int dy = 1);

    /**
     * @brief Moves the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Checks if the projectile collides with a given position.
     * 
     * @param x The x-coordinate to check against
     * @param y The y-coordinate to check against
     * @return true if the projectile's current position matches the given position, false otherwise
     */
    bool check_collision(int x, int y) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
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