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
    Represents the food item in the Snake game.
    
    The food is randomly positioned within the game area and
    can be consumed by the snake to grow.
    """

    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generated = False

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position

    def generate_food(self, bounds: Tuple[int, int], snake_segments: list) -> None:
        """
        Generate food at a random position within the game area.
        
        The food will not be generated on top of any snake segment.
        
        Args:
            bounds: The game area dimensions (width, height)
            snake_segments: List of current snake segment positions
        """
        if not self._generated:
            width, height = bounds
            
            # Keep generating until we find a valid position
            while True:
                # Generate random position
                x = random.randint(0, (width // self._segment_size) - 1) * self._segment_size
                y = random.randint(0, (height // self._segment_size) - 1) * self._segment_size
                
                # Check if position overlaps with snake
                if (x, y) not in snake_segments:
                    self._position = (x, y)
                    self._generated = True
                    break

    def reset(self) -> None:
        """
        Reset the food state to ungenerated.
        
        This allows the food to be regenerated in a new location.
        """
        self._generated = False