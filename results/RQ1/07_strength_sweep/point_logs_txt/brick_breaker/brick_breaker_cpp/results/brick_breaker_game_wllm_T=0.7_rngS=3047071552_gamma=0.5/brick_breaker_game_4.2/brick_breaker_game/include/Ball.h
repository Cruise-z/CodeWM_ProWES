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

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

#include <utility>

class Ball {
 public:
  // Default constructor
  Ball() = default;
  
  // Destructor
  ~Ball() = default;
  
  // Delete copy constructor and assignment operator
  Ball(const Ball&) = delete;
  Ball& operator=(const Ball&) = delete;

  // Move the ball based on its current velocity
  void move();

  // Get the current position of the ball
  std::pair<float, float> getPosition() const;

  // Set the position of the ball
  void setPosition(std::pair<float, float> position);

 private:
  // Current position of the ball
  std::pair<float, float> position_{0.0f, 0.0f};
  
  // Velocity of the ball (dx, dy)
  std::pair<float, float> velocity_{1.0f, 1.0f};
};

#endif  // INCLUDE_BALL_H_