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
 private:
  int points_;  // Current score points

 public:
  // Default constructor initializes score to 0
  Score();

  // Destructor
  ~Score() = default;

  // Delete copy constructor and assignment operator to prevent copying
  Score(const Score&) = delete;
  Score& operator=(const Score&) = delete;

  // Get current points
  int getPoints() const;

  // Update score by adding points
  void update(int points);
};

#endif  // INCLUDE_SCORE_H_