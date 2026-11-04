"""
Collision detection and response logic for the Brick Breaker game.

This module contains pure collision rules that determine when the ball
interacts with other game entities such as bricks, the paddle, and walls.
"""

from typing import Union
from .ball import Ball
from .paddle import Paddle
from .brick import Brick


def check_collision(ball: Ball, entity: Union[Paddle, Brick]) -> bool:
    """
    Check if the ball collides with a paddle or brick.
    
    Args:
        ball: The ball object to check collision for
        entity: The paddle or brick to check collision against
        
    Returns:
        True if there is a collision, False otherwise
    """
    return ball.rect.colliderect(entity.rect)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """
    Handle collision response between ball and paddle.
    
    When the ball hits the paddle, it bounces vertically.
    The horizontal direction depends on where the ball hits the paddle.
    
    Args:
        ball: The ball object
        paddle: The paddle object
    """
    # Bounce vertically when hitting the paddle
    ball.bounce(vertical=True)
    
    # Adjust horizontal direction based on where the ball hits the paddle
    # Calculate the hit position relative to the paddle center
    paddle_center_x = paddle.rect.centerx
    ball_center_x = ball.rect.centerx
    
    # Determine the relative position (-1 to 1)
    relative_position = (ball_center_x - paddle_center_x) / (paddle.width / 2)
    
    # Adjust horizontal speed based on where the ball hits the paddle
    # The closer to the edge, the more extreme the angle
    ball.speed[0] = relative_position * abs(ball.speed[0])


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> None:
    """
    Handle collision response between ball and brick.
    
    When the ball hits a brick, it bounces in the appropriate direction
    depending on which side of the brick was hit.
    
    Args:
        ball: The ball object
        brick: The brick object
    """
    # Get the ball's center position
    ball_center_x = ball.rect.centerx
    ball_center_y = ball.rect.centery
    
    # Get the brick's edges
    brick_left = brick.rect.left
    brick_right = brick.rect.right
    brick_top = brick.rect.top
    brick_bottom = brick.rect.bottom
    
    # Determine which side was hit
    # Calculate distances from ball center to each edge
    left_distance = abs(ball_center_x - brick_left)
    right_distance = abs(ball_center_x - brick_right)
    top_distance = abs(ball_center_y - brick_top)
    bottom_distance = abs(ball_center_y - brick_bottom)
    
    # Find the minimum distance
    min_distance = min(left_distance, right_distance, top_distance, bottom_distance)
    
    # Bounce based on which side was hit
    if min_distance == left_distance or min_distance == right_distance:
        # Hit left or right side
        ball.bounce(horizontal=True)
    else:
        # Hit top or bottom side
        ball.bounce(vertical=True)
    
    # Destroy the brick after collision
    brick.destroy()


def handle_wall_collisions(ball: Ball, screen_width: int, screen_height: int) -> None:
    """
    Handle collisions with screen boundaries (walls).
    
    Args:
        ball: The ball object
        screen_width: Width of the game screen
        screen_height: Height of the game screen
    """
    # Left and right wall collisions
    if ball.rect.left <= 0 or ball.rect.right >= screen_width:
        ball.bounce(horizontal=True)
    
    # Top wall collision
    if ball.rect.top <= 0:
        ball.bounce(vertical=True)
    
    # Bottom wall collision (lose condition)
    if ball.rect.bottom >= screen_height:
        # Reset ball position to start
        ball.reset_position(screen_width / 2, screen_height / 2)