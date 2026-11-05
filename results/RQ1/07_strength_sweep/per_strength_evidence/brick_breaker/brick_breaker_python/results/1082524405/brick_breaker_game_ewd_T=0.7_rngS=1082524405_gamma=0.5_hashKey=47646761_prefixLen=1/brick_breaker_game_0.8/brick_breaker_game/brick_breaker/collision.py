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
        # Calculate hit position relative to paddle center (-1 to 1)
        hit_pos = (ball.rect.centerx - paddle.get_center_x()) / (paddle.get_width() / 2)
        
        # Limit the angle to prevent extreme angles
        hit_pos = max(-0.8, min(0.8, hit_pos))
        
        # Update horizontal velocity based on hit position
        ball._velocity_x = hit_pos * 5.0


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.
    
    Changes the ball's direction and destroys the brick.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    if not brick.is_active:
        return
        
    # Determine which side was hit
    # Get the overlap on each axis
    overlap_x = min(ball.rect.right - brick.rect.left, brick.rect.right - ball.rect.left)
    overlap_y = min(ball.rect.bottom - brick.rect.top, brick.rect.bottom - ball.rect.top)
    
    # Decide which axis has the smallest overlap
    if overlap_x < overlap_y:
        # Horizontal collision
        ball.bounce("horizontal")
    else:
        # Vertical collision
        ball.bounce("vertical")
    
    # Destroy the brick
    brick.destroy()