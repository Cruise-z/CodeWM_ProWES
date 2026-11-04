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
    // Game loop would go here in a full implementation
    // For now, we just ensure the objects are properly initialized
    // and can be used together
    
    // Example usage of the components
    ball.move();
    paddle.move(1); // Move right
    collision.detect(ball, paddle);
    
    // Simulate a collision with brick
    if (collision.detect(ball, brick)) {
        brick.destroy();
        score.update(10);
    }
}