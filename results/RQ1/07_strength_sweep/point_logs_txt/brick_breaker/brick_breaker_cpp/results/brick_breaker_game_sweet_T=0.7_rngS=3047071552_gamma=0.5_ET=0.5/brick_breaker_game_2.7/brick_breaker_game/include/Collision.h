#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection between game entities
 * 
 * This class provides methods to detect collisions between the ball
 * and other game objects like the paddle and bricks.
 */
class Collision {
public:
    /**
     * @brief Detect collision between ball and paddle
     * 
     * This function determines whether the ball has collided with the paddle
     * based on their positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * This function determines whether the ball has collided with a brick
     * based on their positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H