"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_wall_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check for collisions
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            
        Returns:
            True if the snake's head has hit a wall, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside game boundaries
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
            
        return False
        
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for collisions
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        return snake.check_self_collision()
        
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check for collisions
            food: The Food object to check for collisions
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        food_x, food_y = food.get_position()
        
        return head_x == food_x and head_y == food_y