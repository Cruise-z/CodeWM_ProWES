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
     * @param ball The ball object to check
     * @param paddle The paddle object to check
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions.
     * 
     * @param ball The ball object to check
     * @param brick The brick object to check
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detect(const Ball& ball, const Brick& brick) const;

private:
    // No private members needed for this implementation
};

#endif // COLLISION_H