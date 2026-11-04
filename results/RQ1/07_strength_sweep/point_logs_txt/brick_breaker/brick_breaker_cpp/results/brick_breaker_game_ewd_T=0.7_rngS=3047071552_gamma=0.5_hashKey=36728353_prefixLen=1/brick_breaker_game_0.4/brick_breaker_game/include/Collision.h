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
     * Default constructor for the Collision class. No initialization
     * required as all methods are static and operate on provided objects.
     */
    Collision();

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Determines whether the ball has collided with the paddle based on
     * their positions and dimensions. Uses axis-aligned bounding box (AABB)
     * collision detection.
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Determines whether the ball has collided with a brick based on
     * their positions and dimensions. Uses axis-aligned bounding box (AABB)
     * collision detection.
     * 
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H