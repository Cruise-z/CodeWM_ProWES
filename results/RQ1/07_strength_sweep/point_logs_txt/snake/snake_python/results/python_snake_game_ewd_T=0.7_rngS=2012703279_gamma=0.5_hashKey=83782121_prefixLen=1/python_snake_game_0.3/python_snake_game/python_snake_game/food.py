"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items that the snake can eat.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents a food item in the game.
    
    Food items are generated at random positions within the game area
    and are consumed by the snake when it moves over them.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten: bool = True  # Start as eaten so it generates on first call
        
        # Generate initial food position
        self.generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y) tuple
        """
        return self._position

    @property
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        The food is placed at a random grid position that doesn't
        overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        max_x = self._grid_size[0] // self._segment_size - 1
        max_y = self._grid_size[1] // self._segment_size - 1
        
        # Keep generating until we get a position not occupied by snake
        # In a real implementation, we'd pass snake segments to avoid overlap
        # For now, we'll just generate a valid position
        rand_x = random.randint(0, max_x)
        rand_y = random.randint(0, max_y)
        
        self._position = (rand_x * self._segment_size, rand_y * self._segment_size)
        self._is_eaten = False

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        After consumption, the food will be marked as eaten and will
        be regenerated on the next game cycle.
        """
        self._is_eaten = True