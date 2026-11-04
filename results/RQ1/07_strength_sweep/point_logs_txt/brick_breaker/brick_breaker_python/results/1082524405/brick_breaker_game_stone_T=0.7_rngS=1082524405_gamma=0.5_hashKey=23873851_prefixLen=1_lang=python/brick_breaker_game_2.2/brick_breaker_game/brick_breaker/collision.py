"""Collision detection and response rules for the Brick Breaker game."""

from typing import Tuple
from .ball import Ball
from .brick import Brick
from .paddle import Paddle


def check_collision(ball: Ball, other: object) -> bool:
    """Check if the ball collides with another object.
    
    Args:
        ball (Ball): The ball object to check collision for.
        other (object): The other object (Brick or Paddle) to check collision with.
        
    Returns:
        bool: True if there is a collision, False otherwise.
    """
    # Get bounds of the other object
    if isinstance(other, Brick):
        other_x, other_y, other_width, other_height = other.get_bounds()
    elif isinstance(other, Paddle):
        other_x, other_y, other_width, other_height = other.get_bounds()
    else:
        raise TypeError("Other object must be either Brick or Paddle")
    
    # Calculate the closest point on the rectangle to the circle
    closest_x = max(other_x, min(ball.x, other_x + other_width))
    closest_y = max(other_y, min(ball.y, other_y + other_height))
    
    # Calculate the distance between the circle's center and this closest point
    distance_x = ball.x - closest_x
    distance_y = ball.y - closest_y
    
    # If the distance is less than the circle's radius, an intersection occurs
    distance_squared = (distance_x ** 2) + (distance_y ** 2)
    return distance_squared < (ball.radius ** 2)


def handle_ball_collision(ball: Ball, other: object) -> None:
    """Handle collision response for the ball with another object.
    
    Args:
        ball (Ball): The ball object involved in the collision.
        other (object): The other object (Brick or Paddle) the ball collided with.
    """
    # Determine collision side for bounce direction
    if isinstance(other, Brick):
        # For bricks, we simply reverse the ball's direction
        ball.bounce(horizontal=True, vertical=True)
    elif isinstance(other, Paddle):
        # For paddles, we might want to add some angle-based bouncing
        # For now, just bounce vertically
        ball.bounce(vertical=True)