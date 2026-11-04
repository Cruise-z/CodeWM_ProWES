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

#ifndef INCLUDE_BIRD_H_
#define INCLUDE_BIRD_H_

class Bird {
 public:
  // Constructor initializes bird properties
  Bird();

  // Make the bird flap its wings (apply upward force)
  void flap();

  // Apply gravity to make the bird fall
  void fall();

 private:
  // Bird's vertical position
  double position_;
  
  // Bird's vertical velocity
  double velocity_;
  
  // Gravity constant affecting the bird's fall
  static constexpr double kGravity = 0.5;
  
  // Upward force applied when flapping
  static constexpr double kFlapForce = -8.0;
};

#endif  // INCLUDE_BIRD_H_