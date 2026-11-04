"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure logic functions for detecting collisions
between game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(obj1: Union[Ball, Paddle, Brick], obj2: Union[Ball, Paddle, Brick]) -> bool:
    """
    Check if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Paddle, or Brick)
        obj2: Second game object (Ball, Paddle, or Brick)
        
    Returns:
        True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    When the ball hits the paddle, it bounces vertically.
    The horizontal bounce direction depends on where the ball hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Check if ball and paddle are colliding
    if check_collision(ball, paddle):
        # Bounce the ball vertically
        ball.bounce(vertical=True)
        
        # Calculate where the ball hit the paddle (left, center, right)
        # This affects the horizontal direction of the ball
        paddle_center = paddle.rect.centerx
        ball_center = ball.rect.centerx
        
        # Determine horizontal direction based on impact position
        if ball_center < paddle_center:
            # Hit on the left side - move ball left
            ball.bounce(horizontal=True)
        elif ball_center > paddle_center:
            # Hit on the right side - move ball right
            ball.bounce(horizontal=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Handle collision response between ball and brick.
    
    When the ball hits a brick, the brick is destroyed and the ball bounces.
    The bounce direction depends on which side of the brick was hit.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if the brick was destroyed, False otherwise
    """
    # Check if ball and brick are colliding
    if check_collision(ball, brick) and not brick.destroyed:
        # Determine which side of the brick was hit
        # Get the rectangles for easier calculation
        ball_rect = ball.rect
        brick_rect = brick.rect
        
        # Calculate overlap amounts
        left_overlap = ball_rect.right - brick_rect.left
        right_overlap = brick_rect.right - ball_rect.left
        top_overlap = ball_rect.bottom - brick_rect.top
        bottom_overlap = brick_rect.bottom - ball_rect.top
        
        # Find the smallest overlap to determine the collision side
        min_overlap = min(left_overlap, right_overlap, top_overlap, bottom_overlap)
        
        # Bounce based on the side of collision
        if min_overlap == left_overlap or min_overlap == right_overlap:
            # Horizontal collision (left or right side)
            ball.bounce(horizontal=True)
        else:
            # Vertical collision (top or bottom side)
            ball.bounce(vertical=True)
            
        # Destroy the brick
        brick.destroy()
        
        return True
        
    return False


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions between ball and game boundaries (walls).
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real game, this would trigger a life loss or game over
        # For now, we just bounce vertically to keep the ball in play
        ball.bounce(vertical=True)