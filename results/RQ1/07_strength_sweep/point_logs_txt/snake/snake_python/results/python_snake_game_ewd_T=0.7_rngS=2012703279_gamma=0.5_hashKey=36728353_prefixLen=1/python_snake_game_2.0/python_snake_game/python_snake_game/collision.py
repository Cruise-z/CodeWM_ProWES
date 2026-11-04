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
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including boundary collisions,
    self-collisions, and food collisions.
    """
    
    def __init__(self, grid_size: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with grid dimensions.
        
        Args:
            grid_size: A tuple representing the (width, height) of the game grid
            segment_size: The size of each grid segment in pixels
        """
        self._grid_width, self._grid_height = grid_size
        self._segment_size = segment_size
    
    def check_boundary_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position is outside the game boundaries.
        
        Args:
            position: A tuple representing the (x, y) coordinates to check
            
        Returns:
            True if the position is outside the grid boundaries, False otherwise
        """
        x, y = position
        
        # Check if position is outside the grid bounds
        if (x < 0 or x >= self._grid_width * self._segment_size or
            y < 0 or y >= self._grid_height * self._segment_size):
            return True
        return False
    
    def check_self_collision(self, snake_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_positions: A list of tuples representing the snake's segment positions
            
        Returns:
            True if the head has collided with any body segment, False otherwise
        """
        if not snake_positions:
            return False
            
        head = snake_positions[0]
        # Check if head position matches any body segment position
        for segment in snake_positions[1:]:
            if segment == head:
                return True
        return False
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: A tuple representing the snake's head position
            food_position: A tuple representing the food's position
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position