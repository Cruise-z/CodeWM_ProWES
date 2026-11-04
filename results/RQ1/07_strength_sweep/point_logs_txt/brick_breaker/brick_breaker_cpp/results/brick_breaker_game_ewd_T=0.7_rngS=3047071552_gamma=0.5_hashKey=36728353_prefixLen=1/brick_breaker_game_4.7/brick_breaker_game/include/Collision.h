#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response in the Pong game
 * 
 * The Collision class provides methods to detect collisions between game entities
 * and determine appropriate responses, such as reversing ball velocity or destroying bricks.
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
     * 
     * Checks if the ball has collided with the paddle and returns true if a collision occurred.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision detected, false otherwise
     */
    bool detectBallPaddle(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick and returns true if a collision occurred.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return bool True if collision detected, false otherwise
     */
    bool detectBallBrick(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the top or bottom walls and returns true if a collision occurred.
     * 
     * @param ball Reference to the ball object
     * @param windowHeight The height of the game window
     * @return bool True if collision with top/bottom walls detected, false otherwise
     */
    bool detectBallWalls(const Ball& ball, float windowHeight) const;

    /**
     * @brief Handle collision response
     * 
     * Processes the collision response based on the type of collision detected.
     * This may involve reversing ball velocity or marking bricks as destroyed.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object (optional)
     * @param brick Reference to the brick object (optional)
     * @param windowHeight The height of the game window (optional)
     */
    void handleCollision(Ball& ball, const Paddle& paddle = Paddle(), const Brick& brick = Brick(), float windowHeight = 0.0f) const;

private:
    // Collision detection helper methods
    bool isColliding(float ballX, float ballY, float ballRadius, float objX, float objY, float objWidth, float objHeight) const;
};

#endif // COLLISION_H