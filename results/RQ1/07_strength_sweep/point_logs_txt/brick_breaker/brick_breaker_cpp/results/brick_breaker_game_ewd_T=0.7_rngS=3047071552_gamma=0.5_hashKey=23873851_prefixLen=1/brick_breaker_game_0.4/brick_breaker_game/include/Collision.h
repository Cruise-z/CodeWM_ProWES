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
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick and returns true if so.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has hit any of the screen boundaries and returns true if so.
     * 
     * @param ball Reference to the ball object
     * @param screenWidth Width of the game screen
     * @param screenHeight Height of the game screen
     * @return true if collision with wall detected
     * @return false if no collision with walls
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;

    /**
     * @brief Handle collision response for ball-paddle interaction
     * 
     * Reverses the ball's vertical velocity when it hits the paddle.
     * 
     * @param ball Reference to the ball object to modify
     */
    void handlePaddleCollision(Ball& ball) const;

    /**
     * @brief Handle collision response for ball-brick interaction
     * 
     * Reverses the ball's vertical velocity when it hits a brick and marks the brick as destroyed.
     * 
     * @param ball Reference to the ball object to modify
     * @param brick Reference to the brick object to destroy
     */
    void handleBrickCollision(Ball& ball, Brick& brick) const;

    /**
     * @brief Handle collision response for ball-wall interaction
     * 
     * Reverses the appropriate velocity component when the ball hits a wall.
     * 
     * @param ball Reference to the ball object to modify
     * @param wallHit Indicates which wall was hit (0 = left/right, 1 = top/bottom)
     */
    void handleWallCollision(Ball& ball, int wallHit) const;

private:
    // Collision detection parameters
    static constexpr float kCollisionThreshold_ = 5.0f;  ///< Threshold for collision detection
};

#endif // COLLISION_H