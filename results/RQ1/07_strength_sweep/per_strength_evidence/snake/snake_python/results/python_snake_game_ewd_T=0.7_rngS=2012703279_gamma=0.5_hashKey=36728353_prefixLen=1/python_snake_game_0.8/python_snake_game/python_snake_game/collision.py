"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake Game.
    
    Provides methods to check collisions between the snake and various game elements.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_width: The width of the game grid in segments.
            grid_height: The height of the game grid in segments.
            segment_size: The size of each grid segment in pixels.
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height

    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with the game boundaries.
        
        Args:
            position: The position to check for wall collision.
            
        Returns:
            True if the position is outside the game boundaries, False otherwise.
        """
        x, y = position
        
        # Check if position is outside the grid boundaries
        if x < 0 or x >= self.grid_width * self.segment_size:
            return True
        if y < 0 or y >= self.grid_height * self.segment_size:
            return True
            
        return False

    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_segments: list) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            snake_head: The current position of the snake's head.
            snake_segments: List of all snake segments positions.
            
        Returns:
            True if the head collides with any body segment, False otherwise.
        """
        # Exclude the head from the collision check (it would always collide with itself)
        for segment in snake_segments[1:]:
            if segment == snake_head:
                return True
        return False

    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: The current position of the snake's head.
            food_position: The current position of the food.
            
        Returns:
            True if the head collides with the food, False otherwise.
        """
        return snake_head == food_position