#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response in the Pong game
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses. It encapsulates the logic for
 * ball-paddle interactions, ball-brick interactions, and boundary collisions.
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object
     * 
     * Initializes the collision detector with default settings.
     */
    Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle and returns
     * true if a collision is detected.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick and returns
     * true if a collision is detected.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect boundary collision for the ball
     * 
     * Checks if the ball has hit any of the game boundaries
     * (top, bottom, left, right) and returns true if a boundary
     * collision is detected.
     * 
     * @param ball Reference to the ball object
     * @return bool True if boundary collision detected, false otherwise
     */
    bool detectBoundary(const Ball& ball) const;
};

#endif // COLLISION_H