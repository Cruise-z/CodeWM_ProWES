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
    
    The food is a collectible item that the snake can eat to grow
    and increase its score. It appears at random positions within
    the game boundaries.
    """

    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten: bool = True

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food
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

    def generate_food(self, boundaries: Tuple[int, int]) -> None:
        """
        Generate new food at a random position within the game boundaries.
        
        Args:
            boundaries: The width and height of the game area as (width, height)
        """
        width, height = boundaries
        
        # Generate random position that aligns with grid
        max_x = (width // self._segment_size) - 1
        max_y = (height // self._segment_size) - 1
        
        rand_x = random.randint(0, max_x)
        rand_y = random.randint(0, max_y)
        
        self._position = (rand_x * self._segment_size, rand_y * self._segment_size)
        self._is_eaten = False

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method should be called when the snake eats the food.
        """
        self._is_eaten = True