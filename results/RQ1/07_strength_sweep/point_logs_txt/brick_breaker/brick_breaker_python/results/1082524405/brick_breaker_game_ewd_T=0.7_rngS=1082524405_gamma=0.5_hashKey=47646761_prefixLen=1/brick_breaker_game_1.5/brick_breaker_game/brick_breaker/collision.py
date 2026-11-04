"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses based on the collision type.
"""

import pygame
from typing import Any, Tuple


def check_collision(obj1: Any, obj2: Any) -> bool:
    """
    Check if two game objects collide based on their rect attributes.
    
    Args:
        obj1: First game object with a rect attribute
        obj2: Second game object with a rect attribute
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Any, paddle: Any) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's vertical velocity to simulate bouncing
    off the paddle, with some variation based on where the ball hits the paddle.
    
    Args:
        ball: The ball object with rect and speed attributes
        paddle: The paddle object with rect attribute
    """
    # Calculate the relative position of the ball on the paddle
    paddle_center = paddle.rect.centerx
    ball_center = ball.rect.centerx
    relative_intercept_x = (paddle_center - ball_center) / (paddle.rect.width / 2)
    
    # Adjust bounce angle based on where the ball hits the paddle
    # This creates a more dynamic gameplay experience
    ball.speed_y = -abs(ball.speed_y)  # Always bounce upward
    ball.speed_x = -relative_intercept_x * 5  # Horizontal speed based on impact point


def handle_ball_brick_collision(ball: Any, brick: Any) -> None:
    """
    Handle collision response between ball and brick.
    
    This function modifies the ball's velocity based on which side of the brick was hit,
    and marks the brick as destroyed.
    
    Args:
        ball: The ball object with rect and speed attributes
        brick: The brick object with rect attribute
    """
    # Determine which side of the brick was hit
    ball_center_x = ball.rect.centerx
    ball_center_y = ball.rect.centery
    brick_center_x = brick.rect.centerx
    brick_center_y = brick.rect.centery
    
    # Calculate overlap distances
    left_overlap = ball.rect.right - brick.rect.left
    right_overlap = brick.rect.right - ball.rect.left
    top_overlap = ball.rect.bottom - brick.rect.top
    bottom_overlap = brick.rect.bottom - ball.rect.top
    
    # Find the smallest overlap to determine collision side
    min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
    
    if min_overlap == left_overlap or min_overlap == right_overlap:
        # Horizontal collision - reverse horizontal direction
        ball.speed_x = -ball.speed_x
    else:
        # Vertical collision - reverse vertical direction
        ball.speed_y = -ball.speed_y
    
    # Destroy the brick
    brick.destroy()


def handle_wall_collision(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response between ball and game boundaries.
    
    This function reverses the ball's velocity when it hits the screen edges.
    
    Args:
        ball: The ball object with rect and speed attributes
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.speed_x = -ball.speed_x
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.speed_y = -ball.speed_y
    
    # Bottom wall collision - game over condition
    if ball.rect.bottom >= screen_height:
        ball.speed_y = -ball.speed_y  # Simple bounce for now