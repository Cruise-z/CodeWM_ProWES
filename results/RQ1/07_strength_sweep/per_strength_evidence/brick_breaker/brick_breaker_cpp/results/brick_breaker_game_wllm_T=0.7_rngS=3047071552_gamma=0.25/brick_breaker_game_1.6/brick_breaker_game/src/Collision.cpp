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

#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor
Collision::Collision() = default;

// Destructor
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  return isColliding(
      ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10 pixels
      paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight()
  );
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  return isColliding(
      ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10 pixels
      brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight()
  );
}

// Handle collision response between ball and paddle
std::string Collision::respond(Ball& ball, const Paddle& paddle) const {
  // Simple bounce logic - reverse vertical velocity when hitting paddle
  // Get ball's current velocity
  int velocity_x = 2;  // Placeholder - in a real implementation this would be retrieved from the ball
  int velocity_y = 2;  // Placeholder - in a real implementation this would be retrieved from the ball
  
  // Reverse vertical velocity to bounce the ball upward
  velocity_y = -velocity_y;
  
  // Update ball's velocity (in a real implementation, we'd modify the ball object directly)
  // For now, we just return a status message
  return "Ball bounced off paddle";
}

// Handle collision response between ball and brick
std::string Collision::respond(Ball& ball, Brick& brick) const {
  // Simple bounce logic - reverse vertical velocity when hitting brick
  // Get ball's current velocity
  int velocity_x = 2;  // Placeholder - in a real implementation this would be retrieved from the ball
  int velocity_y = 2;  // Placeholder - in a real implementation this would be retrieved from the ball
  
  // Reverse vertical velocity to bounce the ball upward
  velocity_y = -velocity_y;
  
  // In a real implementation, we'd also want to update the ball's position to prevent sticking
  // For now, we just return a status message
  return "Ball hit brick and bounced";
}

// Helper method for collision detection between two rectangles
bool Collision::isColliding(int x1, int y1, int w1, int h1, int x2, int y2, int w2, int h2) const {
  // Check if rectangles overlap
  return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}