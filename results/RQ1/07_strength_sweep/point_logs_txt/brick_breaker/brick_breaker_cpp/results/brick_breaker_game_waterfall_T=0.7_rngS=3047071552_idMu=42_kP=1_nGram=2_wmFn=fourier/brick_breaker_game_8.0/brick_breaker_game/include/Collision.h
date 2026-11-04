#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Collision class handles collision detection and response
 * between game objects such as ball, paddle, and bricks.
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
     * @brief Detect collision between ball and paddle.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detectBallPaddle(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detectBallBrick(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Handle collision response when ball hits paddle.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     */
    void handleBallPaddleCollision(Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Handle collision response when ball hits brick.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     */
    void handleBallBrickCollision(Ball& ball, Brick& brick) const;

    /**
     * @brief Detect collision between ball and screen boundaries.
     * 
     * @param ball Reference to the ball object
     * @param screenWidth Width of the screen
     * @param screenHeight Height of the screen
     * @return true If collision with boundaries is detected
     * @return false If no collision with boundaries is detected
     */
    bool detectScreenBoundaries(const Ball& ball, float screenWidth, float screenHeight) const;

    /**
     * @brief Handle collision response when ball hits screen boundaries.
     * 
     * @param ball Reference to the ball object
     * @param screenWidth Width of the screen
     * @param screenHeight Height of the screen
     */
    void handleScreenBoundaryCollision(Ball& ball, float screenWidth, float screenHeight) const;

private:
    // Collision detection parameters
    static constexpr float kCollisionTolerance = 0.1f; /**< Tolerance for collision detection */
};

#endif // COLLISION_H