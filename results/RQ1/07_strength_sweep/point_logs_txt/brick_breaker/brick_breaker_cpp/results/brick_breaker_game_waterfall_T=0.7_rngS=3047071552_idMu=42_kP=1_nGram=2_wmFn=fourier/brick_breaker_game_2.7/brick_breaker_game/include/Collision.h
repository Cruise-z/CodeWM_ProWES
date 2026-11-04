#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection between game objects
 * 
 * This class provides methods to detect collisions between different game entities
 * and determine appropriate responses.
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object
     */
    Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball and paddle overlap based on their positions and dimensions
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true if collision detected
     * @return false if no collision detected
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball and brick overlap based on their positions and dimensions
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected
     * @return false if no collision detected
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and wall boundaries
     * 
     * Checks if the ball has hit any of the boundary walls
     * 
     * @param ball Reference to the ball object
     * @param screenWidth Width of the game screen
     * @param screenHeight Height of the game screen
     * @return true if collision with wall detected
     * @return false if no collision with walls
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;
};

#endif // COLLISION_H