"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles various collision
checks including wall collisions, self-collisions, and food collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay such as wall collisions, self-collisions,
    and food collisions.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each snake segment in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the walls.
        
        Args:
            head_position: The current position of the snake's head
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        grid_width, grid_height = self._grid_size
        
        # Check if head position is outside the grid boundaries
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return True
            
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            head_position: The current position of the snake's head
            segments: List of all snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip the head when checking for self-collision
        for i, segment in enumerate(segments):
            if i == 0:
                continue  # Skip head
            if segment == head_position:
                return True
                
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position