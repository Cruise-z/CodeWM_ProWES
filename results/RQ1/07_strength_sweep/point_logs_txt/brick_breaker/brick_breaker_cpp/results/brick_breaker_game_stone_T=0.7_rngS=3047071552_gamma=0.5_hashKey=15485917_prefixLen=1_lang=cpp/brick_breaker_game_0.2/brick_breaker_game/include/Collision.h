#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response in the Pong game
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses. It encapsulates the core physics
 * logic for ball-paddle interactions and ball-brick interactions.
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object
     * 
     * Default constructor for the Collision class. Initializes
     * any necessary internal state for collision detection.
     */
    Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Determines whether the ball and paddle are currently colliding
     * based on their positions and dimensions.
     * 
     * @param ball Reference to the ball instance
     * @param paddle Reference to the paddle instance
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Determines whether the ball and brick are currently colliding
     * based on their positions and dimensions.
     * 
     * @param ball Reference to the ball instance
     * @param brick Reference to the brick instance
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H