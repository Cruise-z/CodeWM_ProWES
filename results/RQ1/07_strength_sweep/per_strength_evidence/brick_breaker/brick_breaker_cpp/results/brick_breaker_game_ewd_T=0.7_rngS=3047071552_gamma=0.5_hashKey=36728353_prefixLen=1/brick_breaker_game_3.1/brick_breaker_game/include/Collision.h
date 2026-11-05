#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response rules
 * 
 * The Collision class provides methods to detect collisions between
 * game entities and determine appropriate responses.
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
     * @param paddle The paddle to check collision against
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions.
     * 
     * @param ball The ball to check collision for
     * @param brick The brick to check collision against
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the top or bottom walls.
     * 
     * @param ball The ball to check collision for
     * @param windowHeight The height of the game window
     * @return true if collision with top/bottom wall detected
     * @return false if no collision
     */
    bool detectWallCollision(const Ball& ball, float windowHeight) const;

private:
    // Collision detection constants
    static constexpr float kCollisionThreshold = 5.0f;  ///< Threshold for collision detection
};

#endif // COLLISION_H