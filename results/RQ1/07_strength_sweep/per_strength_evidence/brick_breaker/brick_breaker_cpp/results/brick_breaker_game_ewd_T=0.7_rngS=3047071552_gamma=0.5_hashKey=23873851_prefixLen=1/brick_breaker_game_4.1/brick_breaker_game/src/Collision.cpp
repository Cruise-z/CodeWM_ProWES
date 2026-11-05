#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return rectangles_overlap(
        ball.get_x(), ball.get_y(), 10, 10,  // Ball is 10x10
        paddle.get_x(), paddle.get_y(), paddle.get_width(), 10  // Paddle is 10px high
    );
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return rectangles_overlap(
        ball.get_x(), ball.get_y(), 10, 10,  // Ball is 10x10
        brick.get_x(), brick.get_y(), brick.get_width(), brick.get_height()
    );
}

// Handle collision response for ball and paddle
void Collision::respond_to_paddle_collision(Ball& ball, const Paddle& paddle) const {
    // Reverse the vertical direction of the ball
    ball.set_dy(-ball.get_dy());
    
    // Optional: Add some horizontal movement based on where the ball hits the paddle
    int ball_center = ball.get_x() + 5;  // Ball center (assuming 10px width)
    int paddle_center = paddle.get_x() + (paddle.get_width() / 2);
    
    // Calculate the offset from the center of the paddle
    int offset = ball_center - paddle_center;
    
    // Adjust horizontal speed based on where the ball hits the paddle
    // This creates a more natural feel to the bounce
    ball.set_dx(offset / 5);  // Scale down the offset to prevent extreme angles
}

// Handle collision response for ball and brick
void Collision::respond_to_brick_collision(Ball& ball, const Brick& brick) const {
    // For simplicity, just reverse the vertical direction of the ball
    // In a more advanced version, you might want to consider which side of the brick was hit
    ball.set_dy(-ball.get_dy());
}

// Helper method to check if two rectangles overlap
bool Collision::rectangles_overlap(int x1, int y1, int w1, int h1, int x2, int y2, int w2, int h2) const {
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}