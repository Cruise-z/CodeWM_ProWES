"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def detect_collision(ball: Ball, other: Union[Paddle, Brick]) -> bool:
    """Detect if the ball collides with a paddle or brick.
    
    Args:
        ball: The ball object to check collision for
        other: The paddle or brick to check collision against
        
    Returns:
        bool: True if there is a collision, False otherwise
    """
    ball_rect = ball.get_rect()
    other_rect = other.get_rect()
    
    return ball_rect.colliderect(other_rect)


def handle_ball_collision(ball: Ball, other: Union[Paddle, Brick]) -> None:
    """Handle the collision response for the ball.
    
    Args:
        ball: The ball object that collided
        other: The paddle or brick that was collided with
    """
    # Get the rectangles for collision detection
    ball_rect = ball.get_rect()
    other_rect = other.get_rect()
    
    # Calculate overlap in both directions
    overlap_x = min(ball_rect.right - other_rect.left, other_rect.right - ball_rect.left)
    overlap_y = min(ball_rect.bottom - other_rect.top, other_rect.bottom - ball_rect.top)
    
    # Determine which axis has less overlap (collision side)
    if overlap_x < overlap_y:
        # Horizontal collision
        if ball_rect.centerx < other_rect.centerx:
            # Ball hit from the left
            ball.bounce(horizontal=True)
        else:
            # Ball hit from the right
            ball.bounce(horizontal=True)
    else:
        # Vertical collision
        if ball_rect.centery < other_rect.centery:
            # Ball hit from above
            ball.bounce(vertical=True)
        else:
            # Ball hit from below
            ball.bounce(vertical=True)