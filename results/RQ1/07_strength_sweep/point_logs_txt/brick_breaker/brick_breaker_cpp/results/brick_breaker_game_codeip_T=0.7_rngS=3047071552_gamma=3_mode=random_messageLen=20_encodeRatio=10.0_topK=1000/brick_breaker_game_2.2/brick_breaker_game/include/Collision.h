#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Collision class handles collision detection and response logic.
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses based on the collision types.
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
     * This method checks if the ball has collided with the paddle.
     * 
     * @param ball Reference to the ball entity
     * @param paddle Reference to the paddle entity
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * This method checks if the ball has collided with a brick.
     * 
     * @param ball Reference to the ball entity
     * @param brick Reference to the brick entity
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Handle collision response
     * 
     * This method processes the response when a collision occurs.
     * It modifies the ball's velocity based on the collision type.
     * 
     * @param ball Reference to the ball entity to modify
     * @param paddle Reference to the paddle entity (for paddle collisions)
     * @param brick Reference to the brick entity (for brick collisions)
     * @param isBrickCollision Flag indicating if collision was with brick
     */
    void respond(Ball& ball, const Paddle& paddle, const Brick& brick, bool isBrickCollision) const;

private:
    // Helper method to check if two rectangles overlap
    bool checkRectangleOverlap(float x1, float y1, float w1, float h1, 
                              float x2, float y2, float w2, float h2) const;
};

#endif // COLLISION_H