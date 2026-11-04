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
  // Default constructor
  Bird();

  // Make the bird flap its wings
  void flap();

  // Let the bird fall due to gravity
  void fall();

  // Get the current Y position of the bird
  float GetPosition() const;

 private:
  // Current Y position of the bird
  float position_;
  
  // Velocity of the bird (used for falling physics)
  float velocity_;
  
  // Amount the bird rises when flapping
  static constexpr float kFlapStrength = 5.0f;
  
  // Gravity constant affecting the bird's fall
  static constexpr float kGravity = 0.5f;
};

#endif  // INCLUDE_BIRD_H_