"""
Collision detection and response rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities and determining appropriate responses.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(rect1: Union[Tuple[float, float, int, int], Ball, Paddle, Brick],
                   rect2: Union[Tuple[float, float, int, int], Ball, Paddle, Brick]) -> bool:
    """
    Check if two rectangles (or game entities) collide with each other.
    
    Args:
        rect1: First rectangle represented as (x, y, width, height) or game entity
        rect2: Second rectangle represented as (x, y, width, height) or game entity
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    # If either parameter is a game entity, extract its rectangle representation
    if hasattr(rect1, 'get_rect'):
        rect1 = rect1.get_rect()
    if hasattr(rect2, 'get_rect'):
        rect2 = rect2.get_rect()
    
    # Unpack rectangle coordinates
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check for collision using axis-aligned bounding box (AABB) method
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's velocity based on where it hits the paddle.
    
    Args:
        ball: The ball object involved in the collision
        paddle: The paddle object involved in the collision
    """
    # Get paddle rectangle
    paddle_rect = paddle.get_rect()
    
    # Get ball rectangle
    ball_rect = (ball.x - ball.radius, ball.y - ball.radius, 
                 ball.radius * 2, ball.radius * 2)
    
    # Check if collision occurs
    if check_collision(ball_rect, paddle_rect):
        # Reverse vertical direction when ball hits paddle
        ball.bounce(vertical=True)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses ball direction upon collision.
    
    Args:
        ball: The ball object involved in the collision
        brick: The brick object involved in the collision
        
    Returns:
        True if the brick was destroyed, False otherwise
    """
    # Get brick rectangle
    brick_rect = brick.get_rect()
    
    # Get ball rectangle
    ball_rect = (ball.x - ball.radius, ball.y - ball.radius, 
                 ball.radius * 2, ball.radius * 2)
    
    # Check if collision occurs
    if check_collision(ball_rect, brick_rect):
        # Destroy the brick
        brick.destroy()
        
        # Reverse ball direction (simple bounce)
        ball.bounce(horizontal=True, vertical=True)
        
        return True
    
    return False


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collision responses with game boundaries (walls).
    
    Args:
        ball: The ball object to check for wall collisions
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.x - ball.radius <= 0 or ball.x + ball.radius >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.y - ball.radius <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.y + ball.radius >= screen_height:
        ball.bounce(vertical=True)