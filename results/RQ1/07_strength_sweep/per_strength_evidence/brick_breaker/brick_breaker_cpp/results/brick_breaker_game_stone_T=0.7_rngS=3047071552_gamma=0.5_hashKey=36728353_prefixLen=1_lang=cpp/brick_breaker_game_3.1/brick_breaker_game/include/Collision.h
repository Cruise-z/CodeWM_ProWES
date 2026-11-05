#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses for game physics.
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
     * Checks if the ball has collided with the paddle based on their positions
     * and dimensions.
     * 
     * @param ball The ball to check collision for
     * @param paddle The paddle to check collision with
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions.
     * 
     * @param ball The ball to check collision for
     * @param brick The brick to check collision with
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the top or bottom walls
     * 
     * @param ball The ball to check collision for
     * @return bool True if collision with top/bottom walls occurred, false otherwise
     */
    bool detectWallCollision(const Ball& ball) const;

private:
    // Collision detection constants
    static constexpr float kBallRadius = 5.0f;
    static constexpr float kPaddleWidth = 80.0f;
    static constexpr float kPaddleHeight = 10.0f;
    static constexpr float kBrickWidth = 60.0f;
    static constexpr float kBrickHeight = 20.0f;
};

#endif // COLLISION_H