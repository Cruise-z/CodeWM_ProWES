#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * The Collision class provides methods to detect collisions between
 * game entities and determine appropriate responses. It encapsulates
 * the core collision physics and rules for the game.
 */
class Collision {
public:
    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball and paddle overlap or collide based on their
     * positions and dimensions.
     * 
     * @param ball Reference to the ball entity
     * @param paddle Reference to the paddle entity
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball and brick overlap or collide based on their
     * positions and dimensions.
     * 
     * @param ball Reference to the ball entity
     * @param brick Reference to the brick entity
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between two bricks
     * 
     * Checks if two bricks overlap or collide based on their
     * positions and dimensions.
     * 
     * @param brick1 First brick entity
     * @param brick2 Second brick entity
     * @return true if collision detected, false otherwise
     */
    bool detect(const Brick& brick1, const Brick& brick2) const;
};

#endif // COLLISION_H