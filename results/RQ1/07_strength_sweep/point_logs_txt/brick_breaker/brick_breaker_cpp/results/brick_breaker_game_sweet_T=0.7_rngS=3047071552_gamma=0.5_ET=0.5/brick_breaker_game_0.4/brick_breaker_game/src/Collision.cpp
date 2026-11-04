#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <cmath>

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    // Get ball radius (assuming ball is circular)
    // For simplicity, we'll use a fixed radius
    const float ballRadius = 5.0f;
    
    // Get paddle dimensions
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closestX = std::max(paddlePos.first, std::min(ballPos.first, paddlePos.first + paddleWidth));
    float closestY = std::max(paddlePos.second, std::min(ballPos.second, paddlePos.second + paddleHeight));
    
    // Calculate distance between ball center and closest point
    float distanceX = ballPos.first - closestX;
    float distanceY = ballPos.second - closestY;
    
    // Calculate the distance squared (avoiding sqrt for performance)
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    // Get ball radius (assuming ball is circular)
    const float ballRadius = 5.0f;
    
    // Get brick dimensions
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Calculate the closest point on the brick to the ball
    float closestX = std::max(brickPos.first, std::min(ballPos.first, brickPos.first + brickWidth));
    float closestY = std::max(brickPos.second, std::min(ballPos.second, brickPos.second + brickHeight));
    
    // Calculate distance between ball center and closest point
    float distanceX = ballPos.first - closestX;
    float distanceY = ballPos.second - closestY;
    
    // Calculate the distance squared (avoiding sqrt for performance)
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
}