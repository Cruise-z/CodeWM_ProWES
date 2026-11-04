"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions,
    snake-boundary collisions, and snake-self collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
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
                       snake_body: list) -> dict:
        """
        Check all types of collisions for the current game state.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            snake_body: List of positions for all snake body segments
            
        Returns:
            A dictionary containing collision status for different scenarios:
            - food_collision: bool indicating if snake ate food
            - boundary_collision: bool indicating if snake hit boundary
            - self_collision: bool indicating if snake hit itself
        """
        # Check if snake ate food
        food_collision = snake_head == food_position
        
        # Check if snake hit boundary
        head_x, head_y = snake_head
        boundary_collision = (
            head_x < 0 or 
            head_x >= self.grid_width * self.segment_size or
            head_y < 0 or 
            head_y >= self.grid_height * self.segment_size
        )
        
        # Check if snake hit itself
        self_collision = snake_head in snake_body
        
        return {
            "food_collision": food_collision,
            "boundary_collision": boundary_collision,
            "self_collision": self_collision
        }