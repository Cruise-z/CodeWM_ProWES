#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses based on the collision types.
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
     * 
     * Cleans up any resources managed by the collision detector.
     */
    ~Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Determines whether the ball and paddle are currently colliding
     * based on their positions and dimensions.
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
     * Determines whether the ball and brick are currently colliding
     * based on their positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and game boundaries
     * 
     * Determines whether the ball has hit any of the game boundaries
     * (top, bottom, left, right) and returns the boundary that was hit.
     * 
     * @param ball Reference to the ball object
     * @param screen_width Width of the game screen
     * @param screen_height Height of the game screen
     * @return int Boundary hit (0=none, 1=top, 2=bottom, 3=left, 4=right)
     */
    int detectBoundaryCollision(const Ball& ball, float screen_width, float screen_height) const;

private:
    // Collision detection constants
    static const float kCollisionThreshold;  /**< Minimum distance for collision */
};

#endif // COLLISION_H