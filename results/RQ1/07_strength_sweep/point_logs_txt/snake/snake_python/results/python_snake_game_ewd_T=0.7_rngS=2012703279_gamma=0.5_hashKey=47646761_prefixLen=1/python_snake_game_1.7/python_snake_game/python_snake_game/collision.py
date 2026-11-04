"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    Provides methods to check collisions between the snake's head and various
    game elements including boundaries, self, and food.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen (default: 800)
            screen_height: The height of the game screen (default: 600)
            grid_size: The size of the grid cells (default: 20)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
    
    def check_boundary_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            
        Returns:
            True if the head is outside the game boundaries, False otherwise
        """
        x, y = head_position
        
        # Check if head is outside the screen boundaries
        if x < 0 or x >= self.screen_width or y < 0 or y >= self.screen_height:
            return True
            
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: list) -> bool:
        """
        Check if the snake's head has collided with any of its own segments.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            segments: List of (x, y) coordinates for all snake segments
            
        Returns:
            True if the head collides with any segment, False otherwise
        """
        # Check if head position matches any segment position (excluding head itself)
        for i, segment in enumerate(segments):
            if i > 0 and segment == head_position:
                return True
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if the head is at the same position as the food, False otherwise
        """
        return head_position == food_position