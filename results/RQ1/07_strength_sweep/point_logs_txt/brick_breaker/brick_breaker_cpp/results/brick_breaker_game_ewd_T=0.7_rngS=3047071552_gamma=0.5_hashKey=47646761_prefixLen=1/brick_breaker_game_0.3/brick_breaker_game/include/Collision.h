#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response in the Pong game
 * 
 * The Collision class provides methods to detect collisions between
 * game entities such as the ball and paddle, or the ball and bricks.
 * It also handles the appropriate responses to these collisions.
 */
class Collision {
public:
    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle based on their
     * positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their
     * positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Handle collision response for ball and paddle
     * 
     * Updates the ball's velocity when it collides with the paddle,
     * typically reversing the Y velocity and adjusting X velocity based
     * on where the ball hit the paddle.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     */
    void respondToPaddleCollision(Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Handle collision response for ball and brick
     * 
     * Updates the ball's velocity when it collides with a brick,
     * typically reversing the Y velocity and marking the brick as destroyed.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     */
    void respondToBrickCollision(Ball& ball, Brick& brick) const;
};

#endif // COLLISION_H