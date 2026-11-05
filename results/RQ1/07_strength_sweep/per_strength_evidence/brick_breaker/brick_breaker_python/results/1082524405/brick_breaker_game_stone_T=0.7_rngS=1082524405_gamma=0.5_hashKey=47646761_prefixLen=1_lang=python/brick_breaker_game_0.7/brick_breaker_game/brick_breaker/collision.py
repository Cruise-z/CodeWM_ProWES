"""
Collision detection rules for the Brick Breaker game.

This module contains pure collision detection functions used to determine
when the ball collides with other game entities.
"""

from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, entity) -> bool:
    """
    Check if the ball collides with a given entity.
    
    Supports collision detection between the ball and:
    - Bricks (returns True if collision occurs)
    - Paddle (returns True if collision occurs)
    
    Args:
        ball (Ball): The ball object to check collisions for.
        entity: The entity to check collision against (Brick or Paddle).
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    # Check if the entity is a Brick
    if isinstance(entity, Brick):
        return ball.rect.colliderect(entity.rect)
    
    # Check if the entity is a Paddle
    if isinstance(entity, Paddle):
        return ball.rect.colliderect(entity.rect)
    
    # If entity is neither a Brick nor a Paddle, no collision
    return False


def detect_ball_bricks_collisions(ball: Ball, bricks: list[Brick]) -> list[Brick]:
    """
    Detect all collisions between the ball and bricks.
    
    Args:
        ball (Ball): The ball object to check collisions for.
        bricks (list[Brick]): List of brick objects to check collisions against.
        
    Returns:
        list[Brick]: List of bricks that collided with the ball.
    """
    collided_bricks = []
    
    for brick in bricks:
        if not brick.destroyed and check_collision(ball, brick):
            collided_bricks.append(brick)
    
    return collided_bricks


def detect_ball_paddle_collision(ball: Ball, paddle: Paddle) -> bool:
    """
    Detect collision between the ball and the paddle.
    
    Args:
        ball (Ball): The ball object to check collision for.
        paddle (Paddle): The paddle object to check collision against.
        
    Returns:
        bool: True if collision occurs, False otherwise.
    """
    return check_collision(ball, paddle)


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls and update ball direction accordingly.
    
    Args:
        ball (Ball): The ball object to handle collisions for.
        screen_width (int): Width of the game screen.
        screen_height (int): Height of the game screen.
    """
    # Left wall collision
    if ball.rect.left <= 0:
        ball.bounce('horizontal')
        ball.rect.left = 0
    
    # Right wall collision
    if ball.rect.right >= screen_width:
        ball.bounce('horizontal')
        ball.rect.right = screen_width
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce('vertical')
        ball.rect.top = 0
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce('vertical')
        ball.rect.bottom = screen_height