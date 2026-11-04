#include "Collision.h"

bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) const {
    sf::FloatRect ballBounds = ball.getPosition().x, ball.getPosition().y, 
                ball.getRadius() * 2, ball.getRadius() * 2;
    sf::FloatRect paddleBounds = paddle.getBounds();
    
    return ballBounds.intersects(paddleBounds);
}

bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) const {
    sf::FloatRect ballBounds = ball.getPosition().x, ball.getPosition().y,
                ball.getRadius() * 2, ball.getRadius() * 2;
    sf::FloatRect brickBounds = brick.getBounds();
    
    return ballBounds.intersects(brickBounds);
}

bool Collision::detectBallWall(const Ball& ball) const {
    sf::Vector2f position = ball.getPosition();
    float radius = ball.getRadius();
    
    // Check if ball hits left or right walls
    if (position.x <= radius || position.x >= 800.0f - radius) {
        return true;
    }
    
    // Check if ball hits top wall
    if (position.y <= radius) {
        return true;
    }
    
    return false;
}

void Collision::handleBallPaddleCollision(Ball& ball, const Paddle& paddle) const {
    sf::Vector2f ballPosition = ball.getPosition();
    sf::Vector2f paddlePosition = paddle.getPosition();
    sf::Vector2f ballVelocity = ball.getVelocity();
    
    // Calculate the relative position of the ball to the paddle center
    float paddleCenterX = paddlePosition.x + paddle.getBounds().width / 2.0f;
    float ballCenterX = ballPosition.x + ball.getRadius();
    float relativeIntersectX = (paddleCenterX - ballCenterX) / (paddle.getBounds().width / 2.0f);
    
    // Calculate bounce angle (between -1 and 1)
    float bounceAngle = -relativeIntersectX;
    
    // Calculate new velocity
    float newSpeed = std::sqrt(ballVelocity.x * ballVelocity.x + ballVelocity.y * ballVelocity.y);
    sf::Vector2f newVelocity(-bounceAngle * newSpeed, -std::abs(ballVelocity.y));
    
    ball.setVelocity(newVelocity);
}

void Collision::handleBallBrickCollision(Ball& ball, Brick& brick) const {
    sf::Vector2f ballVelocity = ball.getVelocity();
    
    // Simple bounce - reverse Y velocity
    sf::Vector2f newVelocity(ballVelocity.x, -ballVelocity.y);
    ball.setVelocity(newVelocity);
    
    // Destroy the brick
    brick.destroy();
}