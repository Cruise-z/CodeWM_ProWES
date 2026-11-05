#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including its position
 * and movement capabilities, as well as collision detection with other entities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object.
     * 
     * Initializes the projectile at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     */
    Projectile(int x, int y);

    /**
     * @brief Move the projectile by the specified offset.
     * 
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Get the current position of the projectile.
     * 
     * @return std::pair<int, int> The x and y coordinates of the projectile
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Check if the projectile collides with a given position.
     * 
     * @param x The x-coordinate to check for collision
     * @param y The y-coordinate to check for collision
     * @return true if the projectile collides with the given position
     * @return false otherwise
     */
    bool check_collision(int x, int y) const;

private:
    std::pair<int, int> position_;  ///< Current position of the projectile
};

#endif // PROJECTILE_H