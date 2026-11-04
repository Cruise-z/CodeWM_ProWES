#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <memory>

Game::Game()
    : ball_(std::make_unique<Ball>(100.0f, 100.0f, 5.0f, 5.0f)),
      paddle_(std::make_unique<Paddle>(100.0f, 200.0f, 100.0f, 20.0f)),
      brick_(std::make_unique<Brick>(150.0f, 150.0f, 50.0f, 20.0f)),
      collision_(std::make_unique<Collision>()),
      score_(std::make_unique<Score>()) {}

Game::~Game() = default;

int Game::run() {
    // Main game loop
    while (true) {
        // Update ball position
        ball_->move();
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->respond(*ball_, *paddle_, *brick_, false);
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            collision_->respond(*ball_, *paddle_, *brick_, true);
            brick_->destroy();
            score_->update();
        }
        
        // Simple exit condition for this test version
        // In a full implementation, this would check for game end conditions
        if (brick_->isDestroyed()) {
            break;
        }
    }
    
    return 0;
}