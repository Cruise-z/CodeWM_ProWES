#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses based on the collision types.
 */
class Collision {
public:
    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle based on their positions
     * and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision is detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return bool True if collision is detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Handle collision response for ball and paddle
     * 
     * Adjusts the ball's velocity when it collides with the paddle to simulate
     * bouncing off the paddle surface.
     * 
     * @param ball Reference to the ball object to modify
     * @param paddle Reference to the paddle object
     */
    void respondToPaddleCollision(Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Handle collision response for ball and brick
     * 
     * Destroys the brick and adjusts the ball's velocity when it collides with
     * a brick to simulate bouncing off the brick surface.
     * 
     * @param ball Reference to the ball object to modify
     * @param brick Reference to the brick object to potentially destroy
     */
    void respondToBrickCollision(Ball& ball, Brick& brick) const;
};

#endif // COLLISION_H