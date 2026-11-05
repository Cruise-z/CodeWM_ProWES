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
    
    Food items are generated at random positions and can be consumed
    by the snake to grow longer and increase score.
    """
    
    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._is_eaten = True
    
    def generate_food(self, screen_width: int, screen_height: int, 
                     snake_segments: list) -> None:
        """
        Generate a new food item at a random position.
        
        The food will not be placed on top of the snake.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            # Generate random position within screen bounds
            x = random.randint(0, (screen_width // self.segment_size) - 1)
            y = random.randint(0, (screen_height // self.segment_size) - 1)
            
            # Convert to pixel coordinates
            self.position = (x * self.segment_size, y * self.segment_size)
            
            # Check if this position is already occupied by snake
            if self.position not in snake_segments:
                break
                
        self._is_eaten = False
    
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
    
    def consume(self) -> None:
        """
        Mark the food as consumed.
        """
        self._is_eaten = True