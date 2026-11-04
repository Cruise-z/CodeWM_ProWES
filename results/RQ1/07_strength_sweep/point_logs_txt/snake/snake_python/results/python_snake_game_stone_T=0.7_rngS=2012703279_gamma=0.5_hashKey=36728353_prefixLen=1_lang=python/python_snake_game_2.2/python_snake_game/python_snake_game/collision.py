"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic including wall collisions, self-collisions, and food collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection for the snake game."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize collision detector with grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
    
    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a position collides with the game boundaries.
        
        Args:
            position: The (x, y) position to check
            
        Returns:
            True if position is outside the grid boundaries, False otherwise
        """
        x, y = position
        width, height = self._grid_size
        return x < 0 or x >= width or y < 0 or y >= height
    
    def check_self_collision(self, snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_body: List of (x, y) tuples representing snake body positions
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        if len(snake_body) <= 1:
            return False
            
        head = snake_body[0]
        # Check if head collides with any body segment (excluding head itself)
        for segment in snake_body[1:]:
            if head == segment:
                return True
        return False
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with food.
        
        Args:
            snake_head: The (x, y) position of the snake's head
            food_position: The (x, y) position of the food
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake_head == food_position
    
    def update_grid_size(self, new_grid_size: Tuple[int, int]) -> None:
        """
        Update the grid size for collision detection.
        
        Args:
            new_grid_size: The new dimensions of the game grid (width, height)
        """
        self._grid_size = new_grid_size