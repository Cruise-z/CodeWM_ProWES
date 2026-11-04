#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods for detecting collisions between
 * game objects and determining appropriate responses.
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object
     */
    Collision() = default;

    /**
     * @brief Destroy the Collision object
     */
    ~Collision() = default;

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle.
     * 
     * @param ball The ball object to check
     * @param paddle The paddle object to check
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick.
     * 
     * @param ball The ball object to check
     * @param brick The brick object to check
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between two rectangles
     * 
     * Generic rectangle collision detection helper method.
     * 
     * @param x1 X coordinate of first rectangle
     * @param y1 Y coordinate of first rectangle
     * @param w1 Width of first rectangle
     * @param h1 Height of first rectangle
     * @param x2 X coordinate of second rectangle
     * @param y2 Y coordinate of second rectangle
     * @param w2 Width of second rectangle
     * @param h2 Height of second rectangle
     * @return true if rectangles overlap
     * @return false if rectangles don't overlap
     */
    bool detect(float x1, float y1, float w1, float h1, 
                float x2, float y2, float w2, float h2) const;

private:
    // No private members needed for this implementation
};

#endif // COLLISION_H