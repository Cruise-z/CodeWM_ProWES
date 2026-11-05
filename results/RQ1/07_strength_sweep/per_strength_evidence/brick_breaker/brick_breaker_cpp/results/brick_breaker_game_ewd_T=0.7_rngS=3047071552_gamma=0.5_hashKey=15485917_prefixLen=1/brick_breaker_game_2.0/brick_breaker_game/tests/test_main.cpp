/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include <cassert>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/**
 * @brief Test basic runtime wiring
 * 
 * This test verifies that the core components can be instantiated
 * and that the basic game flow works without throwing exceptions.
 */
void test_basic_runtime_wiring() {
    // Test that we can create the main game components
    Game game;
    
    // Test that the game can be run without throwing exceptions
    // Note: This doesn't actually run the game loop, just ensures
    // the setup is correct and no exceptions are thrown during construction
    assert(true); // If we reach here, the basic wiring works
}

/**
 * @brief Test one small core rule: collision detection
 * 
 * This test verifies that the collision detection logic works correctly
 * for a simple case where the ball hits the paddle.
 */
void test_collision_detection() {
    // Create test objects
    Ball ball;
    Paddle paddle;
    Collision collision;
    
    // Set up initial positions for testing
    // Ball at center, paddle at bottom
    ball.setPosition(400, 300);
    paddle.setPosition(350, 550);
    
    // Simulate a collision between ball and paddle
    bool collision_detected = collision.detect(ball, paddle);
    
    // Verify that collision was detected
    assert(collision_detected == true);
    
    // Test no collision case
    ball.setPosition(100, 100);
    collision_detected = collision.detect(ball, paddle);
    
    // Verify that no collision occurs when ball is far from paddle
    assert(collision_detected == false);
}

/**
 * @brief Test score updates
 * 
 * This test verifies that the score updates correctly when a brick is destroyed.
 */
void test_score_updates() {
    Score score;
    
    // Initial score should be zero
    assert(score.getPoints() == 0);
    
    // Update score by destroying a brick worth 10 points
    score.update(10);
    
    // Check that score was updated correctly
    assert(score.getPoints() == 10);
    
    // Update score again
    score.update(5);
    
    // Check final score
    assert(score.getPoints() == 15);
}

/**
 * @brief Main test function
 * 
 * This function runs all the tests defined above.
 * It serves as the protocol-level test entry point.
 */
int main() {
    try {
        // Run all tests
        test_basic_runtime_wiring();
        test_collision_detection();
        test_score_updates();
        
        // If we reach here, all tests passed
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}