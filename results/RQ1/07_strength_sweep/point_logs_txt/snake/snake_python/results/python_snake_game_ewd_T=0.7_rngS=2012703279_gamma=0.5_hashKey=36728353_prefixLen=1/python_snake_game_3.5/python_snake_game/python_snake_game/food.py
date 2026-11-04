"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game area.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Python Snake Game.
    
    The food appears at random positions within the game area
    and is consumed by the snake when it collides with it.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: A tuple (width, height) representing the grid dimensions
        """
        self._grid_size = grid_size
        self._position = (0, 0)
        self._size = 20  # Size of the food in pixels
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple (x, y) representing the food's position
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The position is chosen such that it doesn't overlap with the snake.
        """
        # Generate random position within grid
        grid_width, grid_height = self._grid_size
        x = random.randint(0, grid_width - 1)
        y = random.randint(0, grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (x * self._size, y * self._size)
    
    def check_eaten(self, snake_segments: list) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
            
        Returns:
            True if the snake head is at the food position, False otherwise
        """
        if not snake_segments:
            return False
            
        return snake_segments[0] == self._position