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
    Represents a food item in the game.
    
    Food items are generated at random positions within the game area
    and are consumed by the snake when it collides with them.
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

    def generate_food(self, bounds: Tuple[int, int], snake_segments: list) -> None:
        """
        Generate a new food item at a random position.
        
        The food will be placed at a position that does not overlap
        with any snake segments.
        
        Args:
            bounds: A tuple (width, height) representing the game area dimensions
            snake_segments: A list of tuples representing the snake's segments
        """
        if not snake_segments:
            # If no snake segments, place food anywhere
            width, height = bounds
            self._position = (
                random.randint(0, (width // self._segment_size) - 1) * self._segment_size,
                random.randint(0, (height // self._segment_size) - 1) * self._segment_size
            )
            self._generated = True
            return
            
        # Keep generating until we find a non-overlapping position
        width, height = bounds
        max_x = width // self._segment_size - 1
        max_y = height // self._segment_size - 1
        
        while True:
            # Generate random position
            x = random.randint(0, max_x) * self._segment_size
            y = random.randint(0, max_y) * self._segment_size
            new_position = (x, y)
            
            # Check if this position overlaps with any snake segment
            if new_position not in snake_segments:
                self._position = new_position
                self._generated = True
                break

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food item
        """
        return self._position

    @property
    def generated(self) -> bool:
        """
        Check if food has been generated.
        
        Returns:
            True if food has been generated, False otherwise
        """
        return self._generated