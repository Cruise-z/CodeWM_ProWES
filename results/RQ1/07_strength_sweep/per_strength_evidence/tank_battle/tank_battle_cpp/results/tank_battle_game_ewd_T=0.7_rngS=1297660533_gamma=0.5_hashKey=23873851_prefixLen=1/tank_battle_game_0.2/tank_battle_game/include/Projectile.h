#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection with other game entities.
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
     * @brief Moves the projectile to a new position.
     * 
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return A pair containing the x and y coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if this projectile collides with a given tank.
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

private:
    std::pair<int, int> position_;  ///< Current position of the projectile
};

#endif // PROJECTILE_H