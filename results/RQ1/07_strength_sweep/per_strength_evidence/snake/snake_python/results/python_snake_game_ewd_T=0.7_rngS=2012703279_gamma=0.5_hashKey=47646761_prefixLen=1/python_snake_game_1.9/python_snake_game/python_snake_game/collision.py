"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    Provides methods to check collisions between the snake's head and food,
    as well as collisions with the game boundaries and the snake's own body.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20),
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with grid dimensions and segment size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The width and height of each game segment
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int],
                       food_position: Tuple[int, int],
                       snake_segments: List[Tuple[int, int]],
                       boundaries: Tuple[int, int]) -> dict:
        """
        Check for various types of collisions.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            food_position: The position of the food (x, y)
            snake_segments: List of all snake segment positions
            boundaries: The game window boundaries (width, height)
            
        Returns:
            A dictionary containing collision status for different scenarios:
            - food_eaten: bool indicating if food was eaten
            - wall_collision: bool indicating if snake hit the boundary
            - self_collision: bool indicating if snake collided with itself
        """
        # Check if snake ate the food
        food_eaten = snake_head == food_position
        
        # Check wall collision
        screen_width, screen_height = boundaries
        wall_collision = (
            snake_head[0] < 0 or
            snake_head[0] >= screen_width or
            snake_head[1] < 0 or
            snake_head[1] >= screen_height
        )
        
        # Check self collision (excluding the head)
        self_collision = snake_head in snake_segments[1:]
        
        return {
            "food_eaten": food_eaten,
            "wall_collision": wall_collision,
            "self_collision": self_collision
        }
    
    def check_food_collision(self, snake_head: Tuple[int, int],
                            food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the food.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            food_position: The position of the food (x, y)
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position
    
    def check_wall_collision(self, snake_head: Tuple[int, int],
                            boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the game boundaries.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            boundaries: The game window boundaries (width, height)
            
        Returns:
            True if the snake head is outside the boundaries, False otherwise
        """
        screen_width, screen_height = boundaries
        return (
            snake_head[0] < 0 or
            snake_head[0] >= screen_width or
            snake_head[1] < 0 or
            snake_head[1] >= screen_height
        )
    
    def check_self_collision(self, snake_head: Tuple[int, int],
                            snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head collides with any part of its own body.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        return snake_head in snake_segments[1:]