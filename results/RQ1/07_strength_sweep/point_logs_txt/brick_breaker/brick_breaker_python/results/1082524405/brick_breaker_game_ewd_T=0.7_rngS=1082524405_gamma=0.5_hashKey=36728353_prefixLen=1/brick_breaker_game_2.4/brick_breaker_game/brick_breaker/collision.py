"""Collision detection and response rules for the brick breaker game."""

from typing import Union
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick


def check_collision(ball: Ball, target: Union[Paddle, Brick]) -> bool:
    """Check if the ball collides with a paddle or brick.
    
    Args:
        ball (Ball): The ball object to check collision for.
        target (Union[Paddle, Brick]): The paddle or brick to check collision against.
        
    Returns:
        bool: True if there is a collision, False otherwise.
    """
    # Calculate the closest point on the target to the ball
    closest_x = max(target.x, min(ball.x, target.x + target.width))
    closest_y = max(target.y, min(ball.y, target.y + target.height))
    
    # Calculate the distance between the ball's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the ball's radius, there's a collision
    return (distance_x ** 2 + distance_y ** 2) < (ball.radius ** 2)


def handle_ball_paddle_collision(ball: Ball, paddle: Paddle) -> None:
    """Handle collision response between ball and paddle.
    
    Args:
        ball (Ball): The ball object.
        paddle (Paddle): The paddle object.
    """
    if check_collision(ball, paddle):
        # Bounce the ball upward when it hits the paddle
        ball.dy = -abs(ball.dy)


def handle_ball_brick_collision(ball: Ball, brick: Brick) -> bool:
    """Handle collision response between ball and brick.
    
    Args:
        ball (Ball): The ball object.
        brick (Brick): The brick object.
        
    Returns:
        bool: True if the brick was destroyed, False otherwise.
    """
    if not brick.destroyed and check_collision(ball, brick):
        # Simple bounce logic - reverse vertical direction
        ball.dy = -ball.dy
        brick.destroy()
        return True
    return False