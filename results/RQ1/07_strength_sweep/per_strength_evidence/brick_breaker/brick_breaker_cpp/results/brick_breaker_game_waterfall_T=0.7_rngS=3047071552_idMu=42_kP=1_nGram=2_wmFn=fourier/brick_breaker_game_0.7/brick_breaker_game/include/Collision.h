#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses. It encapsulates the core collision
 * rules of the Pong game.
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
     * Checks if the ball has collided with the paddle based on their
     * positions and dimensions.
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
     * Checks if the ball has collided with a brick based on their
     * positions and dimensions.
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
     * Checks if the ball has collided with the top or bottom walls
     * 
     * @param ball Reference to the ball object
     * @param window_height Height of the game window
     * @return true if collision with top/bottom wall detected
     * @return false if no collision
     */
    bool detectWallCollision(const Ball& ball, float window_height) const;

private:
    // Collision thresholds
    static constexpr float COLLISION_THRESHOLD_X_ = 5.0f;
    static constexpr float COLLISION_THRESHOLD_Y_ = 5.0f;
};

#endif // COLLISION_H