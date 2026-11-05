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
            snake: The Snake instance to check
            food: The Food instance to check against
            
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
            snake: The Snake instance to check
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        # Check if the snake's head collides with any of its body segments
        head = snake.head
        segments = snake.segments
        
        # Skip the head when checking for collisions with body segments
        for i, segment in enumerate(segments):
            if i == 0:
                continue  # Skip head
            if head == segment:
                return True
        return False
    
    @staticmethod
    def check_collision_with_walls(snake: Snake, 
                                 grid_width: int, 
                                 grid_height: int) -> bool:
        """
        Check if the snake has collided with the walls of the game grid.
        
        Args:
            snake: The Snake instance to check
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
            
        Returns:
            True if the snake's head is outside the bounds of the grid,
            False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        if head_x < 0 or head_x >= grid_width:
            return True
        if head_y < 0 or head_y >= grid_height:
            return True
            
        return False