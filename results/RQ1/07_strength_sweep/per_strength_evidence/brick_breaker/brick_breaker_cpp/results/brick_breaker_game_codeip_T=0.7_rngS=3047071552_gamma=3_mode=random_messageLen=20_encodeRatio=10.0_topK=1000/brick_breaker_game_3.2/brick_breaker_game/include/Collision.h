#ifndef COLLISION_H
#define COLLISION_H

#include <string>

// Forward declarations for game entities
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
    Collision();

    /**
     * @brief Destroy the Collision object
     */
    ~Collision();

    /**
     * @brief Detect collision between ball and paddle
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return std::string Detection status message
     */
    std::string detectBallPaddleCollision(const Ball& ball, const Paddle& paddle);

    /**
     * @brief Detect collision between ball and brick
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return std::string Detection status message
     */
    std::string detectBallBrickCollision(const Ball& ball, const Brick& brick);

    /**
     * @brief Detect collision between ball and walls
     * @param ball Reference to the ball object
     * @return std::string Detection status message
     */
    std::string detectWallCollision(const Ball& ball);

private:
    // Private helper methods for collision calculations
    bool checkRectangleCollision(float x1, float y1, float w1, float h1,
                                float x2, float y2, float w2, float h2) const;
};

#endif // COLLISION_H