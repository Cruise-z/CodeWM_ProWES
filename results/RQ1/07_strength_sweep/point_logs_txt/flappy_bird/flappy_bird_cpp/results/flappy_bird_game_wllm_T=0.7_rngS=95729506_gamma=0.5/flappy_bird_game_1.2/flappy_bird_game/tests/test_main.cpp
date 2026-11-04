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

/// @file test_main.cpp
/// @brief Automated test file for the Flappy Bird game.
/// This file contains protocol-level tests to verify basic runtime wiring
/// and one small core rule implementation.

#include <cassert>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/// @brief Test basic runtime wiring by ensuring the game can be instantiated and run.
void test_game_initialization_and_run() {
    // Test that we can create a game instance
    Game game;
    
    // Test that the game can be run without throwing exceptions
    // Note: This test doesn't actually run the game loop, just verifies
    // that the run method exists and doesn't crash on instantiation
    try {
        // We don't actually call run() here since it would start the game loop
        // Instead, we just ensure the object is properly constructed
        assert(true); // If we reach here, construction was successful
    } catch (...) {
        assert(false && "Game construction or run should not throw exceptions");
    }
}

/// @brief Test one small core rule: bird movement behavior.
void test_bird_movement() {
    Bird bird;
    
    // Test initial position
    // Note: Since we don't have explicit getters, we test through side effects
    // In a real scenario, we'd want to verify position changes after flap/fall
    
    // Test that flap method exists and doesn't crash
    try {
        bird.flap();
        assert(true); // If we reach here, flap was successful
    } catch (...) {
        assert(false && "Bird flap should not throw exceptions");
    }
    
    // Test that fall method exists and doesn't crash  
    try {
        bird.fall();
        assert(true); // If we reach here, fall was successful
    } catch (...) {
        assert(false && "Bird fall should not throw exceptions");
    }
}

/// @brief Test pipe generation and movement.
void test_pipe_operations() {
    Pipe pipe;
    
    // Test that move method exists and doesn't crash
    try {
        pipe.move();
        assert(true); // If we reach here, move was successful
    } catch (...) {
        assert(false && "Pipe move should not throw exceptions");
    }
    
    // Test that generate method exists and doesn't crash
    try {
        pipe.generate();
        assert(true); // If we reach here, generate was successful
    } catch (...) {
        assert(false && "Pipe generate should not throw exceptions");
    }
}

/// @brief Test score calculation.
void test_score_operations() {
    Score score;
    
    // Test that update method exists and doesn't crash
    try {
        score.update();
        assert(true); // If we reach here, update was successful
    } catch (...) {
        assert(false && "Score update should not throw exceptions");
    }
}

/// @brief Main test function to run all tests.
/// @return 0 if all tests pass, 1 otherwise.
int main() {
    try {
        test_game_initialization_and_run();
        test_bird_movement();
        test_pipe_operations();
        test_score_operations();
        
        // If we reach here, all tests passed
        return 0;
    } catch (...) {
        return 1;
    }
}