"""
Collision detection rules for the Brick Breaker game.

This module contains pure functions for detecting collisions between
game entities, without any side effects or dependencies on game state.
"""

from typing import Tuple


def check_collision(rect1: Tuple[float, float, float, float], 
                   rect2: Tuple[float, float, float, float]) -> bool:
    """
    Check if two rectangles overlap (collide).
    
    Args:
        rect1: Tuple representing the first rectangle as (x, y, width, height)
        rect2: Tuple representing the second rectangle as (x, y, width, height)
        
    Returns:
        bool: True if the rectangles collide, False otherwise
    """
    x1, y1, w1, h1 = rect1
    x2, y2, w2, h2 = rect2
    
    # Calculate the edges of each rectangle
    left1, right1 = x1, x1 + w1
    top1, bottom1 = y1, y1 + h1
    
    left2, right2 = x2, x2 + w2
    top2, bottom2 = y2, y2 + h2
    
    # Check if rectangles don't overlap
    if right1 <= left2 or right2 <= left1 or bottom1 <= top2 or bottom2 <= top1:
        return False
        
    # If we reach here, rectangles overlap
    return True


def ball_paddle_collision(ball, paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: Ball object with x, y, radius attributes
        paddle: Paddle object with x, y, width, height attributes
        
    Returns:
        bool: True if ball and paddle collide, False otherwise
    """
    # Create rectangle representations
    ball_rect = (ball.x - ball.radius, ball.y - ball.radius, 
                 ball.radius * 2, ball.radius * 2)
    paddle_rect = (paddle.x, paddle.y, paddle.width, paddle.height)
    
    return check_collision(ball_rect, paddle_rect)


def ball_brick_collision(ball, brick) -> bool:
    """
    Check if the ball collides with a brick.
    
    Args:
        ball: Ball object with x, y, radius attributes
        brick: Brick object with x, y, width, height attributes
        
    Returns:
        bool: True if ball and brick collide, False otherwise
    """
    # Create rectangle representations
    ball_rect = (ball.x - ball.radius, ball.y - ball.radius, 
                 ball.radius * 2, ball.radius * 2)
    brick_rect = brick.get_rect()
    
    return check_collision(ball_rect, brick_rect)


def ball_wall_collision(ball, screen_width: float, screen_height: float) -> dict:
    """
    Check if the ball collides with any wall and determine bounce direction.
    
    Args:
        ball: Ball object with x, y, radius attributes
        screen_width: Width of the game screen
        screen_height: Height of the game screen
        
    Returns:
        dict: Dictionary containing collision information with keys:
              'top': bool, True if collision with top wall
              'bottom': bool, True if collision with bottom wall  
              'left': bool, True if collision with left wall
              'right': bool, True if collision with right wall
    """
    # Create rectangle representation of the ball
    ball_rect = (ball.x - ball.radius, ball.y - ball.radius, 
                 ball.radius * 2, ball.radius * 2)
    
    # Check collisions with screen boundaries
    collision_info = {
        'top': ball_rect[1] <= 0,
        'bottom': ball_rect[1] + ball_rect[3] >= screen_height,
        'left': ball_rect[0] <= 0,
        'right': ball_rect[0] + ball_rect[2] >= screen_width
    }
    
    return collision_info