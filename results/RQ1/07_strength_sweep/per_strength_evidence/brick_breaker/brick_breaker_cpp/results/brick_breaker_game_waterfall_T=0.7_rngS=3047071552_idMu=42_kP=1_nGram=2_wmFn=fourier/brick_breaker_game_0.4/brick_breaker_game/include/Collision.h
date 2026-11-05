#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses based on the collision type.
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object
     */
    Collision();

    /**
     * @brief Destroy the Collision object
     */
    ~Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * This method checks if the ball has collided with the paddle
     * based on their current positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * This method checks if the ball has collided with a brick
     * based on their current positions and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and top/bottom walls
     * 
     * This method checks if the ball has hit the top or bottom wall
     * 
     * @param ball Reference to the ball object
     * @param windowHeight Height of the game window
     * @return true if collision with wall detected
     * @return false if no collision
     */
    bool detectWallCollision(const Ball& ball, float windowHeight) const;

    /**
     * @brief Detect collision between ball and left/right walls
     * 
     * This method checks if the ball has hit the left or right wall
     * 
     * @param ball Reference to the ball object
     * @param windowWidth Width of the game window
     * @return true if collision with wall detected
     * @return false if no collision
     */
    bool detectWallCollision(const Ball& ball, float windowWidth) const;

private:
    // No private members needed for this implementation
};

#endif // COLLISION_H