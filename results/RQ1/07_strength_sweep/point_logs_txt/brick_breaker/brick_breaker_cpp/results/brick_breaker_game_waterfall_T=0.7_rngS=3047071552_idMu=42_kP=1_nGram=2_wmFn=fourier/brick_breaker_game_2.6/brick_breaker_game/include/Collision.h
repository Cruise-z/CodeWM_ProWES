#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection between game objects
 * 
 * This class provides methods to detect collisions between different game entities
 * such as the ball and paddle, or the ball and bricks.
 */
class Collision {
public:
    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball and paddle overlap based on their positions and sizes.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball and brick overlap based on their positions and sizes.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H