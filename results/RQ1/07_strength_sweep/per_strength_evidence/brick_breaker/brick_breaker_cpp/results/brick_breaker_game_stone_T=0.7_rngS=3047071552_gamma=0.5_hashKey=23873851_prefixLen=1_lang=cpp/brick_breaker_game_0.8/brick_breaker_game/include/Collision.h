#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses. It encapsulates the core physics
 * rules for ball-paddle interactions and ball-brick interactions.
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object
     * 
     * Initializes the collision detector with default settings.
     */
    Collision();

    /**
     * @brief Destroy the Collision object
     */
    ~Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle based on their
     * positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision is detected, false otherwise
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
     * @return bool True if collision is detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Handle collision response for ball and paddle
     * 
     * Updates the ball's velocity based on the collision with the paddle.
     * This typically involves reversing the Y velocity to bounce the ball.
     * 
     * @param ball Reference to the ball object to modify
     */
    void respondToPaddleCollision(Ball& ball) const;

    /**
     * @brief Handle collision response for ball and brick
     * 
     * Updates the ball's velocity based on the collision with a brick.
     * This typically involves reversing the appropriate velocity component(s)
     * depending on which side of the brick was hit.
     * 
     * @param ball Reference to the ball object to modify
     */
    void respondToBrickCollision(Ball& ball) const;

private:
    // Collision detection parameters
    static const float kCollisionTolerance;  /**< Tolerance for collision detection */
};

#endif // COLLISION_H