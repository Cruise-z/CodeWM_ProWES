#include "Collision.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(float x1, float y1, float width1, float height1,
                       float x2, float y2, float width2, float height2) const {
    return (x1 < x2 + width2 &&
            x1 + width1 > x2 &&
            y1 < y2 + height2 &&
            y1 + height1 > y2);
}

bool Collision::detectBallPaddle(float ball_x, float ball_y, float ball_radius,
                                 float paddle_x, float paddle_y,
                                 float paddle_width, float paddle_height) const {
    // Calculate the closest point on the paddle to the ball
    float closest_x = ball_x;
    float closest_y = ball_y;
    
    if (ball_x < paddle_x) {
        closest_x = paddle_x;
    } else if (ball_x > paddle_x + paddle_width) {
        closest_x = paddle_x + paddle_width;
    }
    
    if (ball_y < paddle_y) {
        closest_y = paddle_y;
    } else if (ball_y > paddle_y + paddle_height) {
        closest_y = paddle_y + paddle_height;
    }
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= ball_radius * ball_radius;
}

bool Collision::detectBallBrick(float ball_x, float ball_y, float ball_radius,
                                float brick_x, float brick_y,
                                float brick_width, float brick_height) const {
    // Calculate the closest point on the brick to the ball
    float closest_x = ball_x;
    float closest_y = ball_y;
    
    if (ball_x < brick_x) {
        closest_x = brick_x;
    } else if (ball_x > brick_x + brick_width) {
        closest_x = brick_x + brick_width;
    }
    
    if (ball_y < brick_y) {
        closest_y = brick_y;
    } else if (ball_y > brick_y + brick_height) {
        closest_y = brick_y + brick_height;
    }
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= ball_radius * ball_radius;
}

bool Collision::detectWallCollision(float ball_x, float ball_y, float ball_radius,
                                    float screen_width, float screen_height) const {
    // Check if ball hits any wall boundary
    return (ball_x - ball_radius <= 0 ||   // Left wall
            ball_x + ball_radius >= screen_width ||  // Right wall
            ball_y - ball_radius <= 0 ||   // Top wall
            ball_y + ball_radius >= screen_height);  // Bottom wall
}

void Collision::handleBallPaddleCollision(float ball_dx, float ball_dy,
                                          float paddle_x, float paddle_y,
                                          float paddle_width, float paddle_height,
                                          float ball_radius, int hit_side,
                                          float& new_dx, float& new_dy) const {
    // Simplified collision response for paddle
    switch (hit_side) {
        case 0: // Left side
        case 1: // Right side
            new_dx = -ball_dx;
            break;
        case 2: // Top side
        case 3: // Bottom side
            new_dy = -ball_dy;
            break;
        default:
            new_dx = -ball_dx;
            new_dy = -ball_dy;
            break;
    }
}

void Collision::handleBallBrickCollision(float ball_dx, float ball_dy,
                                         float brick_x, float brick_y,
                                         float brick_width, float brick_height,
                                         float ball_radius, int hit_side,
                                         float& new_dx, float& new_dy) const {
    // Simplified collision response for brick
    switch (hit_side) {
        case 0: // Left side
        case 1: // Right side
            new_dx = -ball_dx;
            break;
        case 2: // Top side
        case 3: // Bottom side
            new_dy = -ball_dy;
            break;
        default:
            new_dx = -ball_dx;
            new_dy = -ball_dy;
            break;
    }
}

void Collision::handleWallCollision(float ball_dx, float ball_dy,
                                    float ball_radius, float screen_width, float screen_height,
                                    int hit_side, float& new_dx, float& new_dy) const {
    // Simplified collision response for walls
    switch (hit_side) {
        case 0: // Left wall
        case 1: // Right wall
            new_dx = -ball_dx;
            break;
        case 2: // Top wall
        case 3: // Bottom wall
            new_dy = -ball_dy;
            break;
        default:
            new_dx = -ball_dx;
            new_dy = -ball_dy;
            break;
    }
}

int Collision::getHitSide(float ball_x, float ball_y, float ball_radius,
                          float obj_x, float obj_y, float obj_width, float obj_height) const {
    // Calculate the center of the ball and the object
    float ball_center_x = ball_x;
    float ball_center_y = ball_y;
    float obj_center_x = obj_x + obj_width / 2.0f;
    float obj_center_y = obj_y + obj_height / 2.0f;
    
    // Calculate the distance between centers
    float dx = ball_center_x - obj_center_x;
    float dy = ball_center_y - obj_center_y;
    
    // Calculate the half-width and half-height
    float half_width = obj_width / 2.0f;
    float half_height = obj_height / 2.0f;
    
    // Calculate the normalized distances
    float norm_dx = std::abs(dx) / half_width;
    float norm_dy = std::abs(dy) / half_height;
    
    // Determine the hit side based on the normalized distances
    if (norm_dx > norm_dy) {
        // Hit left or right side
        return (dx > 0) ? 1 : 0; // Right or Left
    } else {
        // Hit top or bottom side
        return (dy > 0) ? 3 : 2; // Bottom or Top
    }
}