#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response in the Pong game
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
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision occurred, false otherwise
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
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the top or bottom walls
     * 
     * @param ball Reference to the ball object
     * @param windowHeight The height of the game window
     * @return bool True if collision with top/bottom wall occurred, false otherwise
     */
    bool detectWallCollision(const Ball& ball, float windowHeight) const;

private:
    // Collision detection constants
    static constexpr float kCollisionThreshold = 5.0f;  ///< Threshold for collision detection
};

#endif // COLLISION_H