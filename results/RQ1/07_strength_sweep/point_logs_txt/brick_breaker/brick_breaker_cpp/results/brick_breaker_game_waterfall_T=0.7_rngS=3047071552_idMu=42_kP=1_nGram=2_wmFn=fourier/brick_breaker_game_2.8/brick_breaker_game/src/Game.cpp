#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @param brick Reference to the brick object
 * @param collision Reference to the collision detector
 * @param score Reference to the score manager
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game loop logic,
 * updating game objects and handling game events.
 * 
 * @return int Exit status of the game
 */
int Game::run() {
    // Initialize game objects
    ball.setPosition(400, 300);
    ball.setSpeed(2.0f);
    ball.move(); // Move once to initialize position
    
    paddle.setPosition(50, 250);
    paddle.setSpeed(3.0f);
    
    brick.setPosition(300, 100);
    brick.reset();
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball.move();
        
        // Simple paddle movement simulation
        if (i % 20 == 0) {
            paddle.moveUp();
        } else if (i % 20 == 10) {
            paddle.moveDown();
        }
        
        // Check collision between ball and paddle
        if (collision.detect(ball, paddle)) {
            ball.reverseY();
            score.update(10);
        }
        
        // Check collision between ball and brick
        if (collision.detect(ball, brick)) {
            ball.reverseX();
            brick.destroy();
            score.update(50);
        }
        
        // Simple boundary check (for demonstration)
        if (ball.getY() <= 0 || ball.getY() >= 590) {
            ball.reverseY();
        }
        if (ball.getX() <= 0 || ball.getX() >= 790) {
            ball.reverseX();
        }
    }
    
    std::cout << "Game finished. Final score: " << score.getPoints() << std::endl;
    return 0;
}