#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Construct a new Collision object
 * 
 * Default constructor for the Collision class.
 */
Collision::Collision() {}

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    // Simple axis-aligned bounding box collision detection
    // Ball position (x, y) with radius r (assuming radius is 5 for simplicity)
    // Paddle position (x, y) with width and height
    
    int ballX = ballPos.first;
    int ballY = ballPos.second;
    int paddleX = paddlePos.first;
    int paddleY = paddlePos.second;
    
    // Assuming ball radius is 5 and paddle dimensions are 100x20
    int ballRadius = 5;
    int paddleWidth = 100;
    int paddleHeight = 20;
    
    // Check if ball's x coordinate is within paddle's x range
    bool xCollision = (ballX + ballRadius >= paddleX) && (ballX - ballRadius <= paddleX + paddleWidth);
    
    // Check if ball's y coordinate is within paddle's y range
    bool yCollision = (ballY + ballRadius >= paddleY) && (ballY - ballRadius <= paddleY + paddleHeight);
    
    return xCollision && yCollision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    // Simple axis-aligned bounding box collision detection
    // Ball position (x, y) with radius r (assuming radius is 5 for simplicity)
    // Brick position (x, y) with width and height
    
    int ballX = ballPos.first;
    int ballY = ballPos.second;
    int brickX = brickPos.first;
    int brickY = brickPos.second;
    
    // Assuming ball radius is 5 and brick dimensions are 80x20
    int ballRadius = 5;
    int brickWidth = 80;
    int brickHeight = 20;
    
    // Check if ball's x coordinate is within brick's x range
    bool xCollision = (ballX + ballRadius >= brickX) && (ballX - ballRadius <= brickX + brickWidth);
    
    // Check if ball's y coordinate is within brick's y range
    bool yCollision = (ballY + ballRadius >= brickY) && (ballY - ballRadius <= brickY + brickHeight);
    
    return xCollision && yCollision;
}