#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including its position,
 * movement capabilities, and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate
     * @param y The initial y-coordinate
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Moves the projectile one unit forward in the x direction.
     * 
     * This method updates the projectile's position by moving it one unit forward
     * along the x-axis, simulating forward motion.
     */
    void move();

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return A pair representing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if the projectile has collided with a target.
     * 
     * @param target_x The x-coordinate of the target
     * @param target_y The y-coordinate of the target
     * @return true if the projectile has collided with the target, false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

private:
    std::pair<int, int> position_;  ///< The current position of the projectile
};

#endif // PROJECTILE_H