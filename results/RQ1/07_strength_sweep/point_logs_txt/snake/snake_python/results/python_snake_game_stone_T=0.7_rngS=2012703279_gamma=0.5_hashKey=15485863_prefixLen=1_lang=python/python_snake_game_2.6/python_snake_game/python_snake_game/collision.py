"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including boundary collisions,
    self-collisions, and food collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The width and height of each grid segment
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
    
    def check_boundary_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position is outside the game boundaries.
        
        Args:
            position: The (x, y) coordinates to check
            
        Returns:
            True if position is outside boundaries, False otherwise
        """
        x, y = position
        
        # Check if position is outside the grid bounds
        if (x < 0 or x >= self._grid_width * self._segment_size or
            y < 0 or y >= self._grid_height * self._segment_size):
            return True
        
        return False
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if collision occurs, False otherwise
        """
        return snake_head == food_position
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            snake_body: List of (x, y) coordinates representing snake segments
            
        Returns:
            True if collision occurs, False otherwise
        """
        # Skip checking the head against itself
        body_without_head = snake_body[1:]
        return snake_head in body_without_head
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_body: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check all types of collisions for the current game state.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            snake_body: List of (x, y) coordinates representing snake segments
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if any collision occurs, False otherwise
        """
        # Check boundary collision
        if self.check_boundary_collision(snake_head):
            return True
        
        # Check self collision
        if self.check_self_collision(snake_head, snake_body):
            return True
        
        # Check food collision (this would be handled separately in game logic)
        # but we include it here for completeness of the collision check
        if self.check_food_collision(snake_head, food_position):
            return True
        
        return False