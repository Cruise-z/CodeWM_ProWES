"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self._position: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._growth_pending: int = 0
        self._segment_size: int = 20
        
    @property
    def position(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all snake segments.
        
        Returns:
            List of (x, y) tuples representing each segment's position
        """
        return self._position.copy()
    
    @property
    def head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            (x, y) tuple representing the head position
        """
        return self._position[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The snake's head moves according to its current direction,
        and if growth is pending, a new segment is added at the tail.
        Otherwise, the tail segment is removed.
        """
        if not self._position:
            return
            
        # Calculate new head position
        head_x, head_y = self._position[0]
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Add new head
        self._position.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._position.pop()
    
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
    
    def check_collision(self, other_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with any other position.
        
        Args:
            other_positions: List of (x, y) tuples to check against
            
        Returns:
            True if collision occurs, False otherwise
        """
        if not self._position:
            return False
            
        head = self._position[0]
        return head in other_positions
    
    def is_self_colliding(self) -> bool:
        """
        Check if the snake collides with itself.
        
        Returns:
            True if snake collides with itself, False otherwise
        """
        if len(self._position) < 2:
            return False
            
        head = self._position[0]
        # Check if head collides with any body segment (excluding the tail)
        body_segments = self._position[1:]
        return head in body_segments
    
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self._position = [initial_position]
        self._direction = (1, 0)
        self._growth_pending = 0