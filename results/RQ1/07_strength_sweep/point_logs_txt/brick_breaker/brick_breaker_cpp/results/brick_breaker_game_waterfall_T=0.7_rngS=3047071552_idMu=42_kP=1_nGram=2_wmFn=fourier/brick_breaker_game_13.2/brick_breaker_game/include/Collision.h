#ifndef COLLISION_H
#define COLLISION_H

/**
 * @file Collision.h
 * @brief Header file for the Collision class that handles collision detection.
 */

/**
 * @class Collision
 * @brief Handles collision detection and response between game entities.
 * 
 * This class provides methods to detect collisions between different game
 * entities such as the ball and paddle, or ball and bricks.
 */
class Collision {
public:
    /**
     * @brief Detect collision between a ball and a paddle.
     * 
     * Checks if the ball has collided with the paddle based on their
     * positions and dimensions.
     * 
     * @param ball Reference to the Ball object
     * @param paddle Reference to the Paddle object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between a ball and a brick.
     * 
     * Checks if the ball has collided with a brick based on their
     * positions and dimensions.
     * 
     * @param ball Reference to the Ball object
     * @param brick Reference to the Brick object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between two bricks.
     * 
     * Checks if two bricks have collided based on their positions and dimensions.
     * 
     * @param brick1 First brick reference
     * @param brick2 Second brick reference
     * @return true if collision detected, false otherwise
     */
    bool detect(const Brick& brick1, const Brick& brick2) const;
};

#endif // COLLISION_H