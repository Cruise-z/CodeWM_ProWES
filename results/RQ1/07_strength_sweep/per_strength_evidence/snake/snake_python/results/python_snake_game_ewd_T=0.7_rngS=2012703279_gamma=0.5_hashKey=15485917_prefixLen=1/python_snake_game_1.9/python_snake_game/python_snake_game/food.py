"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Food with screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            segment_size: Size of each snake segment (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            (x, y) tuple representing the food position
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new food position at a random location on the screen.
        
        The food position is guaranteed to be within screen boundaries
        and aligned to the grid defined by segment_size.
        """
        # Calculate maximum valid coordinates
        max_x = (self._screen_width // self._segment_size) - 1
        max_y = (self._screen_height // self._segment_size) - 1
        
        # Generate random coordinates
        x = random.randint(0, max_x)
        y = random.randint(0, max_y)
        
        # Convert to pixel coordinates
        self._position = (x * self._segment_size, y * self._segment_size)
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        on the game screen.
        """
        self._generate_food()
    
    def reset(self, screen_width: int, screen_height: int) -> None:
        """
        Reset the food with new screen dimensions.
        
        Args:
            screen_width: New width of the game screen
            screen_height: New height of the game screen
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._generate_food()