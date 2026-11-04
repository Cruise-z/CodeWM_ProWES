#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Moves the projectile one unit in the specified direction.
     * 
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Checks if the projectile collides with a given position.
     * 
     * @param x The x-coordinate to check against
     * @param y The y-coordinate to check against
     * @return true if the projectile is at the specified position, false otherwise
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
    int x_; ///< The current x-coordinate of the projectile
    int y_; ///< The current y-coordinate of the projectile
};

#endif // PROJECTILE_H