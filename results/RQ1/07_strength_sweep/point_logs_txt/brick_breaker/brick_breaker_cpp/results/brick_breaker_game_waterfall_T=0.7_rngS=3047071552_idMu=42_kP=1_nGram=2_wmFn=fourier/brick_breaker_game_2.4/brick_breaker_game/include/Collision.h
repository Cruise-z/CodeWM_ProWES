#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Collision detection and response class
 * 
 * Handles collision detection between game objects and provides
 * appropriate responses for different types of collisions.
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
     * Checks if the ball has collided with the paddle.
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
     * Checks if the ball has collided with a brick.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Handle collision response
     * 
     * Applies appropriate response when a collision occurs.
     * For example, reversing ball velocity on collision with paddle or brick.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return void
     */
    void handleResponse(Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Handle collision response with brick
     * 
     * Applies appropriate response when a collision occurs with a brick.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return void
     */
    void handleResponse(Ball& ball, const Brick& brick) const;

private:
    // Helper method to check if two rectangles overlap
    bool rectanglesOverlap(float x1, float y1, float w1, float h1,
                          float x2, float y2, float w2, float h2) const;
};

#endif // COLLISION_H