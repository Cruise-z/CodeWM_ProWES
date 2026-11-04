"""
Snake entity module for the Python Snake Game.

This module implements the Snake class which handles snake movement,
growth, and position management.
"""

from typing import Tuple, List
import pygame


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of a list of segments, each with a position.
    It can move in four directions and grow when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake's head
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (segment_size, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]
    
    @property
    def length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            The number of segments in the snake
        """
        return len(self._segments)
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless growing)
        # This is handled by the grow method when needed
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food. The new segment is added
        at the position of the current tail.
        """
        # Add a new segment at the tail position
        if self.length > 0:
            tail = self._segments[-1]
            self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction.
        
        Prevents the snake from reversing into itself.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns (can't reverse into self)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get all positions of the snake's body segments.
        
        Returns:
            List of (x, y) tuples representing each segment's position
        """
        return self._segments.copy()
    
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position for the snake
        """
        self._segments = [initial_position]
        self.direction = (self.segment_size, 0)