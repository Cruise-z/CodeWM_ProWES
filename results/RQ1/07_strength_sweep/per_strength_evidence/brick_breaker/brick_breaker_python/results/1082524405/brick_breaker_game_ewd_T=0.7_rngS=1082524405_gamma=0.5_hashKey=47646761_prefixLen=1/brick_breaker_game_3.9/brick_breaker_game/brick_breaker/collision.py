"""
Collision detection module for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and handling collision responses according to the game rules.
"""

import pygame
from typing import Union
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
    Also adjusts horizontal direction based on where the ball hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Calculate where the ball hit the paddle
    paddle_center = paddle.x
    ball_center = ball.x
    
    # Determine how far from center the ball hit
    relative_intercept_x = (paddle_center - ball_center) / (paddle.width / 2)
    
    # Calculate new direction - the further from center, the more angled
    bounce_angle = relative_intercept_x * 0.8  # Max angle deviation
    
    # Reverse vertical direction and apply angle
    ball.bounce('y')
    
    # Adjust horizontal speed based on impact position
    ball.speed_x = -bounce_angle * 5.0


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision between ball and brick.
    
    Changes the ball's direction when it hits a brick and marks the brick as destroyed.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Mark brick as destroyed
    brick.destroy()
    
    # Simple collision response - bounce in opposite direction
    ball.bounce('both')


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.
    
    Changes the ball's direction when it hits the screen boundaries.
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce('x')
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce('y')
    
    # Bottom wall collision (lose life)
    if ball.y + ball.radius >= screen_height:
        ball.reset_position(screen_width // 2, screen_height // 2)
        ball.speed_x = 5.0
        ball.speed_y = -5.0