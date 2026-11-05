"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._growth_pending: int = 0
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) positions representing each segment
        """
        return self._segments.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y)
        """
        return self._segments[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's
        position, with the head moving according to the current direction.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Shift all segments
        new_segments = [new_head] + self._segments[:-1]
        
        # Add growth if pending
        if self._growth_pending > 0:
            new_segments.append(self._segments[-1])
            self._growth_pending -= 1
            
        self._segments = new_segments
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will grow by one segment the next time it moves.
        """
        self._growth_pending += 1
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake's movement.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction