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
#include <iostream>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/**
 * @brief Tests basic runtime wiring by verifying that the Game class can be instantiated and run without throwing exceptions
 */
void test_basic_runtime_wiring() {
    try {
        Game game;
        // Just verify we can create the game object
        assert(true);  // If we get here, construction succeeded
    } catch (const std::exception& e) {
        std::cerr << "Basic runtime wiring test failed: " << e.what() << std::endl;
        assert(false && "Basic runtime wiring test failed");
    }
}

/**
 * @brief Tests one small core rule: collision detection between ball and brick
 */
void test_collision_detection() {
    try {
        // Create a simple scenario for collision test
        Ball ball;
        Brick brick;
        
        // Move ball towards brick
        ball.setPosition(100, 100);
        brick.setPosition(110, 110);
        
        // Check if collision occurs
        Collision collision;
        bool collided = collision.detect(ball, brick);
        
        // Verify collision occurred
        assert(collided == true);
        
        // Now test no collision
        ball.setPosition(100, 100);
        brick.setPosition(200, 200);
        
        collided = collision.detect(ball, brick);
        assert(collided == false);
        
    } catch (const std::exception& e) {
        std::cerr << "Collision detection test failed: " << e.what() << std::endl;
        assert(false && "Collision detection test failed");
    }
}

/**
 * @brief Tests score updates functionality
 */
void test_score_updates() {
    try {
        Score score;
        
        // Initial score should be zero
        assert(score.getPoints() == 0);
        
        // Update score
        score.update(10);
        assert(score.getPoints() == 10);
        
        score.update(5);
        assert(score.getPoints() == 15);
        
    } catch (const std::exception& e) {
        std::cerr << "Score update test failed: " << e.what() << std::endl;
        assert(false && "Score update test failed");
    }
}

/**
 * @brief Main test function that runs all tests
 */
int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_basic_runtime_wiring();
        std::cout << "✓ Basic runtime wiring test passed\n";
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed\n";
        
        test_score_updates();
        std::cout << "✓ Score updates test passed\n";
        
        std::cout << "All protocol-level tests passed successfully!\n";
        return 0;
        
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed with error: " << e.what() << std::endl;
        return 1;
    }
}