#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response in the Pong game.
 * 
 * This class provides methods for detecting collisions between game entities
 * and determining appropriate responses.
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object.
     * 
     * Initializes the collision detector with default settings.
     */
    Collision();

    /**
     * @brief Detect collision between ball and paddle.
     * 
     * Checks if the ball and paddle are colliding based on their positions and sizes.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick.
     * 
     * Checks if the ball and brick are colliding based on their positions and sizes.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls.
     * 
     * Checks if the ball has collided with the top or bottom walls.
     * 
     * @param ball Reference to the ball object
     * @param window_height Height of the game window
     * @return true If collision with top/bottom wall is detected
     * @return false If no collision with walls is detected
     */
    bool detectWallCollision(const Ball& ball, float window_height) const;

private:
    static constexpr float kCollisionThreshold_ = 5.0f; ///< Threshold for collision detection
};

#endif // COLLISION_H