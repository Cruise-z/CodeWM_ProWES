#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses based on the collision types.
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
     * Checks if the ball has collided with the paddle.
     * 
     * @param ball The ball object to check collision for
     * @param paddle The paddle object to check collision against
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick.
     * 
     * @param ball The ball object to check collision for
     * @param brick The brick object to check collision against
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the game boundaries (walls).
     * 
     * @param ball The ball object to check collision for
     * @param screenWidth The width of the game screen
     * @param screenHeight The height of the game screen
     * @return bool True if collision detected with walls, false otherwise
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;

private:
    // Collision detection helper methods
    bool isColliding(const Ball& ball, const Paddle& paddle) const;
    bool isColliding(const Ball& ball, const Brick& brick) const;
    bool isColliding(const Ball& ball, float x, float y, float width, float height) const;
};

#endif // COLLISION_H