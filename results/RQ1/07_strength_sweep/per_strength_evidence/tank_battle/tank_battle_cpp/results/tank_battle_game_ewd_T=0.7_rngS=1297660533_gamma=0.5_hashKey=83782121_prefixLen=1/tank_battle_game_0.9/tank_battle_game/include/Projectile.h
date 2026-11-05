#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including its position
 * and movement logic, as well as collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position.
     * 
     * @param x The initial x coordinate
     * @param y The initial y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Move the projectile one step forward.
     * 
     * The projectile moves upward (increasing y-coordinate) by one unit each time this
     * method is called.
     */
    void move();

    /**
     * @brief Get the current position of the projectile.
     * 
     * @return A pair representing the x and y coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Check if the projectile has collided with a given position.
     * 
     * @param x The x coordinate to check against
     * @param y The y coordinate to check against
     * @return true if the projectile's current position matches the given coordinates
     * @return false otherwise
     */
    bool check_collision(int x, int y) const;

private:
    int x_;  ///< X coordinate of the projectile's position
    int y_;  ///< Y coordinate of the projectile's position
};

#endif // PROJECTILE_H