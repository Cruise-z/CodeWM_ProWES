#ifndef COLLISION_H
#define COLLISION_H

/**
 * @brief Collision detection system class
 * 
 * This class provides methods for detecting collisions between game entities
 * such as Ball, Paddle, and Brick.
 */
class Ball;
class Paddle;
class Brick;

class Collision {
public:
    /**
     * @brief Detect collision between two game entities
     * 
     * This method determines whether two game entities (Ball, Paddle, Brick)
     * are currently colliding based on their positions and dimensions.
     * 
     * @param ball Reference to the ball entity
     * @param paddle Reference to the paddle entity
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * This method determines whether the ball and brick are currently
     * colliding based on their positions and dimensions.
     * 
     * @param ball Reference to the ball entity
     * @param brick Reference to the brick entity
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H