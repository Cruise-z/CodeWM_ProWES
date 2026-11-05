"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that occur during gameplay, such as snake-food collisions and
    snake-boundary collisions.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size

    def check_collision(self, snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake_segments: List of current snake segment positions
            food_position: Current position of the food
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        if not snake_segments:
            return False
            
        head_position = snake_segments[0]
        return head_position == food_position

    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake_head: Position of the snake's head
            
        Returns:
            True if head collides with boundary, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_width * self._segment_size or
            head_y < 0 or head_y >= self._grid_height * self._segment_size):
            return True
            
        return False

    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of current snake segment positions
            
        Returns:
            True if snake head collides with any part of its body, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        head_position = snake_segments[0]
        
        # Check if head position matches any body segment position (excluding head)
        for segment in snake_segments[1:]:
            if head_position == segment:
                return True
                
        return False