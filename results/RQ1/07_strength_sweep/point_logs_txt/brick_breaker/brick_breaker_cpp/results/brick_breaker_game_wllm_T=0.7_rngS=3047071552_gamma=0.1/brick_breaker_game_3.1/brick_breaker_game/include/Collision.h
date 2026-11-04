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
     * Determines if the ball and paddle are currently colliding.
     * 
     * @param ball The ball to check collision with
     * @param paddle The paddle to check collision with
     * @return true If the ball and paddle are colliding
     * @return false If the ball and paddle are not colliding
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Determines if the ball and brick are currently colliding.
     * 
     * @param ball The ball to check collision with
     * @param brick The brick to check collision with
     * @return true If the ball and brick are colliding
     * @return false If the ball and brick are not colliding
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Determines if the ball has collided with any wall boundaries.
     * 
     * @param ball The ball to check collision with walls
     * @return true If the ball has hit a wall
     * @return false If the ball has not hit any wall
     */
    bool detectWallCollision(const Ball& ball) const;

private:
    // Constants for collision detection
    static constexpr float wall_left_ = 0.0f;      ///< Left wall boundary
    static constexpr float wall_right_ = 800.0f;   ///< Right wall boundary
    static constexpr float wall_top_ = 0.0f;       ///< Top wall boundary
    static constexpr float wall_bottom_ = 600.0f;  ///< Bottom wall boundary
};

#endif // COLLISION_H