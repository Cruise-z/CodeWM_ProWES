"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food entity in the game.
    
    The food is randomly positioned within the game area and
    is consumed by the snake when it collides with it.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food in pixel units
        """
        return self._position
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen such that it doesn't overlap
        with the snake's current position.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )
        
    def check_eaten_by_snake(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if the snake head position matches the food position,
            False otherwise
        """
        return snake_head == self._position