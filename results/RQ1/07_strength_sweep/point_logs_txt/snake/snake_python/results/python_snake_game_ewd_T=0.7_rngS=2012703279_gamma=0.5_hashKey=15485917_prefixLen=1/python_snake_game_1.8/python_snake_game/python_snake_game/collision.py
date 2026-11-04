"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as collisions with food,
    boundaries, and the snake's own body.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size

    def check_collision_with_food(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if the snake head and food positions match, False otherwise
        """
        return snake_head == food_position

    def check_collision_with_boundaries(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: The current position of the snake's head
            
        Returns:
            True if the head position is outside the game boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width * self._segment_size or 
                head_y < 0 or head_y >= self._grid_height * self._segment_size)

    def check_collision_with_self(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: A list of tuples representing all snake segments
            
        Returns:
            True if the snake's head collides with any body segment, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment (excluding head itself)
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False