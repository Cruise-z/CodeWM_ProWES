"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game grid parameters.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
            segment_size: Size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
    
    def check_collision(self, snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake_segments: List of (x, y) coordinates representing snake segments
            food_position: (x, y) coordinate of the food item
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        # Check if snake head touches food
        return snake_segments[0] == food_position
    
    def check_boundary_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has hit any boundary of the game grid.
        
        Args:
            head_position: (x, y) coordinate of the snake's head
            
        Returns:
            True if the head is outside the grid boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width * self._segment_size or
                head_y < 0 or head_y >= self._grid_height * self._segment_size)
    
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of (x, y) coordinates representing snake segments
            
        Returns:
            True if the snake's head collides with any of its body segments, False otherwise
        """
        # Check if head collides with any body segment (excluding the head itself)
        head = snake_segments[0]
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False