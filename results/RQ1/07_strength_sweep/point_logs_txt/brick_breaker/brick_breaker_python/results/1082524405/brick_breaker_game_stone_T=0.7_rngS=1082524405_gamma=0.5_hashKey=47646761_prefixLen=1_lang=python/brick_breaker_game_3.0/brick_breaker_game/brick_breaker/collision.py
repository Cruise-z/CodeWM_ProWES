"""
Collision detection implementation for the Brick Breaker game.

This module provides functions for detecting collisions between game objects
such as the ball and other entities.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide with each other.
    
    Args:
        rect1 (pygame.Rect): First rectangle to check.
        rect2 (pygame.Rect): Second rectangle to check.
        
    Returns:
        bool: True if the rectangles overlap, False otherwise.
    """
    return rect1.colliderect(rect2)


def ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> bool:
    """
    Check if the ball has collided with the paddle.
    
    Args:
        ball_rect (pygame.Rect): Rectangle representing the ball.
        paddle_rect (pygame.Rect): Rectangle representing the paddle.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return check_collision(ball_rect, paddle_rect)


def ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """
    Check if the ball has collided with a brick.
    
    Args:
        ball_rect (pygame.Rect): Rectangle representing the ball.
        brick_rect (pygame.Rect): Rectangle representing the brick.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return check_collision(ball_rect, brick_rect)


def wall_collision(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> dict:
    """
    Check if the ball has collided with any wall boundaries.
    
    Args:
        ball_rect (pygame.Rect): Rectangle representing the ball.
        screen_width (int): Width of the game screen.
        screen_height (int): Height of the game screen.
        
    Returns:
        dict: Dictionary containing which walls were hit ('left', 'right', 'top', 'bottom').
    """
    collisions = {}
    
    if ball_rect.left <= 0:
        collisions['left'] = True
    if ball_rect.right >= screen_width:
        collisions['right'] = True
    if ball_rect.top <= 0:
        collisions['top'] = True
    if ball_rect.bottom >= screen_height:
        collisions['bottom'] = True
        
    return collisions