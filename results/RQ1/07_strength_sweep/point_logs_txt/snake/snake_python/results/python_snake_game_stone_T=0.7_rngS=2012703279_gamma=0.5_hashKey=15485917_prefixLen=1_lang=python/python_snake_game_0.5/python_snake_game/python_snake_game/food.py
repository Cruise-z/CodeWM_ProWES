"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food entity in the game.
    
    The food is a collectible item that the snake can eat to grow longer.
    It is randomly positioned within the game boundaries.
    """

    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten so it generates on first call

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food
        """
        return self._position

    def generate_food(self, boundaries: Tuple[int, int], 
                     snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with snake.
        
        Args:
            boundaries: The width and height of the game area as (width, height)
            snake_segments: List of tuples representing snake segment positions
        """
        width, height = boundaries
        
        # Keep generating until we find a position not occupied by snake
        while True:
            # Generate random position within boundaries
            x = random.randint(0, (width // self._segment_size) - 1) * self._segment_size
            y = random.randint(0, (height // self._segment_size) - 1) * self._segment_size
            
            # Check if this position overlaps with any snake segment
            if (x, y) not in snake_segments:
                self._position = (x, y)
                self._is_eaten = False
                break

    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True