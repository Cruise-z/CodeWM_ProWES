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

// Run method implementation
void Game::run() {
    // Game loop would go here
    // For now, we'll just simulate a simple interaction
    ball.move();
    paddle.move(10);
    
    // Check for collisions
    if (collision.detect(ball, paddle)) {
        // Handle paddle collision
    }
    
    if (collision.detect(ball, brick)) {
        brick.destroy();
        score.update(10);
    }
}