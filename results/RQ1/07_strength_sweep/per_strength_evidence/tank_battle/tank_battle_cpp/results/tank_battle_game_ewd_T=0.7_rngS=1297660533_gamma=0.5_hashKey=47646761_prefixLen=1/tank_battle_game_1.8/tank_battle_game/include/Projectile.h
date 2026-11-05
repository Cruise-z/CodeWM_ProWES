#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at position (0, 0)
     */
    Projectile();

    /**
     * @brief Constructs a new Projectile object at specified position
     * @param x The initial x-coordinate
     * @param y The initial y-coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Moves the projectile one unit forward in its current direction
     */
    void move();

    /**
     * @brief Gets the current position of the projectile
     * @return A pair representing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if the projectile has collided with a target
     * @param target_x The x-coordinate of the target
     * @param target_y The y-coordinate of the target
     * @return True if collision occurred, false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

private:
    std::pair<int, int> position_;
    static constexpr int kDefaultSpeed = 1;
};

#endif // PROJECTILE_H