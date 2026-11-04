#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses for game physics.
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
     * Checks if the ball has collided with the paddle based on their positions
     * and dimensions. This method implements basic rectangle collision detection.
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
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions. This method implements basic rectangle collision detection.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected
     * @return false if no collision detected
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has hit the top or bottom walls of the game area.
     * This method is used to determine if the ball should bounce vertically.
     * 
     * @param ball Reference to the ball object
     * @param window_height Height of the game window
     * @return true if collision with top/bottom wall detected
     * @return false if no collision with walls
     */
    bool detectWallCollision(const Ball& ball, float window_height) const;

private:
    // Collision detection helper methods
    bool checkRectangleCollision(float x1, float y1, float w1, float h1,
                                float x2, float y2, float w2, float h2) const;
};

#endif // COLLISION_H