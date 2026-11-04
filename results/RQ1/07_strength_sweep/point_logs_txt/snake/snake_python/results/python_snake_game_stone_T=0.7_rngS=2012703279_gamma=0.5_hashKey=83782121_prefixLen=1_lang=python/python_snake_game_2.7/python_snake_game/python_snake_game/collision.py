"""
Collision detection module for the Python Snake Game.

This module implements the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check if the snake has collided
    with food or with itself.
    """

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return snake.head == food.get_position()
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        A collision occurs when the snake's head occupies the same
        position as any of its body segments.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        # Get the snake's head position
        head = snake.head
        
        # Check if head position matches any body segment (excluding the head itself)
        for segment in snake.segments[1:]:
            if head == segment:
                return True
                
        return False