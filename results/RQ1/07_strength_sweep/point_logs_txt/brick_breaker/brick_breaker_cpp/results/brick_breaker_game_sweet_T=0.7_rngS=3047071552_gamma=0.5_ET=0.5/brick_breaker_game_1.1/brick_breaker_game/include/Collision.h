#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses based on the collision types.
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
     * Checks if the ball and paddle are colliding based on their positions
     * and dimensions. This is a simple axis-aligned bounding box check.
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
     * Checks if the ball and brick are colliding based on their positions
     * and dimensions. This is a simple axis-aligned bounding box check.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Brick& brick) const;

private:
    // Collision detection constants
    static constexpr float BALL_RADIUS = 5.0f;
    static constexpr float PADDLE_WIDTH = 60.0f;
    static constexpr float PADDLE_HEIGHT = 10.0f;
    static constexpr float BRICK_WIDTH = 50.0f;
    static constexpr float BRICK_HEIGHT = 20.0f;
};

#endif // COLLISION_H