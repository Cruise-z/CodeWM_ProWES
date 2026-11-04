#include "Pipe.h"

Pipe::Pipe(double x_pos, double y_pos) 
    : x(x_pos), y(y_pos), width(50.0), gap(150.0), passed(false) {}

void Pipe::move() {
    x -= SPEED;
}

double Pipe::getX() const {
    return x;
}

double Pipe::getY() const {
    return y;
}

double Pipe::getWidth() const {
    return width;
}

double Pipe::getGap() const {
    return gap;
}

bool Pipe::isOffScreen() const {
    return x + width < 0;
}

bool Pipe::hasPassed() const {
    return passed;
}

void Pipe::setPassed(bool new_passed) {
    passed = new_passed;
}

bool Pipe::collidesWith(const Pipe& other) const {
    // Simple rectangle collision detection
    return (x < other.x + other.width &&
            x + width > other.x &&
            (y < other.y + other.gap || 
             y + gap > other.y));
}