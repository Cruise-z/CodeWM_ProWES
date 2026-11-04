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
  // Constructor initializes the bird
  Bird();
  
  // Make the bird flap its wings (upward movement)
  void flap();
  
  // Make the bird fall due to gravity
  void fall();
  
  // Get the current y position of the bird
  float get_y_position() const;
  
  // Get the current velocity of the bird
  float get_velocity() const;

 private:
  // Current y position of the bird
  float y_position_;
  
  // Current vertical velocity of the bird
  float velocity_;
  
  // Constant for gravity effect
  static constexpr float kGravity = 0.5f;
  
  // Constant for flap force
  static constexpr float kFlapForce = -8.0f;
};

#endif  // INCLUDE_BIRD_H_