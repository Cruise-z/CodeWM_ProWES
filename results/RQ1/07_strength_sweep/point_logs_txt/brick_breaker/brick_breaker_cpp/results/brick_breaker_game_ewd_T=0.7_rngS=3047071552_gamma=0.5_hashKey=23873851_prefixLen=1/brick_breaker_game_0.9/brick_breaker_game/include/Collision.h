#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods for detecting collisions between game objects
 * and determining appropriate responses.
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
     * and dimensions.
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
     * and dimensions.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected
     * @return false if no collision
     */
    bool detect(const Ball& ball, const Brick& brick) const;

private:
    // Private helper methods for collision detection
    bool checkAxisOverlap(float ballMin, float ballMax, float objMin, float objMax) const;
};

#endif // COLLISION_H