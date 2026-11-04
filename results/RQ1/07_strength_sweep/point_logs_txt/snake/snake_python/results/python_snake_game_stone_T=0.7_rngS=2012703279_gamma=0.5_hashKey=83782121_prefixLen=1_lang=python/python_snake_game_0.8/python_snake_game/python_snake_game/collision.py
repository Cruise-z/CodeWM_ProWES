"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    that occur during gameplay, such as snake-self collisions, food
    consumption, and boundary violations.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
    
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments
            
        Returns:
            True if the snake's head collides with any part of its body, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any body segment (excluding head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or 
            head_x >= self.grid_width * self.segment_size or 
            head_y < 0 or 
            head_y >= self.grid_height * self.segment_size):
            return True
        return False
    
    def check_food_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food item
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position