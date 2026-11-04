#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses.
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
     * and dimensions.
     * 
     * @param ball The ball object to check collision for
     * @param paddle The paddle object to check collision with
     * @return true if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their positions
     * and dimensions.
     * 
     * @param ball The ball object to check collision for
     * @param brick The brick object to check collision with
     * @return true if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

private:
    // Collision detection thresholds
    static constexpr int COLLISION_THRESHOLD_ = 5;
};

#endif // COLLISION_H