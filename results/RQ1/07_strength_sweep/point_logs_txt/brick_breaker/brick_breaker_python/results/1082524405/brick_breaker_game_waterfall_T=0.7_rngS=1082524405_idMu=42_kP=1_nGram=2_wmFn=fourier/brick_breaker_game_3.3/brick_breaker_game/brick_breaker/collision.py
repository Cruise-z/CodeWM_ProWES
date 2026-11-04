"""
Collision detection and response rules for the brick breaker game.

This module contains pure collision rules that are used to determine
when game objects intersect and how they should respond.
"""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """
    Check if two rectangles collide.
    
    Args:
        rect1 (pygame.Rect): First rectangle to check
        rect2 (pygame.Rect): Second rectangle to check
        
    Returns:
        bool: True if the rectangles overlap, False otherwise
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball_rect: pygame.Rect, paddle_rect: pygame.Rect) -> bool:
    """
    Handle collision between ball and paddle.
    
    Args:
        ball_rect (pygame.Rect): Rectangle representing the ball
        paddle_rect (pygame.Rect): Rectangle representing the paddle
        
    Returns:
        bool: True if collision occurred, False otherwise
    """
    if check_collision(ball_rect, paddle_rect):
        # Simple bounce off paddle - reverse vertical direction
        return True
    return False


def handle_ball_brick_collision(ball_rect: pygame.Rect, brick_rect: pygame.Rect) -> bool:
    """
    Handle collision between ball and brick.
    
    Args:
        ball_rect (pygame.Rect): Rectangle representing the ball
        brick_rect (pygame.Rect): Rectangle representing the brick
        
    Returns:
        bool: True if collision occurred, False otherwise
    """
    if check_collision(ball_rect, brick_rect):
        # Simple bounce off brick - reverse both directions
        return True
    return False


def handle_wall_collisions(ball_rect: pygame.Rect, screen_width: int, screen_height: int) -> tuple:
    """
    Handle collisions with game walls.
    
    Args:
        ball_rect (pygame.Rect): Rectangle representing the ball
        screen_width (int): Width of the game screen
        screen_height (int): Height of the game screen
        
    Returns:
        tuple: (horizontal_bounce, vertical_bounce) boolean values
    """
    horizontal_bounce = False
    vertical_bounce = False
    
    # Check left and right walls
    if ball_rect.left <= 0 or ball_rect.right >= screen_width:
        horizontal_bounce = True
    
    # Check top wall
    if ball_rect.top <= 0:
        vertical_bounce = True
    
    # Check bottom wall (lose condition)
    if ball_rect.bottom >= screen_height:
        vertical_bounce = True
    
    return (horizontal_bounce, vertical_bounce)