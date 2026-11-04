#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response rules
 * 
 * This class encapsulates all collision detection logic between game entities.
 * It provides methods to detect collisions between different types of objects
 * and determine appropriate responses.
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
     * Checks if the ball has collided with the game boundaries (walls).
     * 
     * @param ball Reference to the ball object
     * @param screenWidth Width of the game screen
     * @param screenHeight Height of the game screen
     * @return bool True if collision with wall occurred, false otherwise
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;

    /**
     * @brief Handle collision response between ball and paddle
     * 
     * Updates the ball's velocity based on where it hit the paddle.
     * 
     * @param ball Reference to the ball object to modify
     * @param paddle Reference to the paddle object
     */
    void handlePaddleCollision(Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Handle collision response between ball and brick
     * 
     * Updates the ball's velocity and marks the brick as destroyed upon collision.
     * 
     * @param ball Reference to the ball object to modify
     * @param brick Reference to the brick object to potentially destroy
     */
    void handleBrickCollision(Ball& ball, Brick& brick) const;

    /**
     * @brief Handle collision response between ball and walls
     * 
     * Reverses the appropriate velocity component(s) when the ball hits a wall.
     * 
     * @param ball Reference to the ball object to modify
     * @param screenWidth Width of the game screen
     * @param screenHeight Height of the game screen
     */
    void handleWallCollision(Ball& ball, float screenWidth, float screenHeight) const;

private:
    // Collision detection parameters
    static constexpr float kPaddleCollisionThreshold = 5.0f;
    static constexpr float kBrickCollisionThreshold = 5.0f;
};

#endif // COLLISION_H