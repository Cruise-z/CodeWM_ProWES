"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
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
        Initialize the Collision detector with game grid parameters.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: list, 
                       food_position: Tuple[int, int]) -> dict:
        """
        Check all types of collisions for the current game state.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: List of all snake segment positions
            food_position: The current position of the food
            
        Returns:
            A dictionary containing collision status for different scenarios:
            - head_collision: True if snake head collides with body
            - food_collision: True if snake head collides with food
            - boundary_collision: True if snake head goes out of bounds
        """
        # Check if snake head collides with its own body
        head_collision = snake_head in snake_segments[1:]
        
        # Check if snake head collides with food
        food_collision = snake_head == food_position
        
        # Check if snake head goes out of bounds
        head_x, head_y = snake_head
        boundary_collision = (
            head_x < 0 or 
            head_x >= self.grid_width * self.segment_size or
            head_y < 0 or 
            head_y >= self.grid_height * self.segment_size
        )
        
        return {
            "head_collision": head_collision,
            "food_collision": food_collision,
            "boundary_collision": boundary_collision
        }
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with game boundaries.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        return (
            head_x < 0 or 
            head_x >= self.grid_width * self.segment_size or
            head_y < 0 or 
            head_y >= self.grid_height * self.segment_size
        )
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_segments: list) -> bool:
        """
        Check if the snake head has collided with its own body.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: List of all snake segment positions
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        return snake_head in snake_segments[1:]
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position