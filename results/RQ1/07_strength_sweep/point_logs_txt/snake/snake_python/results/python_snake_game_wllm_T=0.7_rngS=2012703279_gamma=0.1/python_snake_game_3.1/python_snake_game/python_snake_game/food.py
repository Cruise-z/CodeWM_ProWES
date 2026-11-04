"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game board and
    is consumed by the snake when it collides with it.
    """
    
    def __init__(self, segment_size: int = 20, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the food with default properties.
        
        Args:
            segment_size: The size of each snake segment in pixels
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self._generate_new_position()
    
    def _generate_new_position(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen such that it aligns with the grid
        defined by segment_size and doesn't overlap with the current snake position.
        """
        # Calculate maximum valid positions considering screen boundaries
        max_x = (self.screen_width // self.segment_size) - 1
        max_y = (self.screen_height // self.segment_size) - 1
        
        # Generate random position within valid range
        self.position = (
            random.randint(0, max_x) * self.segment_size,
            random.randint(0, max_y) * self.segment_size
        )
    
    def generate_food(self, snake_segments: list) -> Tuple[int, int]:
        """
        Generate new food position that doesn't overlap with snake segments.
        
        Args:
            snake_segments: List of current snake segment positions
            
        Returns:
            The new food position as (x, y) tuple
        """
        # Keep generating new positions until we find one not occupied by snake
        while True:
            self._generate_new_position()
            if self.position not in snake_segments:
                break
        
        return self.position
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food
        """
        return self.position