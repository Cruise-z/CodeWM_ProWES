#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses for each collision type.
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
     * Checks if the ball has collided with the paddle and returns true if so.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick and returns true if so.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the screen boundaries (top, bottom, left, right).
     * 
     * @param ball Reference to the ball object
     * @param screenWidth Width of the game screen
     * @param screenHeight Height of the game screen
     * @return bool True if collision with any wall detected, false otherwise
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;

    /**
     * @brief Handle collision response for ball-paddle interaction
     * 
     * Adjusts the ball's velocity when it collides with the paddle.
     * 
     * @param ball Reference to the ball object to modify
     * @param paddle Reference to the paddle object
     */
    void handlePaddleCollision(Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Handle collision response for ball-brick interaction
     * 
     * Adjusts the ball's velocity when it collides with a brick and marks the brick as destroyed.
     * 
     * @param ball Reference to the ball object to modify
     * @param brick Reference to the brick object to destroy
     */
    void handleBrickCollision(Ball& ball, Brick& brick) const;

private:
    // Helper methods for collision calculations
    bool isPointInRect(float pointX, float pointY, float rectX, float rectY, float rectWidth, float rectHeight) const;
    bool isCircleCollidingWithRect(float circleX, float circleY, float circleRadius, float rectX, float rectY, float rectWidth, float rectHeight) const;
};

#endif // COLLISION_H