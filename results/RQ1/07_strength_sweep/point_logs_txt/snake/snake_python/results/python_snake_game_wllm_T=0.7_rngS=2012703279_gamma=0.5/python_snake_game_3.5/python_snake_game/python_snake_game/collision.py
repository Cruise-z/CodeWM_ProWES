"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the snake game.
    
    Provides methods to check collisions between the snake and various game elements.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 segment_size: int = 20) -> None:
        """
        Initialize the collision detector with grid and segment sizes.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The width and height of each grid cell
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        
    def check_collision(self, snake_positions: List[Tuple[int, int]], 
                       food_position: Tuple[int, int], 
                       boundary_collision: bool = True) -> str:
        """
        Check for collisions between snake and game elements.
        
        Args:
            snake_positions: List of all snake segment positions
            food_position: Position of the food
            boundary_collision: Whether to check boundary collisions
            
        Returns:
            String indicating the type of collision ("none", "food", "boundary", "self")
        """
        if not snake_positions:
            return "none"
            
        head_position = snake_positions[0]
        
        # Check if snake ate food
        if head_position == food_position:
            return "food"
            
        # Check boundary collision
        if boundary_collision:
            grid_width, grid_height = self.grid_size
            head_x, head_y = head_position
            
            # Check if head is outside the grid boundaries
            if (head_x < 0 or head_x >= grid_width * self.segment_size or
                head_y < 0 or head_y >= grid_height * self.segment_size):
                return "boundary"
                
        # Check self collision
        if head_position in snake_positions[1:]:
            return "self"
            
        return "none"
        
    def check_boundary_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with game boundaries.
        
        Args:
            head_position: Position of the snake head
            
        Returns:
            True if collision with boundary, False otherwise
        """
        grid_width, grid_height = self.grid_size
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= grid_width * self.segment_size or
            head_y < 0 or head_y >= grid_height * self.segment_size):
            return True
            
        return False
        
    def check_self_collision(self, snake_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_positions: List of all snake segment positions
            
        Returns:
            True if collision with self, False otherwise
        """
        if not snake_positions:
            return False
            
        head_position = snake_positions[0]
        body_positions = snake_positions[1:]
        
        return head_position in body_positions