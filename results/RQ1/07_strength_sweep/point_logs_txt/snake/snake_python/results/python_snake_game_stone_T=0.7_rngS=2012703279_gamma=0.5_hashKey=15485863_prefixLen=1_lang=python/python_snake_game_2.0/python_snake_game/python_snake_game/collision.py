"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake Game.
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collisions, and food collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The width and height of each grid segment
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
    
    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with the game boundaries.
        
        Args:
            position: The (x, y) position to check
            
        Returns:
            True if the position is outside the game boundaries, False otherwise
        """
        x, y = position
        
        # Check if position is outside the grid boundaries
        if x < 0 or x >= self._grid_width * self._segment_size:
            return True
        if y < 0 or y >= self._grid_height * self._segment_size:
            return True
            
        return False
    
    def check_self_collision(self, snake_body: list) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_body: List of tuples representing snake body segments
            
        Returns:
            True if the snake's head collides with any part of its body, False otherwise
        """
        # Get the head position
        head = snake_body[0]
        
        # Check if head collides with any body segment (excluding head itself)
        for segment in snake_body[1:]:
            if head == segment:
                return True
                
        return False
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: The (x, y) position of the snake's head
            food_position: The (x, y) position of the food
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        return snake_head == food_position