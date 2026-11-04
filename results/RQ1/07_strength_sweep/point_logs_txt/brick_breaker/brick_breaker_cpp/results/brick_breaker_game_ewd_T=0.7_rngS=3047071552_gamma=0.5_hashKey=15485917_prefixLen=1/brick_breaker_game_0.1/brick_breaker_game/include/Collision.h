#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response in the Pong game
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses based on the collision type.
 */
class Collision {
public:
    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle based on their positions
     * and dimensions.
     * 
     * @param ball Reference to the ball instance
     * @param paddle Reference to the paddle instance
     * @return true if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions.
     * 
     * @param ball Reference to the ball instance
     * @param brick Reference to the brick instance
     * @return true if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and game boundaries
     * 
     * Checks if the ball has collided with the game boundaries (top, bottom, left, right).
     * 
     * @param ball Reference to the ball instance
     * @param screenWidth Width of the game screen
     * @param screenHeight Height of the game screen
     * @return true if collision with boundary occurs, false otherwise
     */
    bool detectBoundary(const Ball& ball, float screenWidth, float screenHeight) const;
};

#endif // COLLISION_H