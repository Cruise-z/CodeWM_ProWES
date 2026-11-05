#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses for game physics.
 */
class Collision {
public:
    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle based on their positions
     * and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true if collision occurs, false otherwise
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
     * @return true if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the left, right, or top/bottom walls
     * based on the ball's position and the game boundaries.
     * 
     * @param ball Reference to the ball object
     * @param screenWidth Width of the game screen
     * @param screenHeight Height of the game screen
     * @return true if collision with wall occurs, false otherwise
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;
};

#endif // COLLISION_H