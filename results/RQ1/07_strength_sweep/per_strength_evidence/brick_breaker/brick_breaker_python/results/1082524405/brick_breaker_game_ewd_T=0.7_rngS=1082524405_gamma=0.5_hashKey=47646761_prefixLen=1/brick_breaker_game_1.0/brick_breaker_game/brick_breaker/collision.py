"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

import pygame
from typing import Any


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
    
    This function reverses the ball's vertical velocity when it hits the paddle.
    
    Args:
        ball: The ball object with rect and speed attributes
        paddle: The paddle object with rect attribute
    """
    if check_collision(ball, paddle):
        ball.bounce('vertical')


def handle_ball_brick_collision(ball: Any, brick: Any) -> bool:
    """
    Handle collision response between ball and brick.
    
    This function marks the brick as destroyed and reverses the ball's
    vertical velocity when the ball hits a brick.
    
    Args:
        ball: The ball object with rect and speed attributes
        brick: The brick object with rect and destroyed attributes
        
    Returns:
        True if collision occurred and brick was destroyed, False otherwise
    """
    if not brick.destroyed and check_collision(ball, brick):
        brick.destroy()
        ball.bounce('vertical')
        return True
    return False


def handle_wall_collisions(ball: Any, screen_width: int, screen_height: int) -> None:
    """
    Handle wall collision responses for the ball.
    
    This function reverses the ball's horizontal or vertical velocity
    when it hits the left/right or top/bottom walls respectively.
    
    Args:
        ball: The ball object with rect and speed attributes
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce('horizontal')
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # In a real implementation, this might trigger a game over state
        pass