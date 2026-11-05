"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game objects
and determining appropriate responses.
"""

from typing import Tuple, Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(rect1: Union[Tuple[float, float, int, int], Ball, Paddle, Brick],
                   rect2: Union[Tuple[float, float, int, int], Ball, Paddle, Brick]) -> bool:
    """
    Check if two rectangles collide.
    
    Args:
        rect1: First rectangle (x, y, width, height) or game object with get_rect() method
        rect2: Second rectangle (x, y, width, height) or game object with get_rect() method
        
    Returns:
        True if the rectangles overlap, False otherwise
    """
    # If either parameter is a game object with get_rect(), retrieve its rectangle
    if hasattr(rect1, 'get_rect'):
        rect1 = rect1.get_rect()
    if hasattr(rect2, 'get_rect'):
        rect2 = rect2.get_rect()
    
    # Unpack rectangles
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Check for collision
    return (x1 < x2 + w2 and
            x1 + w1 > x2 and
            y1 < y2 + h2 and
            y1 + h1 > y2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision between ball and paddle.
    
    Adjusts ball's vertical velocity based on where it hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Check if ball and paddle are colliding
    if check_collision(ball, paddle):
        # Bounce ball vertically
        ball.bounce(vertical=True)
        
        # Optional: Add some horizontal movement based on where the ball hits the paddle
        # Calculate relative hit position (0.0 = left edge, 1.0 = right edge)
        paddle_rect = paddle.get_rect()
        ball_rect = (ball.x - ball.radius, ball.y - ball.radius, 
                    ball.radius * 2, ball.radius * 2)
        
        rel_pos = (ball.x - paddle_rect[0]) / paddle_rect[2]
        # Adjust horizontal velocity based on hit position
        # This creates a more dynamic gameplay experience
        ball.dx = (rel_pos - 0.5) * 10


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """
    Handle collision between ball and brick.
    
    Destroys the brick and bounces the ball appropriately.
    
    Args:
        ball: The ball object
        brick: The brick object
        
    Returns:
        True if collision occurred and brick was destroyed, False otherwise
    """
    # Check if ball and brick are colliding
    if check_collision(ball, brick) and not brick.destroyed:
        # Destroy the brick
        brick.destroy()
        
        # Determine bounce direction based on collision side
        ball_rect = (ball.x - ball.radius, ball.y - ball.radius, 
                    ball.radius * 2, ball.radius * 2)
        brick_rect = brick.get_rect()
        
        # Calculate overlap on each axis
        overlap_x = min(ball_rect[0] + ball_rect[2] - brick_rect[0],
                       brick_rect[0] + brick_rect[2] - ball_rect[0])
        overlap_y = min(ball_rect[1] + ball_rect[3] - brick_rect[1],
                       brick_rect[1] + brick_rect[3] - ball_rect[1])
        
        # Bounce based on which axis has less overlap
        if overlap_x < overlap_y:
            ball.bounce(horizontal=True)
        else:
            ball.bounce(vertical=True)
            
        return True
    
    return False