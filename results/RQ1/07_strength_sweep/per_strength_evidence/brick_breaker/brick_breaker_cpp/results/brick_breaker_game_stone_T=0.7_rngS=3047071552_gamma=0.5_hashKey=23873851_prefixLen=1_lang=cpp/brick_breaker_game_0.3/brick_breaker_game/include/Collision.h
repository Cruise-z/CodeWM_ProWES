#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response in the game
 * 
 * This class provides methods for detecting collisions between game objects
 * and determining appropriate responses. It encapsulates the core collision
 * logic without depending on game state or rendering details.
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
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions. This is a simple axis-aligned bounding box check.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between two bricks
     * 
     * Checks if two bricks have collided with each other based on their positions
     * and dimensions. This is a simple axis-aligned bounding box check.
     * 
     * @param brick1 First brick object
     * @param brick2 Second brick object
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Brick& brick1, const Brick& brick2) const;

    /**
     * @brief Handle collision response for ball and paddle
     * 
     * Updates the ball's velocity when it collides with the paddle to simulate
     * bouncing off the paddle surface. This method modifies the ball's velocity
     * based on where it hit the paddle.
     * 
     * @param ball Reference to the ball object to modify
     * @param paddle Reference to the paddle object
     */
    void respondToPaddleCollision(Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Handle collision response for ball and brick
     * 
     * Updates the ball's velocity when it collides with a brick to simulate
     * bouncing off the brick surface. This method modifies the ball's velocity
     * appropriately based on which side of the brick was hit.
     * 
     * @param ball Reference to the ball object to modify
     * @param brick Reference to the brick object
     */
    void respondToBrickCollision(Ball& ball, const Brick& brick) const;

private:
    // Collision detection helper methods
    bool isColliding(const Ball& ball, const Paddle& paddle) const;
    bool isColliding(const Ball& ball, const Brick& brick) const;
    bool isColliding(const Brick& brick1, const Brick& brick2) const;
};

#endif // COLLISION_H