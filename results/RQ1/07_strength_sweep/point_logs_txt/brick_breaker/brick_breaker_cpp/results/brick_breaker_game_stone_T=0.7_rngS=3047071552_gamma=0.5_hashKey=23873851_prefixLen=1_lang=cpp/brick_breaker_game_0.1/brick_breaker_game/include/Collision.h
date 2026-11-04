#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses based on the collision type.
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
     * Checks if the ball has collided with the paddle and returns true if a collision occurs.
     * 
     * @param ball The ball object to check collision for
     * @param paddle The paddle object to check collision with
     * @return true if collision detected
     * @return false if no collision detected
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick and returns true if a collision occurs.
     * 
     * @param ball The ball object to check collision for
     * @param brick The brick object to check collision with
     * @return true if collision detected
     * @return false if no collision detected
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the game boundaries (walls) and returns true if a collision occurs.
     * 
     * @param ball The ball object to check collision for
     * @param window_width The width of the game window
     * @param window_height The height of the game window
     * @return true if collision with wall detected
     * @return false if no collision with wall detected
     */
    bool detectWallCollision(const Ball& ball, float window_width, float window_height) const;

private:
    // Collision thresholds
    static constexpr float kCollisionThreshold = 5.0f;
};

#endif // COLLISION_H