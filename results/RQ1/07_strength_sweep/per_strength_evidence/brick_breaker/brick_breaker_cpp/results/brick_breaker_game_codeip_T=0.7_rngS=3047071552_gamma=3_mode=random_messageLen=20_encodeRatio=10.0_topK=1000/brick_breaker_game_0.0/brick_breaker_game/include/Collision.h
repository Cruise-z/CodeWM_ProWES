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
     * @param ball The ball object to check collision with
     * @param paddle The paddle object to check collision with
     * @return true if collision detected between ball and paddle
     * @return false if no collision detected between ball and paddle
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick and returns true if a collision occurs.
     * 
     * @param ball The ball object to check collision with
     * @param brick The brick object to check collision with
     * @return true if collision detected between ball and brick
     * @return false if no collision detected between ball and brick
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the game boundaries (walls) and returns true if a collision occurs.
     * 
     * @param ball The ball object to check collision with
     * @param screenWidth The width of the game screen
     * @param screenHeight The height of the game screen
     * @return true if collision detected with walls
     * @return false if no collision detected with walls
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;

private:
    // Collision detection thresholds
    static constexpr float COLLISION_THRESHOLD_X_ = 5.0f;
    static constexpr float COLLISION_THRESHOLD_Y_ = 5.0f;
};

#endif // COLLISION_H