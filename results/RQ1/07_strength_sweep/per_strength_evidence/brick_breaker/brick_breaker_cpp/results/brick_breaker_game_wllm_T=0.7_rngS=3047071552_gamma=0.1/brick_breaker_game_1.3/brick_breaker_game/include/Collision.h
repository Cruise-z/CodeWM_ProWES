#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses based on the collision type
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object
     * 
     * Initializes the collision detector with default settings
     */
    Collision();

    /**
     * @brief Destroy the Collision object
     */
    ~Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball and paddle are colliding based on their positions
     * and dimensions
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball and brick are colliding based on their positions
     * and dimensions
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has hit any of the game boundaries (top, bottom, left, right)
     * 
     * @param ball Reference to the ball object
     * @param window_width Width of the game window
     * @param window_height Height of the game window
     * @return true If collision with any wall is detected
     * @return false If no collision with walls is detected
     */
    bool detectWallCollision(const Ball& ball, float window_width, float window_height) const;

private:
    // Collision detection thresholds
    static const float kCollisionThreshold;  /**< Minimum distance for collision detection */
};

#endif // COLLISION_H