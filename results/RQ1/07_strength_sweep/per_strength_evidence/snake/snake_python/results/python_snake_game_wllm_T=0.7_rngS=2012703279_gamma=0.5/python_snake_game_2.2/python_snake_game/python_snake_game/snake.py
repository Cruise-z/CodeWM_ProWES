"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and moves in a grid-based
    environment. It can grow when it eats food and moves according to
    player input.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._next_direction: Tuple[int, int] = (1, 0)

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The coordinates of the snake's head (x, y)
        """
        return self._segments[0]

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of coordinates representing each segment of the snake
        """
        return self._segments.copy()

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the current direction.
        The head moves according to the direction, and each subsequent segment
        follows the previous one.
        """
        # Update direction from next direction (to prevent immediate reversal)
        self._direction = self._next_direction
        
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position to the beginning of segments list
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless growing)
        self._segments.pop()

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food. The new segment is added at
        the position of the current tail segment.
        """
        # Get the position of the tail (last segment)
        tail = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append(tail)

    def change_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: The new direction as (dx, dy) where:
                - (1, 0) means right
                - (-1, 0) means left  
                - (0, 1) means down
                - (0, -1) means up
        """
        # Prevent 180-degree turns (can't reverse direction)
        if (direction[0] * -1, direction[1] * -1) != self._direction:
            self._next_direction = direction

    def check_collision(self, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the boundaries or itself.
        
        Args:
            boundaries: The game area dimensions as (width, height)
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check boundary collisions
        width, height = boundaries
        head_x, head_y = self.head
        
        if (head_x < 0 or head_x >= width or 
            head_y < 0 or head_y >= height):
            return True
            
        # Check self collision (skip head comparison)
        for segment in self._segments[1:]:
            if segment == self.head:
                return True
                
        return False