#ifndef COLLISION_H
#define COLLISION_H

/**
 * @brief Collision detection system class
 * 
 * This class provides methods for detecting collisions between game entities.
 */
class Ball;
class Paddle;
class Brick;

class Collision {
public:
    /**
     * @brief Construct a new Collision object
     * 
     * Default constructor for the collision detection system.
     */
    Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball and paddle are colliding based on their positions and dimensions.
     * 
     * @param ball Reference to the ball entity
     * @param paddle Reference to the paddle entity
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball and brick are colliding based on their positions and dimensions.
     * 
     * @param ball Reference to the ball entity
     * @param brick Reference to the brick entity
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H