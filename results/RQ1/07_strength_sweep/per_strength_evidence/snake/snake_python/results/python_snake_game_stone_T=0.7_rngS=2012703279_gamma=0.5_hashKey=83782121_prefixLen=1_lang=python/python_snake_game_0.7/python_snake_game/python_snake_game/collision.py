"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    that occur during gameplay, including wall collisions, self-collisions,
    and food collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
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
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
            head_y < 0 or head_y >= self.grid_height * self.segment_size):
            return True
        
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            segments: List of all snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip checking the head against itself
        for i, segment in enumerate(segments):
            if i == 0:
                continue
            if segment == head_position:
                return True
        
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with food.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position