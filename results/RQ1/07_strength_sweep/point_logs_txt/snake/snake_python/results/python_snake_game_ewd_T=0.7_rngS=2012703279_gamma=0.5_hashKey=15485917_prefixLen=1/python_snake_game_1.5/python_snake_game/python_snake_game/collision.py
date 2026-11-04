"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """

    @staticmethod
    def check_collision(snake: Snake, food: Food, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with itself, boundaries, or food.
        
        Args:
            snake: The Snake instance to check collisions for
            food: The Food instance to check collisions with
            boundaries: A tuple (width, height) representing the game area
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check if snake collided with boundaries or itself
        if snake.check_collision(boundaries):
            return True
            
        # Check if snake ate the food
        if not food.is_eaten and snake.head == food.position:
            food.consume()
            return True
            
        return False