"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food is a drawable item that the snake can eat to grow longer.
    It generates new positions randomly within the game boundaries.
    """

    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the (x, y) position of the food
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
        Generate a new food position within the game boundaries.
        
        Args:
            boundaries: A tuple (width, height) representing the game area
        """
        width, height = boundaries
        
        # Generate random position that aligns with grid
        max_x = (width // self._segment_size) - 1
        max_y = (height // self._segment_size) - 1
        
        x = random.randint(0, max_x) * self._segment_size
        y = random.randint(0, max_y) * self._segment_size
        
        self._position = (x, y)
        self._is_eaten = False

    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This method is called when the snake eats the food.
        """
        self._is_eaten = True