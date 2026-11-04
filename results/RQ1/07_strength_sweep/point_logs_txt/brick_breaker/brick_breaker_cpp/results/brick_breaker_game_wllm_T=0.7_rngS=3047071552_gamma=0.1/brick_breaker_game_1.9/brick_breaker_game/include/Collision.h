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
     * 
     * Initializes the collision detector with default settings.
     */
    Collision();

    /**
     * @brief Destroy the Collision object
     */
    ~Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball and paddle overlap based on their positions and dimensions.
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
     * Checks if the ball and brick overlap based on their positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision with walls
     * 
     * Checks if the ball has hit the top, bottom, left, or right walls.
     * 
     * @param ball Reference to the ball object
     * @param window_width Width of the game window
     * @param window_height Height of the game window
     * @return true if collision with any wall
     * @return false if no wall collision
     */
    bool detectWallCollision(const Ball& ball, float window_width, float window_height) const;

private:
    // Collision detection thresholds
    static const float kCollisionThreshold;
};

#endif // COLLISION_H