"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake and various game elements such as walls, itself, and food.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check for collisions between the snake
    and game boundaries, the snake and itself, and the snake and food.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            head_position: The current position of the snake's head
            
        Returns:
            True if the head is outside the game boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
                head_y < 0 or head_y >= self.grid_height * self.segment_size):
            return True
        
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: list) -> bool:
        """
        Check if the snake's head has collided with any part of its body.
        
        Args:
            head_position: The current position of the snake's head
            segments: List of all snake segments positions
            
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        # Skip the first segment (head) when checking for collisions
        for segment in segments[1:]:
            if head_position == segment:
                return True
        
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if the head is at the same position as the food, False otherwise
        """
        return head_position == food_position