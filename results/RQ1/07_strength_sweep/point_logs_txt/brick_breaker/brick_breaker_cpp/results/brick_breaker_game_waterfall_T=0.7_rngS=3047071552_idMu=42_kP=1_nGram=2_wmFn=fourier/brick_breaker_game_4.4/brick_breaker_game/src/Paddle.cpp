#include "Paddle.h"
#include <algorithm>

Paddle::Paddle(float x, float y, float w, float h)
    : position(x, y),
      velocity(0.0f, 0.0f),
      speed(300.0f),
      width(w),
      height(h) {
    shape.setSize(sf::Vector2f(width, height));
    shape.setPosition(position);
    shape.setFillColor(sf::Color::White);
}

void Paddle::moveLeft() {
    velocity.x = -speed;
}

void Paddle::moveRight() {
    velocity.x = speed;
}

void Paddle::update() {
    position += velocity * 0.016f; // Assuming 60 FPS update rate
    
    // Keep paddle within window bounds
    position.x = std::max(0.0f, std::min(position.x, 800.0f - width));
    
    shape.setPosition(position);
    velocity.x = 0.0f; // Reset horizontal velocity
}

void Paddle::draw(sf::RenderWindow& window) {
    window.draw(shape);
}

sf::Vector2f Paddle::getPosition() const {
    return position;
}

sf::Vector2f Paddle::getVelocity() const {
    return velocity;
}

sf::FloatRect Paddle::getBounds() const {
    return shape.getGlobalBounds();
}

void Paddle::setVelocity(const sf::Vector2f& newVelocity) {
    velocity = newVelocity;
}

void Paddle::setPosition(const sf::Vector2f& newPosition) {
    position = newPosition;
    shape.setPosition(position);
}

void Paddle::resetPosition() {
    position = sf::Vector2f(350.0f, 550.0f);
    velocity = sf::Vector2f(0.0f, 0.0f);
    shape.setPosition(position);
}