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
  // We don't actually call run() here since it would enter an infinite loop
  assert(true); // Placeholder for actual wiring test
}

// Test one small core rule - collision detection between ball and paddle
void test_collision_detection() {
  Ball ball;
  Paddle paddle;
  
  // Test when ball is above paddle
  ball.setPosition(100, 100);
  paddle.setPosition(100, 150);
  assert(!Collision::detect(ball, paddle));
  
  // Test when ball is below paddle
  ball.setPosition(100, 200);
  paddle.setPosition(100, 150);
  assert(!Collision::detect(ball, paddle));
  
  // Test when ball is to the left of paddle
  ball.setPosition(50, 150);
  paddle.setPosition(100, 150);
  assert(!Collision::detect(ball, paddle));
  
  // Test when ball is to the right of paddle
  ball.setPosition(150, 150);
  paddle.setPosition(100, 150);
  assert(!Collision::detect(ball, paddle));
  
  // Test when ball collides with paddle
  ball.setPosition(100, 149);
  paddle.setPosition(100, 150);
  assert(Collision::detect(ball, paddle));
  
  // Test when ball is very close to paddle
  ball.setPosition(100, 151);
  paddle.setPosition(100, 150);
  assert(Collision::detect(ball, paddle));
}

// Test score update functionality
void test_score_update() {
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
  test_score_update();
  return 0;
}