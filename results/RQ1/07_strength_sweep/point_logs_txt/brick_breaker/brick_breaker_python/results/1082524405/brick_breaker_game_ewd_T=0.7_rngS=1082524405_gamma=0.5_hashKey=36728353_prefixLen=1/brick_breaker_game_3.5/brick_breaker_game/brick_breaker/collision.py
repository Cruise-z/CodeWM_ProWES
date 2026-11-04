"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def detect_collision(obj1: Union[Ball, Paddle, Brick], 
                     obj2: Union[Ball, Paddle, Brick]) -> bool:
    """Detect if two game objects are colliding.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        bool: True if the objects are colliding, False otherwise
    """
    rect1 = obj1.get_rect()
    rect2 = obj2.get_rect()
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    if detect_collision(ball, paddle):
        # Bounce the ball vertically when hitting the paddle
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        bool: True if the brick was destroyed, False otherwise
    """
    if detect_collision(ball, brick) and not brick.destroyed:
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball (assume collision from top/bottom for simplicity)
        ball.bounce('vertical')
        
        return True
    return False


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """Handle collisions with screen walls.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce('vertical')