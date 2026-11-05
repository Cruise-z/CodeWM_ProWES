#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball boundaries
    int ballLeft = ball.getX();
    int ballRight = ball.getX() + 5;  // Assuming ball width is 5
    int ballTop = ball.getY();
    int ballBottom = ball.getY() + 5;  // Assuming ball height is 5
    
    // Get paddle boundaries
    int paddleLeft = paddle.getX();
    int paddleRight = paddle.getX() + paddle.getWidth();
    int paddleTop = paddle.getY();
    int paddleBottom = paddle.getY() + paddle.getHeight();
    
    // Check for collision
    return ballRight > paddleLeft &&
           ballLeft < paddleRight &&
           ballBottom > paddleTop &&
           ballTop < paddleBottom;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball boundaries
    int ballLeft = ball.getX();
    int ballRight = ball.getX() + 5;  // Assuming ball width is 5
    int ballTop = ball.getY();
    int ballBottom = ball.getY() + 5;  // Assuming ball height is 5
    
    // Get brick boundaries
    int brickLeft = brick.getX();
    int brickRight = brick.getX() + brick.getWidth();
    int brickTop = brick.getY();
    int brickBottom = brick.getY() + brick.getHeight();
    
    // Check for collision
    return ballRight > brickLeft &&
           ballLeft < brickRight &&
           ballBottom > brickTop &&
           ballTop < brickBottom;
}