#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Simple structure to represent a 2D position
 */
struct Position {
    float x;
    float y;
};

/**
 * @brief Projectile entity class
 * 
 * This class represents a projectile in the game with position and movement capabilities.
 * It also handles collision detection with other game objects.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(float x, float y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile forward
     * 
     * This method updates the projectile's position based on its current trajectory.
     * The projectile moves upward by default (y increases).
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position Current position of the projectile
     */
    Position get_position() const;

    /**
     * @brief Check if the projectile has collided with another object
     * 
     * @param x X coordinate of the object to check collision against
     * @param y Y coordinate of the object to check collision against
     * @return true if collision occurred
     * @return false if no collision occurred
     */
    bool check_collision(float x, float y) const;

private:
    Position position_;  ///< Current position of the projectile
    static constexpr float kMovementSpeed_ = 1.0f; ///< Movement speed of the projectile
};

#endif // PROJECTILE_H