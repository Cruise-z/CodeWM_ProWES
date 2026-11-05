#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * The Collision class provides methods to detect collisions between
 * game entities such as the ball and paddle, or the ball and bricks.
 * It implements the core physics rules for how objects interact
 * in the game environment.
 */
class Collision {
public:
    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle based on their
     * positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their
     * positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H