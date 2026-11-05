#ifndef COLLISION_H
#define COLLISION_H

/**
 * @brief Collision class handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and respond appropriately to those collisions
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
     * @brief Detect collision between two rectangles
     * 
     * @param x1 X coordinate of first rectangle's top-left corner
     * @param y1 Y coordinate of first rectangle's top-left corner
     * @param width1 Width of first rectangle
     * @param height1 Height of first rectangle
     * @param x2 X coordinate of second rectangle's top-left corner
     * @param y2 Y coordinate of second rectangle's top-left corner
     * @param width2 Width of second rectangle
     * @param height2 Height of second rectangle
     * @return true if rectangles overlap
     * @return false if rectangles do not overlap
     */
    bool detect(float x1, float y1, float width1, float height1,
                float x2, float y2, float width2, float height2) const;

    /**
     * @brief Detect collision between ball and paddle
     * 
     * @param ball_x X coordinate of ball's center
     * @param ball_y Y coordinate of ball's center
     * @param ball_radius Radius of the ball
     * @param paddle_x X coordinate of paddle's top-left corner
     * @param paddle_y Y coordinate of paddle's top-left corner
     * @param paddle_width Width of the paddle
     * @param paddle_height Height of the paddle
     * @return true if ball and paddle collide
     * @return false if ball and paddle do not collide
     */
    bool detectBallPaddle(float ball_x, float ball_y, float ball_radius,
                          float paddle_x, float paddle_y,
                          float paddle_width, float paddle_height) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * @param ball_x X coordinate of ball's center
     * @param ball_y Y coordinate of ball's center
     * @param ball_radius Radius of the ball
     * @param brick_x X coordinate of brick's top-left corner
     * @param brick_y Y coordinate of brick's top-left corner
     * @param brick_width Width of the brick
     * @param brick_height Height of the brick
     * @return true if ball and brick collide
     * @return false if ball and brick do not collide
     */
    bool detectBallBrick(float ball_x, float ball_y, float ball_radius,
                         float brick_x, float brick_y,
                         float brick_width, float brick_height) const;

    /**
     * @brief Detect collision between ball and wall boundaries
     * 
     * @param ball_x X coordinate of ball's center
     * @param ball_y Y coordinate of ball's center
     * @param ball_radius Radius of the ball
     * @param screen_width Width of the game screen
     * @param screen_height Height of the game screen
     * @return true if ball hits any wall boundary
     * @return false if ball doesn't hit any wall boundary
     */
    bool detectWallCollision(float ball_x, float ball_y, float ball_radius,
                             float screen_width, float screen_height) const;

    /**
     * @brief Handle collision response for ball and paddle
     * 
     * @param ball_dx Current horizontal velocity of the ball
     * @param ball_dy Current vertical velocity of the ball
     * @param paddle_x X coordinate of paddle's top-left corner
     * @param paddle_y Y coordinate of paddle's top-left corner
     * @param paddle_width Width of the paddle
     * @param paddle_height Height of the paddle
     * @param ball_radius Radius of the ball
     * @param hit_side Side of the paddle that was hit (0=left, 1=right, 2=top, 3=bottom)
     * @param new_dx New horizontal velocity of the ball after collision
     * @param new_dy New vertical velocity of the ball after collision
     */
    void handleBallPaddleCollision(float ball_dx, float ball_dy,
                                   float paddle_x, float paddle_y,
                                   float paddle_width, float paddle_height,
                                   float ball_radius, int hit_side,
                                   float& new_dx, float& new_dy) const;

    /**
     * @brief Handle collision response for ball and brick
     * 
     * @param ball_dx Current horizontal velocity of the ball
     * @param ball_dy Current vertical velocity of the ball
     * @param brick_x X coordinate of brick's top-left corner
     * @param brick_y Y coordinate of brick's top-left corner
     * @param brick_width Width of the brick
     * @param brick_height Height of the brick
     * @param ball_radius Radius of the ball
     * @param hit_side Side of the brick that was hit (0=left, 1=right, 2=top, 3=bottom)
     * @param new_dx New horizontal velocity of the ball after collision
     * @param new_dy New vertical velocity of the ball after collision
     */
    void handleBallBrickCollision(float ball_dx, float ball_dy,
                                  float brick_x, float brick_y,
                                  float brick_width, float brick_height,
                                  float ball_radius, int hit_side,
                                  float& new_dx, float& new_dy) const;

    /**
     * @brief Handle collision response for ball and wall boundaries
     * 
     * @param ball_dx Current horizontal velocity of the ball
     * @param ball_dy Current vertical velocity of the ball
     * @param ball_radius Radius of the ball
     * @param screen_width Width of the game screen
     * @param screen_height Height of the game screen
     * @param hit_side Side of the wall that was hit (0=left, 1=right, 2=top, 3=bottom)
     * @param new_dx New horizontal velocity of the ball after collision
     * @param new_dy New vertical velocity of the ball after collision
     */
    void handleWallCollision(float ball_dx, float ball_dy,
                             float ball_radius, float screen_width, float screen_height,
                             int hit_side, float& new_dx, float& new_dy) const;

private:
    // Private helper methods for calculating collision sides
    int getHitSide(float ball_x, float ball_y, float ball_radius,
                   float obj_x, float obj_y, float obj_width, float obj_height) const;
};

#endif // COLLISION_H