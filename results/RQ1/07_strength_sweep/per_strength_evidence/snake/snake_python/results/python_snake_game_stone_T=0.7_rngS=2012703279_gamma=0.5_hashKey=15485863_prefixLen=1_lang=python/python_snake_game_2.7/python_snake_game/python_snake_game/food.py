"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game area.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is a single item that appears randomly on the game board
    and is consumed by the snake to grow.
    """
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the Food with a default segment size.
        
        Args:
            segment_size: The width and height of each game segment
        """
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten to trigger generation
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position
    
    def generate_food(self, screen_width: int, screen_height: int) -> None:
        """
        Generate new food at a random position on the screen.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        # Calculate maximum valid positions (accounting for segment size)
        max_x = screen_width // self._segment_size - 1
        max_y = screen_height // self._segment_size - 1
        
        # Generate random position
        random_x = random.randint(0, max_x)
        random_y = random.randint(0, max_y)
        
        # Set position (multiply by segment size to get actual pixel position)
        self._position = (random_x * self._segment_size, random_y * self._segment_size)
        self._is_eaten = False
    
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
    
    def mark_eaten(self) -> None:
        """
        Mark the food as eaten.
        
        This should be called when the snake consumes the food.
        """
        self._is_eaten = True