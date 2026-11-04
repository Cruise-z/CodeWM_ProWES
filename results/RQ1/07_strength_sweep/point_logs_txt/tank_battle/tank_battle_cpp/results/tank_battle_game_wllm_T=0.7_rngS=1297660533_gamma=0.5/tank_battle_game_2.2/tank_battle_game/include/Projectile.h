#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     * @param dx The change in x-coordinate per move operation.
     * @param dy The change in y-coordinate per move operation.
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
     * @brief Gets the current position of the projectile.
     * 
     * @return A pair representing the projectile's current (x, y) coordinates.
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if the projectile collides with a given point.
     * 
     * @param x The x-coordinate of the point to check collision against.
     * @param y The y-coordinate of the point to check collision against.
     * @return True if the projectile collides with the point, false otherwise.
     */
    bool check_collision(int x, int y) const;

private:
    int x_; //!< The x-coordinate of the projectile's position
    int y_; //!< The y-coordinate of the projectile's position
    int dx_; //!< The change in x-coordinate per move operation
    int dy_; //!< The change in y-coordinate per move operation
};

#endif // PROJECTILE_H