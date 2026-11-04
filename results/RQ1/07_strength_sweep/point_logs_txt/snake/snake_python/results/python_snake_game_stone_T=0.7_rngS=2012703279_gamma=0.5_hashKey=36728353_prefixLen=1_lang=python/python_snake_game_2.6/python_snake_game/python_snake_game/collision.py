"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements like food, walls, and itself.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the snake game.
    
    This class provides methods to check collisions between the snake,
    food, and game boundaries.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize collision detector with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_size[0] * self._segment_size or
            head_y < 0 or head_y >= self._grid_size[1] * self._segment_size):
            return True
            
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            segments: List of all snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip checking the head against itself
        for i, segment in enumerate(segments):
            if i == 0:  # Skip head
                continue
            if segment == head_position:
                return True
                
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position