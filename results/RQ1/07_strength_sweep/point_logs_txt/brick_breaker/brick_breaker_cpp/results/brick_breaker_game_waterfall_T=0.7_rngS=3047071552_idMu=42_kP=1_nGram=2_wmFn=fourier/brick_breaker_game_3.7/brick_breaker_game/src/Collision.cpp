#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect_ball_paddle(const Ball& ball, const Paddle& paddle) const {
    float ball_left = ball.get_x() - ball.get_radius();
    float ball_right = ball.get_x() + ball.get_radius();
    float ball_top = ball.get_y() - ball.get_radius();
    float ball_bottom = ball.get_y() + ball.get_radius();
    
    float paddle_left = paddle.get_x();
    float paddle_right = paddle.get_x() + paddle.get_width();
    float paddle_top = paddle.get_y();
    float paddle_bottom = paddle.get_y() + paddle.get_height();
    
    return ball_right > paddle_left && 
           ball_left < paddle_right && 
           ball_bottom > paddle_top && 
           ball_top < paddle_bottom;
}

bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) const {
    if (brick.is_destroyed()) {
        return false;
    }
    
    float ball_left = ball.get_x() - ball.get_radius();
    float ball_right = ball.get_x() + ball.get_radius();
    float ball_top = ball.get_y() - ball.get_radius();
    float ball_bottom = ball.get_y() + ball.get_radius();
    
    float brick_left = brick.get_x();
    float brick_right = brick.get_x() + brick.get_width();
    float brick_top = brick.get_y();
    float brick_bottom = brick.get_y() + brick.get_height();
    
    return ball_right > brick_left && 
           ball_left < brick_right && 
           ball_bottom > brick_top && 
           ball_top < brick_bottom;
}

bool Collision::detect_ball_wall(const Ball& ball) const {
    float ball_left = ball.get_x() - ball.get_radius();
    float ball_right = ball.get_x() + ball.get_radius();
    float ball_top = ball.get_y() - ball.get_radius();
    float ball_bottom = ball.get_y() + ball.get_radius();
    
    // Assume screen dimensions: width = 800, height = 600
    return ball_left <= 0 || ball_right >= 800 || ball_top <= 0;
}