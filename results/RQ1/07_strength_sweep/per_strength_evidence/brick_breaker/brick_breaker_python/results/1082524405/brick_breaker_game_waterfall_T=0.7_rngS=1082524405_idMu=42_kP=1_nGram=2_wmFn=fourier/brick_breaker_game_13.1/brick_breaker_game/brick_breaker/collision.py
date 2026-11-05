"""Collision detection and response rules for the brick breaker game."""

import pygame
from typing import Union


def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
    """Check if two rectangles collide.
    
    Args:
        rect1: First rectangle.
        rect2: Second rectangle.
        
    Returns:
        True if the rectangles collide, False otherwise.
    """
    return rect1.colliderect(rect2)


def handle_ball_paddle_collision(ball: object, paddle: object) -> bool:
    """Handle collision between ball and paddle.
    
    Args:
        ball: The ball object with a rect attribute.
        paddle: The paddle object with a rect attribute.
        
    Returns:
        True if a collision occurred, False otherwise.
    """
    if check_collision(ball.get_rect(), paddle.get_rect()):
        # Calculate the relative position of the ball to the paddle
        # to determine where on the paddle the ball hit
        ball_center_x = ball.get_rect().centerx
        paddle_center_x = paddle.get_rect().centerx
        
        # Adjust ball's vertical velocity based on where it hit the paddle
        # Hit near center -> less vertical deflection
        # Hit near edge -> more vertical deflection
        if ball_center_x < paddle_center_x:
            # Ball hit left side of paddle
            ball.bounce(horizontal=False, vertical=True)
        elif ball_center_x > paddle_center_x:
            # Ball hit right side of paddle
            ball.bounce(horizontal=False, vertical=True)
        else:
            # Ball hit center of paddle
            ball.bounce(horizontal=False, vertical=True)
            
        return True
    return False


def handle_ball_brick_collision(ball: object, brick: object) -> bool:
    """Handle collision between ball and brick.
    
    Args:
        ball: The ball object with a rect attribute.
        brick: The brick object with a rect attribute.
        
    Returns:
        True if a collision occurred and the brick was destroyed, 
        False if no collision or brick not destroyed.
    """
    if check_collision(ball.get_rect(), brick.get_rect()):
        if not brick.is_destroyed():
            # Destroy the brick
            destroyed = brick.destroy()
            
            # Bounce the ball
            ball.bounce(horizontal=True, vertical=True)
            
            return destroyed
    return False


def handle_wall_collisions(ball: object, screen_width: int, screen_height: int) -> None:
    """Handle collisions with game walls.
    
    Args:
        ball: The ball object with a rect attribute.
        screen_width: Width of the game screen.
        screen_height: Height of the game screen.
    """
    ball_rect = ball.get_rect()
    
    # Left and right wall collisions
    if ball_rect.left <= 0 or ball_rect.right >= screen_width:
        ball.bounce(horizontal=True, vertical=False)
    
    # Top wall collision
    if ball_rect.top <= 0:
        ball.bounce(horizontal=False, vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball_rect.bottom >= screen_height:
        ball.bounce(horizontal=False, vertical=True)