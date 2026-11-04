"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles checking for
collisions between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check if the snake has collided with
    itself, the boundaries, or has consumed food.
    """
    
    @staticmethod
    def check_wall_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has hit any wall boundary.
        
        Args:
            snake: The Snake object to check for collisions
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
            
        Returns:
            True if the snake has hit a wall boundary, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head position is outside the grid boundaries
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
        # Get the position of the snake's head
        head = snake.head
        
        # Check if the head position matches any segment position (excluding the head itself)
        for i, segment in enumerate(snake.segments):
            if i == 0:  # Skip the head
                continue
            if segment == head:
                return True
                
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has consumed the food.
        
        Args:
            snake: The Snake object to check for collisions
            food: The Food object to check against
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        return snake.head == food.position