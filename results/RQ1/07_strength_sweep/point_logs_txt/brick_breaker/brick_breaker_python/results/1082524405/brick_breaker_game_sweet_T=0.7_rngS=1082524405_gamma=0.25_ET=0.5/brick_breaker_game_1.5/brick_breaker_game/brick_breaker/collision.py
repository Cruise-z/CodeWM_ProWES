"""
Collision detection and response for the Brick Breaker game.

This module provides functions for detecting collisions between game entities
and handling appropriate responses.
"""

from typing import Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Check if the ball collides with the paddle.
    
    Args:
        ball: The ball object to check collision for
        paddle: The paddle object to check collision against
        
    Returns:
        True if collision occurs, False otherwise
    """
    # Get paddle bounds
    left, top, right, bottom = paddle.get_bounds()
    
    # Check if ball is within paddle's horizontal bounds
    if ball.x + ball.radius > left and ball.x - ball.radius < right:
        # Check if ball is within paddle's vertical bounds
        if ball.y + ball.radius > top and ball.y - ball.radius < bottom:
            return True
    
    return False


def check_bricks_collision(ball: Ball, bricks: list[Brick]) -> Brick | None:
    """
    Check if the ball collides with any brick.
    
    Args:
        ball: The ball object to check collision for
        bricks: List of brick objects to check collision against
        
    Returns:
        The first brick that collides with the ball, or None if no collision
    """
    for brick in bricks:
        if not brick.alive:
            continue
            
        # Get brick bounds
        left, top, right, bottom = brick.get_bounds()
        
        # Check if ball is within brick's horizontal bounds
        if ball.x + ball.radius > left and ball.x - ball.radius < right:
            # Check if ball is within brick's vertical bounds
            if ball.y + ball.radius > top and ball.y - ball.radius < bottom:
                return brick
    
    return None


def handle_collision(ball: Ball, paddle: Paddle, bricks: list[Brick], 
                     score: 'Score') -> None:
    """
    Handle collision response between ball and game entities.
    
    Args:
        ball: The ball object involved in collision
        paddle: The paddle object involved in collision
        bricks: List of brick objects involved in collision
        score: The score object to update when bricks are destroyed
    """
    # Check collision with paddle
    if check_collision(ball, paddle):
        # Reverse vertical direction when hitting paddle
        ball.bounce(vertical=True)
    
    # Check collision with bricks
    collided_brick = check_bricks_collision(ball, bricks)
    if collided_brick is not None:
        # Mark brick as destroyed
        collided_brick.destroy()
        
        # Update score
        score.update(10)
        
        # Reverse ball direction
        ball.bounce(vertical=True)