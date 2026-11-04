"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with segment size.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision against
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        return snake.head == food.position
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head has collided with any of its body segments, False otherwise
        """
        # Get the head position
        head = snake.head
        
        # Check if head collides with any segment except the head itself
        # (segments[1:] skips the head segment)
        for segment in snake.segments[1:]:
            if head == segment:
                return True
                
        return False