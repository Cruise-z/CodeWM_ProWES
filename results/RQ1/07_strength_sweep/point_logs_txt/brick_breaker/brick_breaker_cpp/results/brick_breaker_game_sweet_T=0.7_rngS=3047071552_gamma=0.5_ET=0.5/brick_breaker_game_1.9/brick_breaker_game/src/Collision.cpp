#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    // Get ball radius (half of diameter, assuming diameter is 20)
    const int BALL_RADIUS = 10;
    
    // Get paddle dimensions
    const int PADDLE_WIDTH = paddle.getWidth();
    const int PADDLE_HEIGHT = paddle.getHeight();
    
    // Calculate ball's bounding box
    int ballLeft = ballPos.first - BALL_RADIUS;
    int ballRight = ballPos.first + BALL_RADIUS;
    int ballTop = ballPos.second - BALL_RADIUS;
    int ballBottom = ballPos.second + BALL_RADIUS;
    
    // Calculate paddle's bounding box
    int paddleLeft = paddlePos.first;
    int paddleRight = paddlePos.first + PADDLE_WIDTH;
    int paddleTop = paddlePos.second;
    int paddleBottom = paddlePos.second + PADDLE_HEIGHT;
    
    // Check for collision
    if (ballRight > paddleLeft && 
        ballLeft < paddleRight && 
        ballBottom > paddleTop && 
        ballTop < paddleBottom) {
        return true;
    }
    
    return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    // Get ball radius (half of diameter, assuming diameter is 20)
    const int BALL_RADIUS = 10;
    
    // Get brick dimensions
    const int BRICK_WIDTH = brick.getWidth();
    const int BRICK_HEIGHT = brick.getHeight();
    
    // Calculate ball's bounding box
    int ballLeft = ballPos.first - BALL_RADIUS;
    int ballRight = ballPos.first + BALL_RADIUS;
    int ballTop = ballPos.second - BALL_RADIUS;
    int ballBottom = ballPos.second + BALL_RADIUS;
    
    // Calculate brick's bounding box
    int brickLeft = brickPos.first;
    int brickRight = brickPos.first + BRICK_WIDTH;
    int brickTop = brickPos.second;
    int brickBottom = brickPos.second + BRICK_HEIGHT;
    
    // Check for collision
    if (ballRight > brickLeft && 
        ballLeft < brickRight && 
        ballBottom > brickTop && 
        ballTop < brickBottom) {
        return true;
    }
    
    return false;
}