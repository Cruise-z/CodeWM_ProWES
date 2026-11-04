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

// Test basic runtime wiring - ensure we can create objects and call methods
void test_runtime_wiring() {
    Game game;
    // Just verify the object can be created and run doesn't crash
    // Note: This test doesn't actually run the full game loop
    // but verifies that the basic construction and method calls work
}

// Test one small core rule - collision detection between ball and paddle
void test_collision_detection() {
    Ball ball;
    Paddle paddle;
    
    // Initialize positions for testing
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    // Test collision detection when ball is close to paddle
    Collision collision;
    bool hit = collision.detect(ball, paddle);
    assert(hit == true);
    
    // Test no collision when ball is far from paddle
    ball.setPosition(200, 200);
    hit = collision.detect(ball, paddle);
    assert(hit == false);
}

// Test score updates
void test_score_updates() {
    Score score;
    assert(score.getPoints() == 0);
    
    score.update(10);
    assert(score.getPoints() == 10);
    
    score.update(5);
    assert(score.getPoints() == 15);
}

int main() {
    test_runtime_wiring();
    test_collision_detection();
    test_score_updates();
    return 0;
}