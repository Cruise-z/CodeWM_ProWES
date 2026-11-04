"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-self collision, food consumption, and boundary collisions.
    """
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with itself or the boundaries.
        
        Args:
            snake: The Snake object to check for collisions.
            food: The Food object to check for consumption.
            grid_size: The dimensions of the game grid (width, height).
            
        Returns:
            True if collision occurred, False otherwise.
        """
        # Check boundary collision
        head_x, head_y = snake.get_head()
        grid_width, grid_height = grid_size
        
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return True
            
        # Check self collision (excluding head)
        body_without_head = snake.get_body()[1:]
        if snake.get_head() in body_without_head:
            return True
            
        return False
    
    @staticmethod
    def check_food_consumption(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has consumed the food.
        
        Args:
            snake: The Snake object to check.
            food: The Food object to check against.
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise.
        """
        return snake.get_head() == food.get_position()