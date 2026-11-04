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
    
    Provides methods to check for collisions between the snake's head
    and various game elements like food, boundaries, and itself.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20):
        """
        Initialize a new Collision instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int],
                       boundary_collision: bool = True) -> dict:
        """
        Check for collisions between snake and game elements.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: List of all snake segment positions
            food_position: The current food position
            boundary_collision: Whether to check for boundary collisions
            
        Returns:
            Dictionary containing collision status for different elements
        """
        # Initialize collision results
        collisions = {
            'boundary': False,
            'self': False,
            'food': False
        }
        
        # Check boundary collision
        if boundary_collision:
            head_x, head_y = snake_head
            if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
                head_y < 0 or head_y >= self.grid_height * self.segment_size):
                collisions['boundary'] = True
        
        # Check self collision (excluding head)
        if snake_head in snake_segments[1:]:
            collisions['self'] = True
        
        # Check food collision
        if snake_head == food_position:
            collisions['food'] = True
            
        return collisions