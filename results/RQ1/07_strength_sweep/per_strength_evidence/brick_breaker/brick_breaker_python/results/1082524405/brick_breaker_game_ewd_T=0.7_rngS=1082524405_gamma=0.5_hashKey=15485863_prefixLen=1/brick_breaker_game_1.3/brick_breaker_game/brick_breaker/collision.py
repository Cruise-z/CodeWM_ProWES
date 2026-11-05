"""
Collision detection and response rules for the brick breaker game.

This module contains pure logic functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Union
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(obj1: Union[Ball, Brick, Paddle], obj2: Union[Ball, Brick, Paddle]) -> bool:
    """
    Check if two game objects collide with each other.
    
    Args:
        obj1: First game object (Ball, Brick, or Paddle)
        obj2: Second game object (Ball, Brick, or Paddle)
        
    Returns:
        bool: True if the objects collide, False otherwise
    """
    return obj1.rect.colliderect(obj2.rect)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle the collision response when the ball hits a brick.
    
    This function updates the ball's direction based on which side of the
    brick was hit, and marks the brick as destroyed.
    
    Args:
        ball: The ball object that collided with the brick
        brick: The brick object that was hit by the ball
    """
    if brick.destroyed:
        return
        
    # Determine which side of the brick was hit
    # Calculate the overlap on each axis
    dx = ball.rect.centerx - brick.rect.centerx
    dy = ball.rect.centery - brick.rect.centery
    
    # Determine the side of collision based on the overlap
    if abs(dx) > abs(dy):
        # Collision on left or right side
        ball.bounce(horizontal=True)
    else:
        # Collision on top or bottom side
        ball.bounce(vertical=True)
    
    # Destroy the brick
    brick.destroy()


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle the collision response when the ball hits the paddle.
    
    This function updates the ball's direction based on where it hits the paddle.
    
    Args:
        ball: The ball object that collided with the paddle
        paddle: The paddle object that was hit by the ball
    """
    # Calculate the relative position of the ball on the paddle (between -1 and 1)
    # This affects the bounce angle
    relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.width / 2)
    
    # Invert the relative position for correct angle calculation
    bounce_angle = -relative_intersect_x
    
    # Adjust ball speed based on where it hits the paddle
    # We'll modify the vertical speed to create a more dynamic bounce
    ball.speed_x = -bounce_angle * 5.0
    ball.speed_y = -abs(ball.speed_y)  # Always bounce upward


def handle_wall_collision(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collision response when the ball hits the screen walls.
    
    This function reverses the ball's direction when it hits the left, right,
    or top walls. It does not reverse direction when hitting the bottom wall
    (as this would mean the game is lost).
    
    Args:
        ball: The ball object that may have hit a wall
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left wall collision
    if ball.rect.left <= 0:
        ball.bounce(horizontal=True)
        ball.rect.left = 0
    
    # Right wall collision
    if ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
        ball.rect.right = screen_width
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
        ball.rect.top = 0