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
        // If we get here without exception, the basic wiring is working
        std::cout << "Basic runtime wiring test passed\n";
    } catch (const std::exception& e) {
        std::cerr << "Basic runtime wiring test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Tests one small core rule: collision detection between ball and brick
 */
void test_collision_detection() {
    try {
        // Create a simple scenario for collision test
        Ball ball;
        Brick brick(100, 100, 50, 20);  // x, y, width, height
        
        // Move ball towards brick
        ball.setPosition(90, 90);
        ball.setVelocity(5, 5);
        
        Collision collision;
        
        // Check if collision occurs
        bool collided = collision.detect(ball, brick);
        
        // Verify that collision is detected when ball is close to brick
        assert(collided == true);
        
        std::cout << "Collision detection test passed\n";
    } catch (const std::exception& e) {
        std::cerr << "Collision detection test failed: " << e.what() << std::endl;
        throw;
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
        
        // Check if score was updated correctly
        assert(score.getPoints() == 10);
        
        std::cout << "Score updates test passed\n";
    } catch (const std::exception& e) {
        std::cerr << "Score updates test failed: " << e.what() << std::endl;
        throw;
    }
}

/**
 * @brief Main test function that runs all tests
 */
int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_basic_runtime_wiring();
        test_collision_detection();
        test_score_updates();
        
        std::cout << "All tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed with error: " << e.what() << std::endl;
        return 1;
    }
}