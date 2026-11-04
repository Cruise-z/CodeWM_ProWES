#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object.
     * @param x The initial x-coordinate.
     * @param y The initial y-coordinate.
     * @param dx The change in x per move.
     * @param dy The change in y per move.
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Moves the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Gets the current position of the projectile.
     * @return A pair representing the x and y coordinates.
     */
    std::pair<float, float> get_position() const;

    /**
     * @brief Checks if the projectile collides with a given position.
     * @param x The x-coordinate to check against.
     * @param y The y-coordinate to check against.
     * @return True if there is a collision, false otherwise.
     */
    bool check_collision(float x, float y) const;

private:
    std::pair<float, float> position_;
    std::pair<float, float> velocity_;
};

#endif // PROJECTILE_H