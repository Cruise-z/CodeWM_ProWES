"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles checking for
collisions between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check if the snake has collided with
    food, itself, or the boundaries of the game grid.
    """
    
    @staticmethod
    def check_collision_with_food(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object representing the snake in the game
            food: The Food object representing the food item
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return snake.head == food.position
    
    @staticmethod
    def check_collision_with_self(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object representing the snake in the game
            
        Returns:
            True if the snake's head has collided with any of its own segments,
            False otherwise
        """
        # Check if the head position matches any segment position
        head = snake.head
        segments = snake.segments
        
        # Skip the first segment (head) as it will always match itself
        for segment in segments[1:]:
            if head == segment:
                return True
        return False
    
    @staticmethod
    def check_collision_with_walls(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the walls of the game grid.
        
        Args:
            snake: The Snake object representing the snake in the game
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
            
        Returns:
            True if the snake's head is outside the bounds of the grid,
            False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
        return False