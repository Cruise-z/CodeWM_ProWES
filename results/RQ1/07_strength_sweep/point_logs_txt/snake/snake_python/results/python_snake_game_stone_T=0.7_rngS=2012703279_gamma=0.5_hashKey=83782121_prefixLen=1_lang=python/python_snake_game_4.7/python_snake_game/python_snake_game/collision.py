"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check if the snake has collided with
    food or with itself.
    """

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        if food.is_eaten:
            return False
            
        return snake.head == food.position

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        A collision occurs when the snake's head occupies the same position
        as any of its body segments.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        # Get all positions where collision might occur (body segments excluding head)
        collision_positions = snake.get_collision_positions()
        
        # Check if the snake's head is at any of these positions
        return snake.head in collision_positions