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
    that can occur during gameplay, such as snake-self collision,
    food collection, and boundary crossing.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with game grid parameters.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
    
    def check_collision_with_self(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
            
        Returns:
            True if the head has collided with any body segment, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False
    
    def check_collision_with_boundary(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the game boundaries.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            
        Returns:
            True if the head is outside the game boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_width * self._segment_size or
            head_y < 0 or head_y >= self._grid_height * self._segment_size):
            return True
            
        return False
    
    def check_food_collection(self, snake_head: Tuple[int, int], 
                             food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has collected the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position