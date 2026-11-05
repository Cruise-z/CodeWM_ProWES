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
     * Checks if the ball has collided with the paddle based on their positions
     * and dimensions.
     * 
     * @param ball The ball entity to check collision for
     * @param paddle The paddle entity to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions.
     * 
     * @param ball The ball entity to check collision for
     * @param brick The brick entity to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the game boundaries (walls).
     * 
     * @param ball The ball entity to check collision for
     * @param screenWidth The width of the game screen
     * @param screenHeight The height of the game screen
     * @return true if collision with wall occurs
     * @return false if no collision with wall occurs
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;

private:
    // Collision detection thresholds
    static constexpr float COLLISION_THRESHOLD_X_ = 5.0f;
    static constexpr float COLLISION_THRESHOLD_Y_ = 5.0f;
};

#endif // COLLISION_H