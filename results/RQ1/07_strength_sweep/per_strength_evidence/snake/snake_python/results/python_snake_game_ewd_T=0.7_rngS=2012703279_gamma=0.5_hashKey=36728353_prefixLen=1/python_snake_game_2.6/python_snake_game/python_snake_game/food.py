"""
Food generation implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the game.
    
    The food is randomly placed within the game boundaries and
    can be eaten by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions and segment size.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        self._position = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food's position
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen such that it doesn't overlap
        with the snake's current segments.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self._position = (x * self._segment_size, y * self._segment_size)
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a non-colliding position
        while True:
            self._generate_food()
            
            # Check if the new position collides with any snake segment
            if self._position not in snake_segments:
                break
    
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representing the food's area.
        
        Returns:
            pygame.Rect object representing the food's area
        """
        x, y = self._position
        return pygame.Rect(x, y, self._segment_size, self._segment_size)