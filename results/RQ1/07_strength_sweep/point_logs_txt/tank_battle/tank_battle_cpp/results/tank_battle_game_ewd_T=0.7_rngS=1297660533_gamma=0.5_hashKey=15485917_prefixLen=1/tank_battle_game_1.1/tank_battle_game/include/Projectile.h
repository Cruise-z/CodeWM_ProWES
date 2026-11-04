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
 * This class represents a projectile in the game with movement and collision detection capabilities.
 * It encapsulates the projectile's position and provides methods for moving and detecting collisions.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at a specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(float x, float y);

    /**
     * @brief Move the projectile forward
     * 
     * This method updates the projectile's position based on its current velocity.
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position Current position of the projectile
     */
    Position get_position() const;

    /**
     * @brief Check if the projectile has collided with a target
     * 
     * @param target_x X coordinate of the target
     * @param target_y Y coordinate of the target
     * @return true if collision occurred
     * @return false if no collision occurred
     */
    bool check_collision(float target_x, float target_y) const;

private:
    Position position_;  ///< Current position of the projectile
    static constexpr float velocity_ = 1.0f; ///< Constant velocity of the projectile (upward movement)
};

#endif // PROJECTILE_H