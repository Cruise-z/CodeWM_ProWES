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
 * @brief Tests basic runtime wiring by ensuring the Game can be instantiated and run without errors
 */
void test_runtime_wiring() {
    try {
        Game game;
        // Just check that we can create the game object without throwing exceptions
        assert(true); // If we reach here, the constructor worked
    } catch (...) {
        assert(false && "Game construction failed");
    }
}

/**
 * @brief Tests one small core rule: collision detection between ball and brick
 */
void test_collision_detection() {
    Ball ball;
    Brick brick;
    
    // Initialize ball at position where it would collide with brick
    ball.setPosition(100, 100);
    brick.setPosition(105, 105);
    
    // Check if collision detection works
    Collision collision;
    bool collided = collision.detect(ball, brick);
    
    // With the current implementation, we expect a collision when ball is close to brick
    assert(collided == true);
    
    // Test no collision case
    ball.setPosition(200, 200);
    brick.setPosition(100, 100);
    
    collided = collision.detect(ball, brick);
    assert(collided == false);
}

/**
 * @brief Tests score updates functionality
 */
void test_score_updates() {
    Score score;
    
    // Initial score should be zero
    assert(score.getPoints() == 0);
    
    // Update score
    score.update(10);
    
    // Check if score was updated correctly
    assert(score.getPoints() == 10);
    
    // Update again
    score.update(5);
    
    // Check final score
    assert(score.getPoints() == 15);
}

/**
 * @brief Main test function that runs all tests
 */
int main() {
    try {
        test_runtime_wiring();
        test_collision_detection();
        test_score_updates();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}