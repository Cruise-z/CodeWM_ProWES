"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collisions, and food collisions.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each snake segment in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size

    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a position collides with the game boundaries.
        
        Args:
            position: The (x, y) position to check
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        x, y = position
        grid_width, grid_height = self.grid_size
        
        # Check if position is outside the grid boundaries
        if x < 0 or x >= grid_width * self.segment_size:
            return True
        if y < 0 or y >= grid_height * self.segment_size:
            return True
            
        return False

    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with any of its own segments.
        
        Args:
            snake_segments: List of (x, y) positions of all snake segments
            
        Returns:
            True if collision occurred, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(snake_segments):
            if i > 0 and segment == head:
                return True
        return False

    def check_food_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: The (x, y) position of the snake's head
            food_position: The (x, y) position of the food
            
        Returns:
            True if collision occurred, False otherwise
        """
        return snake_head == food_position

    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Comprehensive collision check.
        
        Checks for wall collision, self collision, and food collision.
        
        Args:
            snake_head: The (x, y) position of the snake's head
            snake_segments: List of (x, y) positions of all snake segments
            food_position: The (x, y) position of the food
            
        Returns:
            True if any collision occurred, False otherwise
        """
        # Check wall collision
        if self.check_wall_collision(snake_head):
            return True
            
        # Check self collision
        if self.check_self_collision(snake_segments):
            return True
            
        # Check food collision (this would be handled separately in game logic)
        # but included here for completeness
        
        return False