#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's x range
    bool x_collision = (ball.get_x() >= paddle.get_x() && 
                        ball.get_x() <= paddle.get_x() + paddle.get_width());
    
    // Check if ball's y coordinate is within paddle's y range
    bool y_collision = (ball.get_y() >= paddle.get_y() && 
                        ball.get_y() <= paddle.get_y() + paddle.get_height());
    
    // Return true if both x and y collisions occur
    return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x coordinate is within brick's x range
    bool x_collision = (ball.get_x() >= brick.get_x() && 
                        ball.get_x() <= brick.get_x() + brick.get_width());
    
    // Check if ball's y coordinate is within brick's y range
    bool y_collision = (ball.get_y() >= brick.get_y() && 
                        ball.get_y() <= brick.get_y() + brick.get_height());
    
    // Return true if both x and y collisions occur
    return x_collision && y_collision;
}