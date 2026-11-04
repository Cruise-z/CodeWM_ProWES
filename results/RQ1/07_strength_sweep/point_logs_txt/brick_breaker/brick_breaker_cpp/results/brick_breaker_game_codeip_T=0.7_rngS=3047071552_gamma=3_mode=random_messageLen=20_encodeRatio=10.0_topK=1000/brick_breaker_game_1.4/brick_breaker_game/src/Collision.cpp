#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <cmath>

bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    // Get ball radius
    float ballRadius = ball.getRadius();
    
    // Get paddle dimensions
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle's horizontal bounds
    bool horizontallyWithinBounds = 
        (ballPos.first + ballRadius >= paddlePos.first && 
         ballPos.first - ballRadius <= paddlePos.first + paddleWidth);
    
    // Check if ball's center is within paddle's vertical bounds
    bool verticallyWithinBounds = 
        (ballPos.second + ballRadius >= paddlePos.second && 
         ballPos.second - ballRadius <= paddlePos.second + paddleHeight);
    
    // Collision occurs if both conditions are met
    return horizontallyWithinBounds && verticallyWithinBounds;
}

bool Collision::detect(const Ball& ball, const Brick& brick) {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    // Get ball radius
    float ballRadius = ball.getRadius();
    
    // Get brick dimensions
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick's horizontal bounds
    bool horizontallyWithinBounds = 
        (ballPos.first + ballRadius >= brickPos.first && 
         ballPos.first - ballRadius <= brickPos.first + brickWidth);
    
    // Check if ball's center is within brick's vertical bounds
    bool verticallyWithinBounds = 
        (ballPos.second + ballRadius >= brickPos.second && 
         ballPos.second - ballRadius <= brickPos.second + brickHeight);
    
    // Collision occurs if both conditions are met
    return horizontallyWithinBounds && verticallyWithinBounds;
}