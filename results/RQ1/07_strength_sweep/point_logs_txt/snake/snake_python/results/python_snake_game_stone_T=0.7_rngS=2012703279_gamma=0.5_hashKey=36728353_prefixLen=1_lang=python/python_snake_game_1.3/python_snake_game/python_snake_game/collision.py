"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with itself or the boundaries.
        
        Args:
            snake: The Snake object to check for collisions
            food: The Food object for potential snake-food collision
            bounds: Tuple of (width, height) representing game area dimensions
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check if snake collided with itself or boundaries
        if snake.check_collision(bounds):
            return True
            
        # Check if snake ate the food
        if snake.head == food.position:
            return True
            
        return False
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check
            food: The Food object to check
            
        Returns:
            True if snake head and food position match, False otherwise
        """
        return snake.head == food.position