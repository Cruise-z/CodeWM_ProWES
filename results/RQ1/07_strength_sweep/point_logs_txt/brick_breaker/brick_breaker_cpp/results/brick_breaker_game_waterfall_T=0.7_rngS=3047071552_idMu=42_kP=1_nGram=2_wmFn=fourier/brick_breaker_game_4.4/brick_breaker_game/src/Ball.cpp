#include "Ball.h"
#include <cmath>

Ball::Ball(float x, float y, float radius) 
    : speed(200.0f) {
    shape.setRadius(radius);
    shape.setPosition(x, y);
    shape.setFillColor(sf::Color::White);
    
    // Initialize velocity with random direction
    velocity = sf::Vector2f(speed * 0.707f, -speed * 0.707f);
}

void Ball::move() {
    shape.move(velocity * 0.016f); // Assuming 60 FPS update rate
}

void Ball::update() {
    // Update logic if needed
}

void Ball::draw(sf::RenderWindow& window) {
    window.draw(shape);
}

sf::Vector2f Ball::getPosition() const {
    return shape.getPosition();
}

sf::Vector2f Ball::getVelocity() const {
    return velocity;
}

float Ball::getRadius() const {
    return shape.getRadius();
}

void Ball::setVelocity(const sf::Vector2f& newVelocity) {
    velocity = newVelocity;
}

void Ball::setPosition(const sf::Vector2f& newPosition) {
    shape.setPosition(newPosition);
}

void Ball::resetPosition() {
    shape.setPosition(400.0f, 300.0f);
    velocity = sf::Vector2f(speed * 0.707f, -speed * 0.707f);
}