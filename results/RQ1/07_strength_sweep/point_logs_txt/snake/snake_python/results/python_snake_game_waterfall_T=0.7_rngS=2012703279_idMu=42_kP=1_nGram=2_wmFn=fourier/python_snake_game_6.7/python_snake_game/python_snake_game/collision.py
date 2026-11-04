"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from pygame import Vector2


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_collision(snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head.
            food_position: The (x, y) coordinates of the food item.
            
        Returns:
            True if the snake head and food position are the same, False otherwise.
        """
        return snake_head == food_position
    
    @staticmethod
    def check_boundary_collision(snake_head: Tuple[int, int], 
                                grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the game boundaries.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head.
            grid_size: The dimensions of the game grid (width, height).
            
        Returns:
            True if the snake head is outside the grid boundaries, False otherwise.
        """
        head_x, head_y = snake_head
        grid_width, grid_height = grid_size
        
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)