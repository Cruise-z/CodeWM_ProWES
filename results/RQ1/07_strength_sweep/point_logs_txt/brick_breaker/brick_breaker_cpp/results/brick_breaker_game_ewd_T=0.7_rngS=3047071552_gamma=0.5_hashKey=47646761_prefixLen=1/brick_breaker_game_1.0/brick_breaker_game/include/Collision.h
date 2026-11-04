#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses.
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
     * @param ball The ball object
     * @param paddle The paddle object
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions.
     * 
     * @param ball The ball object
     * @param brick The brick object
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool detect(const Ball& ball, const Brick& brick) const;

private:
    // Helper method to check if two rectangles overlap
    bool rectangles_overlap(float x1, float y1, float w1, float h1,
                           float x2, float y2, float w2, float h2) const;
};

#endif // COLLISION_H