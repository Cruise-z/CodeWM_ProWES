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

#include "Ball.h"

Ball::Ball(int x, int y, int dx, int dy, int radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

void Ball::move() {
  x_ += dx_;
  y_ += dy_;
}

int Ball::get_x() const { return x_; }

int Ball::get_y() const { return y_; }

int Ball::get_dx() const { return dx_; }

int Ball::get_dy() const { return dy_; }

int Ball::get_radius() const { return radius_; }

void Ball::set_x(int x) { x_ = x; }

void Ball::set_y(int y) { y_ = y; }

void Ball::set_dx(int dx) { dx_ = dx; }

void Ball::set_dy(int dy) { dy_ = dy; }

void Ball::set_radius(int radius) { radius_ = radius; }