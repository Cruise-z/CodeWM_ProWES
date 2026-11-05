"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and determining appropriate responses.
"""

import pygame
from typing import Union
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def check_collision(entity1: Union[Ball, Paddle, Brick], 
                   entity2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two entities collide with each other.
    
    Args:
        entity1: First entity (Ball, Paddle, or Brick)
        entity2: Second entity (Ball, Paddle, or Brick)
        
    Returns:
        True if the entities collide, False otherwise
    """
    return entity1.rect.colliderect(entity2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.
    
    Changes the ball's vertical velocity to bounce it off the paddle.
    The horizontal velocity is adjusted based on where the ball hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Only bounce if ball is moving downward
    if ball.velocity_y > 0:
        ball.bounce("vertical")
        
        # Adjust horizontal velocity based on where ball hits paddle
        # Calculate relative hit position (-1.0 to 1.0)
        hit_pos = (ball.rect.centerx - paddle.get_center_x()) / (paddle.get_width() / 2)
        
        # Limit the angle to prevent too steep bounces
        hit_pos = max(-0.8, min(0.8, hit_pos))
        
        # Update horizontal velocity based on hit position
        ball._velocity_x = hit_pos * 5.0


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.
    
    Changes the ball's direction and marks the brick as destroyed.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Determine bounce direction based on overlap
    if abs(ball.rect.right - brick.rect.left) < 10 and ball.velocity_x > 0:
        # Ball hit brick from left
        ball.bounce("horizontal")
    elif abs(ball.rect.left - brick.rect.right) < 10 and ball.velocity_x < 0:
        # Ball hit brick from right
        ball.bounce("horizontal")
    elif abs(ball.rect.bottom - brick.rect.top) < 10 and ball.velocity_y > 0:
        # Ball hit brick from top
        ball.bounce("vertical")
    elif abs(ball.rect.top - brick.rect.bottom) < 10 and ball.velocity_y < 0:
        # Ball hit brick from bottom
        ball.bounce("vertical")
    
    # Destroy the brick
    brick.destroy()