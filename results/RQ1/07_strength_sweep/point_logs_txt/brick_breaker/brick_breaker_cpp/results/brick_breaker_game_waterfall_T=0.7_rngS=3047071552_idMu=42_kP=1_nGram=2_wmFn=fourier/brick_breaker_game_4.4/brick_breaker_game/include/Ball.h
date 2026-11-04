#ifndef BALL_H
#define BALL_H

#include <SFML/Graphics.hpp>

class Ball {
private:
    sf::CircleShape shape;
    sf::Vector2f velocity;
    float speed;

public:
    Ball(float x = 400.0f, float y = 300.0f, float radius = 10.0f);
    ~Ball() = default;
    
    void move();
    void update();
    void draw(sf::RenderWindow& window);
    
    sf::Vector2f getPosition() const;
    sf::Vector2f getVelocity() const;
    float getRadius() const;
    
    void setVelocity(const sf::Vector2f& newVelocity);
    void setPosition(const sf::Vector2f& newPosition);
    void resetPosition();
};

#endif // BALL_H