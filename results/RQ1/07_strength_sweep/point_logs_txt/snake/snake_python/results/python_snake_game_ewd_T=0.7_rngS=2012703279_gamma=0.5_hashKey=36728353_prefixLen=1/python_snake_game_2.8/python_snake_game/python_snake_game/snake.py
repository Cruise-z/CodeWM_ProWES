"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake entity in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the snake with a given starting position.
        
        Args:
            initial_position: The initial position of the snake's head (x, y)
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (10, 0)  # Start moving right
        self._growth_pending: int = 0
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body positions by shifting elements and adding
        a new head position based on current direction.
        """
        if not self._body:
            return
            
        # Calculate new head position
        head_x, head_y = self._body[0]
        new_head = (head_x + self._direction[0], head_y + self._direction[1])
        
        # Add new head to beginning of body
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._body.pop()
            
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will grow when it eats food. The growth occurs
        at the next move operation.
        """
        self._growth_pending += 1
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all snake segments.
        
        Returns:
            List of (x, y) tuples representing each segment's position
        """
        return self._body.copy()
        
    def get_head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y) tuple
        """
        if not self._body:
            return (0, 0)
        return self._body[0]
        
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            Number of segments in the snake's body
        """
        return len(self._body)
        
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The initial position of the snake's head (x, y)
        """
        self._body = [initial_position]
        self._direction = (10, 0)
        self._growth_pending = 0