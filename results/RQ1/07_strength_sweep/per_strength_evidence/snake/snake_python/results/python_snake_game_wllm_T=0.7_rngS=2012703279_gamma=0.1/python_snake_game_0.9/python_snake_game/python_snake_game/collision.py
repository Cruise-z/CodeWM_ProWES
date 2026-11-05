"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-food, snake-wall, and snake-self collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            food_position: The position of the food (x, y)
            
        Returns:
            True if the snake head and food positions match, False otherwise
        """
        return snake_head == food_position
    
    def check_wall_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the game boundaries.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
            head_y < 0 or head_y >= self.grid_height * self.segment_size):
            return True
        
        return False
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_segments: list[Tuple[int, int]]) -> bool:
        """
        Check if the snake head has collided with any part of its body.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        # Skip the head when checking for self collision
        for i, segment in enumerate(snake_segments):
            if i == 0:
                continue  # Skip head
            if segment == snake_head:
                return True
        return False