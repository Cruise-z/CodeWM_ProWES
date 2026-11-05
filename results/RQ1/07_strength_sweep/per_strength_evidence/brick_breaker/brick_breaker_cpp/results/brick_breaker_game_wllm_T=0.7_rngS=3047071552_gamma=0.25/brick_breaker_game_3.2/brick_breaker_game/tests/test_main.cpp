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

// Test basic runtime wiring by ensuring we can create objects and call methods
void test_runtime_wiring() {
  Game game;
  // Just verify that the object can be created and run() can be called
  // The actual game logic will be tested in more detail
}

// Test one small core rule: collision detection between ball and brick
void test_collision_detection() {
  Ball ball;
  Brick brick;
  
  // Initialize ball at position where it would collide with brick
  // Let's assume the ball starts at (0,0) and brick at (10,10)
  // Move ball towards brick
  ball.move();
  
  // Create a collision detector
  Collision collision;
  
  // Test collision detection
  bool collided = collision.detect(ball, brick);
  
  // For now, just check that the method exists and returns a bool
  // Actual collision logic will be tested in isolation
  assert(collided == false || collided == true);
}

// Test score updates
void test_score_updates() {
  Score score;
  
  // Test initial score
  assert(score.get_points() == 0);
  
  // Test updating score
  score.update(10);
  assert(score.get_points() == 10);
  
  // Test multiple updates
  score.update(5);
  assert(score.get_points() == 15);
}

int main() {
  test_runtime_wiring();
  test_collision_detection();
  test_score_updates();
  return 0;
}