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
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int],
                       snake_positions: list) -> dict:
        """
        Check all types of collisions for the current game state.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            snake_positions: List of all snake segment positions
            
        Returns:
            A dictionary containing collision status for different scenarios:
            - food_eaten: bool indicating if snake ate food
            - wall_collision: bool indicating if snake hit boundary
            - self_collision: bool indicating if snake hit itself
        """
        # Check if snake ate food
        food_eaten = snake_head == food_position
        
        # Check if snake hit the wall
        head_x, head_y = snake_head
        wall_collision = (
            head_x < 0 or 
            head_x >= self.grid_width * self.segment_size or
            head_y < 0 or 
            head_y >= self.grid_height * self.segment_size
        )
        
        # Check if snake hit itself
        self_collision = False
        if len(snake_positions) > 1:
            # Compare head position with all body segments except the head
            for segment in snake_positions[1:]:
                if segment == snake_head:
                    self_collision = True
                    break
        
        return {
            "food_eaten": food_eaten,
            "wall_collision": wall_collision,
            "self_collision": self_collision
        }