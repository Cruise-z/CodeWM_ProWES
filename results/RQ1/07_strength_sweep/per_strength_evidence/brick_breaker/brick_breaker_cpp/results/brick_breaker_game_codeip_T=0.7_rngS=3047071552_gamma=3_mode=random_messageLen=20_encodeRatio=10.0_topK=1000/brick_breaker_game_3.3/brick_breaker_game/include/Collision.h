#ifndef COLLISION_H
#define COLLISION_H

#include <string>

// Forward declarations
class Ball;
class Paddle;
class Brick;

/**
 * @brief Collision class handles collision detection and response logic
 *        between game entities.
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object
     */
    Collision() = default;

    /**
     * @brief Destroy the Collision object
     */
    ~Collision() = default;

    /**
     * @brief Detect collision between ball and paddle
     * @param ball Reference to the ball entity
     * @param paddle Reference to the paddle entity
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * @param ball Reference to the ball entity
     * @param brick Reference to the brick entity
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H