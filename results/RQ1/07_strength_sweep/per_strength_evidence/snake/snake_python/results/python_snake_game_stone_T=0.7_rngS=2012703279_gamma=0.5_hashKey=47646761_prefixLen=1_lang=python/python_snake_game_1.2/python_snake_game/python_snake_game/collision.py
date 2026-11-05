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
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collisions, and food collisions.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
    
    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with the game boundaries.
        
        Args:
            position: The position to check (x, y)
            
        Returns:
            True if the position is outside the grid boundaries, False otherwise
        """
        x, y = position
        width, height = self._grid_size
        
        return x < 0 or x >= width or y < 0 or y >= height
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_segments: list) -> bool:
        """
        Check if the snake's head collides with any part of its body.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            snake_segments: List of tuples representing all snake segments (x, y)
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        # Exclude the head from the collision check
        body_segments = snake_segments[1:]
        
        return snake_head in body_segments
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: list, 
                       food_position: Tuple[int, int]) -> bool:
        """
        Perform all collision checks for the current game state.
        
        This method combines wall collision, self collision, and food collision
        checks to determine if the game should end or if food should be eaten.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            snake_segments: List of tuples representing all snake segments (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if any collision occurred (wall or self), False otherwise
        """
        # Check wall collision
        if self.check_wall_collision(snake_head):
            return True
            
        # Check self collision
        if self.check_self_collision(snake_head, snake_segments):
            return True
            
        return False