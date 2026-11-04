"""
Collision detection module for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses based on the type of collision.
"""

import pygame
from typing import Tuple, Union
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def detect_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Detect if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.
    
    Changes the ball's vertical direction when it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Determine which side of the paddle was hit
    # Simple approach: just reverse vertical direction
    ball.bounce('vertical')


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.
    
    Destroys the brick and reverses the ball's direction.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Reverse the ball's direction
    # For simplicity, we'll reverse both directions
    ball.bounce('horizontal')
    ball.bounce('vertical')


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.
    
    Changes the ball's direction when it hits the edges of the screen.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Check for left/right wall collision
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce('horizontal')
    
    # Check for top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision - game over condition
    # This would typically end the game in the main loop
    if ball.y + ball.radius >= screen_height:
        # In a real implementation, this might trigger a game over event
        pass