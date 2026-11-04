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
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball and paddle overlap based on their positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball and brick overlap based on their positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between two bricks
     * 
     * Checks if two bricks overlap based on their positions and dimensions.
     * 
     * @param brick1 First brick object
     * @param brick2 Second brick object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Brick& brick1, const Brick& brick2) const;
};

#endif // COLLISION_H