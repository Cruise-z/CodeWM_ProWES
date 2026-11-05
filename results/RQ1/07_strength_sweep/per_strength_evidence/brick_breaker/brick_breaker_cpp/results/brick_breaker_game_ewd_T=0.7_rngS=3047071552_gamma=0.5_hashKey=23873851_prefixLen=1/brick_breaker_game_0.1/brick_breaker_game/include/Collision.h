#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses based on the collision types.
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
     * Checks if the ball has collided with the paddle.
     * 
     * @param ball The ball object to check collision for
     * @param paddle The paddle object to check collision against
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick.
     * 
     * @param ball The ball object to check collision for
     * @param brick The brick object to check collision against
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and screen boundaries
     * 
     * Checks if the ball has hit any of the screen boundaries.
     * 
     * @param ball The ball object to check collision for
     * @param screenWidth The width of the screen
     * @param screenHeight The height of the screen
     * @return bool True if collision with boundary detected, false otherwise
     */
    bool detectBoundary(const Ball& ball, float screenWidth, float screenHeight) const;

private:
    // Collision detection thresholds
    static constexpr float kCollisionThreshold = 5.0f;
};

#endif // COLLISION_H