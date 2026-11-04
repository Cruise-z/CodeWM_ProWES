#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses.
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
     * @param ball The ball to check collision for
     * @param paddle The paddle to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick.
     * 
     * @param ball The ball to check collision for
     * @param brick The brick to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect wall collision
     * 
     * Checks if the ball has collided with any of the game walls.
     * 
     * @param ball The ball to check collision for
     * @param screenWidth The width of the game screen
     * @param screenHeight The height of the game screen
     * @return true if collision with wall occurs
     * @return false if no wall collision occurs
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;

private:
    // Default collision threshold for pixel-perfect detection
    static constexpr float kCollisionThreshold = 5.0f;
};

#endif // COLLISION_H