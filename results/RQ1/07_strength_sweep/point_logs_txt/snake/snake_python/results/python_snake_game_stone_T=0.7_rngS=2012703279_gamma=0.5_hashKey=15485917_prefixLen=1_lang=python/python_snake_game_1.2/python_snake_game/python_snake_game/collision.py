"""
Collision detection module for the Python Snake Game.

This module implements the logic for detecting collisions between
the snake and various game elements such as food, walls, and itself.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check for various types of collisions
    that can occur during gameplay, including wall collisions, self-collisions,
    and food collisions.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size

    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if the given position collides with the game boundaries.
        
        Args:
            position: The (x, y) coordinates to check
            
        Returns:
            True if the position is outside the game boundaries, False otherwise
        """
        x, y = position
        grid_width, grid_height = self.grid_size
        
        # Check if position is outside the grid boundaries
        return (x < 0 or x >= grid_width or y < 0 or y >= grid_height)

    def check_self_collision(self, snake_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_positions: List of (x, y) tuples representing snake segments
            
        Returns:
            True if the snake's head collides with any of its body segments, False otherwise
        """
        if not snake_positions:
            return False
            
        head = snake_positions[0]
        
        # Check if head position matches any body segment (excluding the head itself)
        for i, segment in enumerate(snake_positions):
            if i == 0:
                continue  # Skip the head
            if segment == head:
                return True
                
        return False

    def check_food_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position