#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Constructor implementation
Game::Game(Ball& b, Paddle& p, Brick& br, Collision& c, Score& s)
    : ball(b), paddle(p), brick(br), collision(c), score(s) {}

// Destructor implementation
Game::~Game() = default;

// Game run method implementation
void Game::run() {
    // Game loop - for demonstration purposes, we'll just perform a few operations
    // In a real implementation, this would contain the main game loop with timing,
    // input handling, rendering, etc.
    
    // Move the ball
    ball.move();
    
    // Move the paddle (for demonstration, we'll just move it right)
    paddle.moveRight();
    
    // Check collision between ball and paddle
    if (collision.detect(ball, paddle)) {
        // Handle collision - for simplicity, we'll just reverse the ball's Y direction
        // In a real implementation, this might involve more complex physics
    }
    
    // Check collision between ball and brick
    if (collision.detect(ball, brick)) {
        // Destroy the brick when hit
        brick.destroy();
        
        // Update score
        score.update(10);
    }
}