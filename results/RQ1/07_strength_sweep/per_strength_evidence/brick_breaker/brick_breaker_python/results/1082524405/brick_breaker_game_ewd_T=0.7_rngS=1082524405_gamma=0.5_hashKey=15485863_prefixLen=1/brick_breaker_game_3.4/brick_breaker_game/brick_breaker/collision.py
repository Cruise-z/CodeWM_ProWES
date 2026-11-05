"""
Collision detection and response for the brick breaker game.

This module provides pure collision rules used by the game logic
to detect collisions between game entities and respond appropriately.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.

    Args:
        rect1: First rectangle to check
        rect2: Second rectangle to check

    Returns:
        True if the rectangles intersect, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: 'Ball', paddle: 'Paddle') -> None:
    """
    Handle collision response between ball and paddle.

    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
    """
    if check_collision(ball.rect, paddle.rect):
        # Simple bounce off the paddle
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: 'Ball', brick: 'Brick') -> bool:
    """
    Handle collision response between ball and brick.

    Args:
        ball: The ball object involved in collision
        brick: The brick object involved in collision

    Returns:
        True if collision occurred and brick was destroyed, False otherwise
    """
    if not brick.is_destroyed() and check_collision(ball.rect, brick.rect):
        # Destroy the brick
        brick.destroy()
        
        # Bounce the ball
        ball.bounce('vertical')
        
        return True
    
    return False


def handle_wall_collision(ball: 'Ball', screen_width: int, screen_height: int) -> None:
    """
    Handle collision response between ball and screen walls.

    Args:
        ball: The ball object involved in collision
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collision
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real game, this would trigger a game over state
        pass