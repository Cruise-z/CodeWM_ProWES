"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Python Snake Game.
    
    This class provides methods to check for various types of collisions
    including snake-food, snake-boundary, and snake-self collisions.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), segment_size: int = 20) -> None:
        """
        Initialize the collision detector with grid dimensions and segment size.
        
        Args:
            grid_size: The number of cells in the grid (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size

    def check_food_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if the snake head overlaps with the food position, False otherwise
        """
        return snake_head == food_position

    def check_boundary_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position is outside the game boundaries.
        
        Args:
            position: The (x, y) coordinates to check
            
        Returns:
            True if the position is outside the grid boundaries, False otherwise
        """
        x, y = position
        grid_width, grid_height = self._grid_size
        
        # Check if position is outside the grid bounds
        if x < 0 or x >= grid_width * self._segment_size:
            return True
        if y < 0 or y >= grid_height * self._segment_size:
            return True
            
        return False

    def check_self_collision(self, snake_segments: list) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of (x, y) coordinates representing snake segments
            
        Returns:
            True if the head collides with any other segment, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any other segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False