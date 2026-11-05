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
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (segment_size, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The position of the snake's head as (x, y)
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of positions representing each segment
        """
        return self._segments.copy()
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction,
        and the tail segment is removed to maintain length
        until the snake grows.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head and remove tail
        self._segments.insert(0, new_head)
        self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail,
        effectively increasing the snake's length.
        """
        if not self._segments:
            return
            
        # Get the position of the tail
        tail = self._segments[-1]
        
        # Add new segment at tail position
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction.
        
        Prevents the snake from reversing into itself by checking
        that the new direction isn't opposite to the current direction.
        
        Args:
            new_direction: The new direction as (dx, dy)
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The position to reset the snake's head to
        """
        self._segments = [initial_position]
        self._direction = (self.segment_size, 0)