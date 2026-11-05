#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Collision detection and response class
 * 
 * This class handles all collision detection logic between game entities
 * and provides methods for determining when collisions occur.
 */
class Collision {
public:
    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball and paddle are overlapping or touching
     * 
     * @param ball Reference to the ball entity
     * @param paddle Reference to the paddle entity
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball and brick are overlapping or touching
     * 
     * @param ball Reference to the ball entity
     * @param brick Reference to the brick entity
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H