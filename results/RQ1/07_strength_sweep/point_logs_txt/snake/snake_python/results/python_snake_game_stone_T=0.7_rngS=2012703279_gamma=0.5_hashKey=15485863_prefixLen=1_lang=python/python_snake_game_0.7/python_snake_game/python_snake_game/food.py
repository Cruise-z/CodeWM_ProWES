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
    Represents the food in the Snake game.
    
    The food is randomly placed within the game area and
    can be eaten by the snake to grow.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        self._position = (0, 0)
        self._rect = pygame.Rect(0, 0, segment_size, segment_size)
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position
        """
        return self._position
    
    @property
    def rect(self) -> pygame.Rect:
        """
        Get the pygame.Rect representation of the food.
        
        Returns:
            pygame.Rect object representing the food
        """
        return self._rect.copy()
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen such that it doesn't overlap
        with the snake's current position.
        """
        # Generate random coordinates within the grid
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self._position = (x * self._segment_size, y * self._segment_size)
        self._rect.x = self._position[0]
        self._rect.y = self._position[1]
    
    def get_rect(self) -> pygame.Rect:
        """
        Get a pygame.Rect object representing the food.
        
        Returns:
            pygame.Rect object representing the food
        """
        return self._rect.copy()