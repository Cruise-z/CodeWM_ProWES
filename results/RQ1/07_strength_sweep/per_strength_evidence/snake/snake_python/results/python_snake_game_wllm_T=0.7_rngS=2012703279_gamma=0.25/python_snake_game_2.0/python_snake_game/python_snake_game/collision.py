"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple


class Collision:
    """Handles collision detection logic for the game."""
    
    @staticmethod
    def check_wall_collision(position: Tuple[int, int], grid_width: int, grid_height: int) -> bool:
        """
        Check if a position collides with the game boundaries.
        
        Args:
            position: Tuple (x, y) representing the position to check.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            True if collision with wall occurs, False otherwise.
        """
        x, y = position
        return x < 0 or x >= grid_width or y < 0 or y >= grid_height
    
    @staticmethod
    def check_snake_collision(snake_head: Tuple[int, int], snake_segments: list) -> bool:
        """
        Check if the snake head collides with any part of the snake body.
        
        Args:
            snake_head: Tuple (x, y) representing the snake's head position.
            snake_segments: List of tuples representing all snake segments.
            
        Returns:
            True if collision with snake body occurs, False otherwise.
        """
        # Check if head collides with any segment except the head itself
        return snake_head in snake_segments[1:]
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the food.
        
        Args:
            snake_head: Tuple (x, y) representing the snake's head position.
            food_position: Tuple (x, y) representing the food position.
            
        Returns:
            True if collision with food occurs, False otherwise.
        """
        return snake_head == food_position