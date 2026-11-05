"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-food, snake-boundary, and snake-self collisions.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: The number of columns in the game grid
            grid_height: The number of rows in the game grid
            segment_size: The width and height of each grid cell
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
    def check_food_collision(self, snake_segments: List[Tuple[int, int]], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_segments: List of snake segment positions
            food_position: Position of the food
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        if not snake_segments:
            return False
            
        head_position = snake_segments[0]
        return head_position == food_position
        
    def check_boundary_collision(self, snake_segments: List[Tuple[int, int]], 
                               window_width: int, window_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_segments: List of snake segment positions
            window_width: Width of the game window
            window_height: Height of the game window
            
        Returns:
            True if the snake collides with the boundary, False otherwise
        """
        if not snake_segments:
            return False
            
        head_x, head_y = snake_segments[0]
        
        # Check if head is outside the window boundaries
        return (head_x < 0 or head_x >= window_width or 
                head_y < 0 or head_y >= window_height)
                
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of snake segment positions
            
        Returns:
            True if the snake collides with itself, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head_position = snake_segments[0]
        
        # Check if head collides with any other segment (excluding tail)
        for segment in snake_segments[1:]:
            if segment == head_position:
                return True
        return False