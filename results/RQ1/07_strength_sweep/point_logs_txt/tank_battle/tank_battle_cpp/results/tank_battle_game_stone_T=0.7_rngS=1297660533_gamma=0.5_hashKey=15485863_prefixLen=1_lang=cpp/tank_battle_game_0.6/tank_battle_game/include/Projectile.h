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
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Moves the projectile to a new position.
     * 
     * @param new_x The new x-coordinate.
     * @param new_y The new y-coordinate.
     */
    void move(int new_x, int new_y);

    /**
     * @brief Checks if the projectile collides with a given position.
     * 
     * @param x The x-coordinate to check collision against.
     * @param y The y-coordinate to check collision against.
     * @return true if the projectile collides with the given position, false otherwise.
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
    int x_;  ///< The x-coordinate of the projectile's position.
    int y_;  ///< The y-coordinate of the projectile's position.
};

#endif // PROJECTILE_H