#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods for detecting collisions between game objects
 * and determining appropriate responses. It encapsulates the core collision
 * rules for the game.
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
     * Checks if the ball has collided with the paddle based on their positions
     * and dimensions. A collision occurs when the ball intersects with the paddle.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions. A collision occurs when the ball intersects with the brick.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Handle collision response
     * 
     * Updates the ball's velocity based on the type of collision that occurred.
     * This method modifies the ball's direction to simulate bouncing off objects.
     * 
     * @param ball Reference to the ball object to modify
     * @param paddle Reference to the paddle object (if applicable)
     * @param brick Reference to the brick object (if applicable)
     */
    void respond(Ball& ball, const Paddle& paddle, const Brick& brick) const;

private:
    // Helper method to check if two rectangles overlap
    bool rectangleOverlap(float x1, float y1, float w1, float h1,
                         float x2, float y2, float w2, float h2) const;
};

#endif // COLLISION_H