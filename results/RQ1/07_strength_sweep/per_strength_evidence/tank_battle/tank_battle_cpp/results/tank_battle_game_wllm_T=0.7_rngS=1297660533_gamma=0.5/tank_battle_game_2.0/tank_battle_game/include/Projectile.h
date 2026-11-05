#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 * 
 * This class encapsulates the behavior and state of a projectile,
 * including its position and movement capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the origin.
     * 
     * Initializes the projectile at position (0.0f, 0.0f) with default speed.
     */
    Projectile();

    /**
     * @brief Constructs a new Projectile instance at a specified position.
     * 
     * @param x The initial X coordinate of the projectile
     * @param y The initial Y coordinate of the projectile
     */
    Projectile(float x, float y);

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return A pair representing the projectile's current (x, y) coordinates
     */
    std::pair<float, float> get_position() const;

    /**
     * @brief Moves the projectile forward.
     * 
     * Updates the projectile's position based on its current velocity.
     */
    void move();

    /**
     * @brief Checks for collision with a given point.
     * 
     * @param x The X coordinate of the point to check collision against
     * @param y The Y coordinate of the point to check collision against
     * @return true if the projectile collides with the point, false otherwise
     */
    bool check_collision(float x, float y) const;

private:
    float x_;                    ///< Current X coordinate of the projectile
    float y_;                    ///< Current Y coordinate of the projectile
    static constexpr float kSpeed_ = 1.0f; ///< Constant speed of the projectile
};

#endif // PROJECTILE_H