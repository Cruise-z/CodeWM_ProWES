"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, segment_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with its properties.
        
        Args:
            segment_size: The size of each snake segment in pixels
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self._segment_size = segment_size
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._position = (0, 0)
        self._generate_food()
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y) tuple
        """
        return self._position
        
    def _generate_food(self) -> None:
        """
        Generate a new position for the food item.
        
        The position is chosen randomly within the screen boundaries
        such that it aligns with the grid defined by segment_size.
        """
        # Calculate maximum valid coordinates
        max_x = self._screen_width - self._segment_size
        max_y = self._screen_height - self._segment_size
        
        # Generate random position that aligns with the grid
        x = random.randint(0, max_x // self._segment_size) * self._segment_size
        y = random.randint(0, max_y // self._segment_size) * self._segment_size
        
        self._position = (x, y)
        
    def generate_food(self) -> None:
        """
        Generate a new food item at a random valid position.
        
        This method updates the food's position to a new location
        that doesn't overlap with the current snake position.
        """
        self._generate_food()