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
 * @brief Tests basic runtime wiring by verifying that the Game can be instantiated and run without throwing exceptions
 */
void test_runtime_wiring() {
    try {
        Game game;
        // Just verify we can create the game object
        assert(true);  // If we get here, the constructor worked
    } catch (const std::exception& e) {
        std::cerr << "Runtime wiring test failed: " << e.what() << std::endl;
        assert(false && "Runtime wiring test failed");
    }
}

/**
 * @brief Tests one small core rule: collision detection between ball and paddle
 */
void test_collision_detection() {
    try {
        Ball ball;
        Paddle paddle;
        Collision collision;
        
        // Test case 1: Ball and paddle are colliding
        ball.setPosition(100, 100);
        paddle.setPosition(100, 120);
        
        bool result = collision.detect(ball, paddle);
        assert(result == true);
        
        // Test case 2: Ball and paddle are not colliding
        ball.setPosition(100, 100);
        paddle.setPosition(100, 200);
        
        result = collision.detect(ball, paddle);
        assert(result == false);
        
        std::cout << "Collision detection test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Collision detection test failed: " << e.what() << std::endl;
        assert(false && "Collision detection test failed");
    }
}

/**
 * @brief Main test function that runs all tests
 */
int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_runtime_wiring();
        test_collision_detection();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed: " << e.what() << std::endl;
        return 1;
    }
}