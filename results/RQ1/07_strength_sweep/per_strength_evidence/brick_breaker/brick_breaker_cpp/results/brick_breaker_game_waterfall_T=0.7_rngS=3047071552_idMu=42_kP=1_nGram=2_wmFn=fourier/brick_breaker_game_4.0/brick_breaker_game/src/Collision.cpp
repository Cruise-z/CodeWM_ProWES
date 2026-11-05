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
    
    // Check if ball hits left or right wall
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
    
    // Calculate the relative position of the ball to the paddle
    float relativeIntersectX = (paddlePosition.x + paddle.getBounds().width / 2) - ballPosition.x;
    
    // Normalize the relative intersect (between -1 and 1)
    float normalizedRelativeIntersectX = relativeIntersectX / (paddle.getBounds().width / 2);
    
    // Calculate bounce angle (from -60 to 60 degrees)
    float bounceAngle = normalizedRelativeIntersectX * 60.0f * 3.14159f / 180.0f;
    
    // Calculate new velocity
    float speed = sqrt(ballVelocity.x * ballVelocity.x + ballVelocity.y * ballVelocity.y);
    float newVelocityX = speed * sin(bounceAngle);
    float newVelocityY = -speed * cos(bounceAngle);
    
    ball.setVelocity(sf::Vector2f(newVelocityX, newVelocityY));
}

void Collision::handleBallBrickCollision(Ball& ball, Brick& brick) const {
    sf::Vector2f ballPosition = ball.getPosition();
    sf::Vector2f ballVelocity = ball.getVelocity();
    sf::FloatRect brickBounds = brick.getBounds();
    
    // Determine which side of the brick was hit
    float overlapLeft = brickBounds.right - ballPosition.x;
    float overlapRight = ballPosition.x - brickBounds.left;
    float overlapTop = brickBounds.bottom - ballPosition.y;
    float overlapBottom = ballPosition.y - brickBounds.top;
    
    // Find the smallest overlap
    float minOverlap = std::min({overlapLeft, overlapRight, overlapTop, overlapBottom});
    
    if (minOverlap == overlapLeft || minOverlap == overlapRight) {
        // Horizontal collision - reverse x velocity
        ball.setVelocity(sf::Vector2f(-ballVelocity.x, ballVelocity.y));
    } else {
        // Vertical collision - reverse y velocity
        ball.setVelocity(sf::Vector2f(ballVelocity.x, -ballVelocity.y));
    }
    
    // Destroy the brick
    brick.destroy();
}