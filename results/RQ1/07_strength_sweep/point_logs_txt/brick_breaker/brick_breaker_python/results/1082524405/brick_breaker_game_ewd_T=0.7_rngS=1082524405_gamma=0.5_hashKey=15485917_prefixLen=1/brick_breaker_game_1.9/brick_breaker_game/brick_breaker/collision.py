"""
Collision detection and response rules for the brick breaker game.

This module contains pure functions for detecting collisions between game entities
and determining appropriate responses, such as ball bouncing.
"""

from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, other: object) -> bool:
    """
    Check if the ball collides with another object.
    
    Args:
        ball (Ball): The ball object to check collision for
        other (object): The other object to check collision against 
                        (must have a rect attribute)
    
    Returns:
        bool: True if collision occurs, False otherwise
    """
    return ball.rect.colliderect(other.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    This function modifies the ball's trajectory when it hits the paddle.
    
    Args:
        ball (Ball): The ball object
        paddle (Paddle): The paddle object
    """
    # Bounce vertically when hitting the paddle
    ball.bounce(vertical=True)
    
    # Add some horizontal movement based on where the ball hits the paddle
    # Calculate relative contact point (-1.0 to 1.0)
    relative_intersect_x = (paddle.rect.centerx - ball.rect.centerx) / (paddle.rect.width / 2)
    
    # Modify the bounce angle based on where the ball hits the paddle
    ball.speed_x = -relative_intersect_x * 5.0


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    This function destroys the brick and reverses ball direction.
    
    Args:
        ball (Ball): The ball object
        brick (Brick): The brick object
    """
    # Destroy the brick
    brick.destroy()
    
    # Bounce the ball (simple bounce in both directions)
    ball.bounce(horizontal=True, vertical=True)
    
    
def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen walls.
    
    This function reverses ball direction when it hits the screen edges.
    
    Args:
        ball (Ball): The ball object
        screen_width (int): Width of the game screen
        screen_height (int): Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
        
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
        
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        ball.bounce(vertical=True)