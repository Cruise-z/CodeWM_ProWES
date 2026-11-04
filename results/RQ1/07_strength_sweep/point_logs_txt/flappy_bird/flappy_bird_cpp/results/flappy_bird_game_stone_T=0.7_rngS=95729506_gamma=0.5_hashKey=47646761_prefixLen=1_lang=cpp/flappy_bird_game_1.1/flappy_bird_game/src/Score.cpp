#include "Score.h"

Score::Score() : value_(0) {}

void Score::update() {
    value_ += 1;
}

int Score::get_value() const {
    return value_;
}