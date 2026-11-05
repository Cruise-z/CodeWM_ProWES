"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    Provides methods to check for collisions between the snake's head
    and various game elements like food, walls, and itself.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or 
            head_x >= self.grid_size[0] or 
            head_y < 0 or 
            head_y >= self.grid_size[1]):
            return True
        
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            segments: List of all snake segments positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip checking the head against itself
        for i, segment in enumerate(segments):
            if i == 0:
                continue  # Skip head segment
            
            # Check if head position matches any body segment
            if head_position == segment:
                return True
        
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position