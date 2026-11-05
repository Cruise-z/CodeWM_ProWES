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

#ifndef INCLUDE_SCORE_H_
#define INCLUDE_SCORE_H_

class Score {
 public:
  // Default constructor
  Score() = default;
  
  // Destructor
  ~Score() = default;
  
  // Delete copy constructor and assignment operator
  Score(const Score&) = delete;
  Score& operator=(const Score&) = delete;

  // Update the score by adding points
  void update(int points);

  // Get the current score
  int getPoints() const;

 private:
  // Current score
  int points_{0};
};

#endif  // INCLUDE_SCORE_H_