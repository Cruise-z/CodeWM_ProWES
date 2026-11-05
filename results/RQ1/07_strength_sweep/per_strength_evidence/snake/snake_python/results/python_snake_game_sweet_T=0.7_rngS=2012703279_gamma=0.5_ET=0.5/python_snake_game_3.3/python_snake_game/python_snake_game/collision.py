"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and food, as well as snake collisions with itself.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake instance to check collision for.
            food: The Food instance to check collision against.
            
        Returns:
            bool: True if collision occurs, False otherwise.
        """
        return snake.head == food.position
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The Snake instance to check collision for.
            
        Returns:
            bool: True if collision occurs, False otherwise.
        """
        # Check if the snake's head collides with any of its body segments
        head = snake.head
        segments = snake.segments
        
        # Skip the head segment (index 0) as it would always match itself
        for i in range(1, len(segments)):
            if head == segments[i]:
                return True
                
        return False