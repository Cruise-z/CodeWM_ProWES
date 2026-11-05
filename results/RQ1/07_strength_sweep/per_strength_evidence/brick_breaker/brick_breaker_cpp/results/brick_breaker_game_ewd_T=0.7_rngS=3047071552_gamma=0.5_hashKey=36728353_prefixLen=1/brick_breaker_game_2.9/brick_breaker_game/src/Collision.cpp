#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    float ballLeft = ballPos.first - ball.getRadius();
    float ballRight = ballPos.first + ball.getRadius();
    float ballTop = ballPos.second - ball.getRadius();
    float ballBottom = ballPos.second + ball.getRadius();
    
    float paddleLeft = paddlePos.first;
    float paddleRight = paddlePos.first + paddle.getWidth();
    float paddleTop = paddlePos.second;
    float paddleBottom = paddlePos.second + paddle.getHeight();
    
    return detect(ballLeft, ballTop, ballRight - ballLeft, ballBottom - ballTop,
                  paddleLeft, paddleTop, paddleRight - paddleLeft, paddleBottom - paddleTop);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    float ballLeft = ballPos.first - ball.getRadius();
    float ballRight = ballPos.first + ball.getRadius();
    float ballTop = ballPos.second - ball.getRadius();
    float ballBottom = ballPos.second + ball.getRadius();
    
    float brickLeft = brickPos.first;
    float brickRight = brickPos.first + brick.getWidth();
    float brickTop = brickPos.second;
    float brickBottom = brickPos.second + brick.getHeight();
    
    return detect(ballLeft, ballTop, ballRight - ballLeft, ballBottom - ballTop,
                  brickLeft, brickTop, brickRight - brickLeft, brickBottom - brickTop);
}

bool Collision::detect(float x1, float y1, float width1, float height1,
                       float x2, float y2, float width2, float height2) const {
    return x1 < x2 + width2 &&
           x1 + width1 > x2 &&
           y1 < y2 + height2 &&
           y1 + height1 > y2;
}