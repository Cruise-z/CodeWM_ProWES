"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Tuple, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def check_collision(ball: Ball, other: Union[Paddle, Brick]) -> bool:
    """Check if the ball collides with another object.

    Args:
        ball: The ball object.
        other: The other object (paddle or brick) to check collision with.

    Returns:
        bool: True if there is a collision, False otherwise.
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_collision(ball: Ball, other: Union[Paddle, Brick]) -> None:
    """Handle the collision response for the ball.

    Args:
        ball: The ball object.
        other: The object the ball collided with (paddle or brick).
    """
    # Calculate collision points
    ball_left = ball.rect.left
    ball_right = ball.rect.right
    ball_top = ball.rect.top
    ball_bottom = ball.rect.bottom
    
    other_left = other.rect.left
    other_right = other.rect.right
    other_top = other.rect.top
    other_bottom = other.rect.bottom
    
    # Calculate overlap distances
    left_overlap = ball_right - other_left
    right_overlap = other_right - ball_left
    top_overlap = ball_bottom - other_top
    bottom_overlap = other_bottom - ball_top
    
    # Find the smallest overlap to determine collision direction
    min_horizontal = min(left_overlap, right_overlap)
    min_vertical = min(top_overlap, bottom_overlap)
    
    # Determine collision direction and bounce
    if min_horizontal < min_vertical:
        # Horizontal collision
        if left_overlap < right_overlap:
            # Ball hit from the left
            ball.bounce('horizontal')
        else:
            # Ball hit from the right
            ball.bounce('horizontal')
    else:
        # Vertical collision
        if top_overlap < bottom_overlap:
            # Ball hit from above
            ball.bounce('vertical')
        else:
            # Ball hit from below
            ball.bounce('vertical')


def check_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """Check and handle collisions with screen walls.

    Args:
        ball: The ball object.
        screen_width: Width of the screen.
        screen_height: Height of the screen.
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (game over condition)
    if ball.y + ball.radius >= screen_height:
        # In a real game, this would trigger game over logic
        pass