"""
Food generation module for the Python Snake Game.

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
            A tuple representing the x, y coordinates of the food
        """
        return self._position

    def generate_food(self, bounds: Tuple[int, int], snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with the snake.
        
        Args:
            bounds: A tuple representing the game area dimensions (width, height)
            snake_segments: A list of tuples representing the snake's segments
        """
        width, height = bounds
        
        # Keep generating until we find a position not occupied by the snake
        while True:
            # Generate random position within bounds
            x = random.randint(0, (width // self._segment_size) - 1) * self._segment_size
            y = random.randint(0, (height // self._segment_size) - 1) * self._segment_size
            
            # Check if this position overlaps with any snake segment
            if (x, y) not in snake_segments:
                self._position = (x, y)
                self._generated = True
                break