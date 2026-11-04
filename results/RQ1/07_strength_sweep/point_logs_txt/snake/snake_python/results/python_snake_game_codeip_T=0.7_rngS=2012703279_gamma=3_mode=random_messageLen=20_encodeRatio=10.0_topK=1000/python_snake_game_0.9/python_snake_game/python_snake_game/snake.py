"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from dataclasses import dataclass


@dataclass
class Position:
    """Represents a position on the game grid."""
    x: int
    y: int


class Snake:
    """Snake entity that moves, grows, and tracks its body segments."""
    
    def __init__(self, initial_position: Position = Position(10, 10)):
        """
        Initialize the snake with a starting position.
        
        Args:
            initial_position: The starting position of the snake's head.
        """
        self._body: List[Position] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
    
    @property
    def head(self) -> Position:
        """
        Get the position of the snake's head.
        
        Returns:
            Position: The current head position.
        """
        return self._body[0]
    
    @property
    def body(self) -> List[Position]:
        """
        Get the positions of all body segments.
        
        Returns:
            List[Position]: All body segment positions.
        """
        return self._body.copy()
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction,
        and the tail drops off.
        """
        if not self._body:
            return
            
        # Calculate new head position
        head = self._body[0]
        new_head = Position(
            head.x + self._direction[0],
            head.y + self._direction[1]
        )
        
        # Add new head and remove tail
        self._body.insert(0, new_head)
        self._body.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will have one more segment after calling this method.
        """
        if not self._body:
            return
            
        # Add new segment at the tail position
        tail = self._body[-1]
        self._body.append(Position(tail.x, tail.y))
    
    def change_direction(self, dx: int, dy: int) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            dx: Horizontal movement (-1, 0, or 1).
            dy: Vertical movement (-1, 0, or 1).
            
        Note:
            The direction cannot be directly opposite to the current
            direction (e.g., can't go left if currently going right).
        """
        # Prevent 180-degree turns
        if (dx, dy) != (-self._direction[0], -self._direction[1]):
            self._direction = (dx, dy)
    
    def get_next_head_position(self) -> Position:
        """
        Calculate the next head position without actually moving.
        
        Returns:
            Position: The calculated next head position.
        """
        head = self._body[0]
        return Position(
            head.x + self._direction[0],
            head.y + self._direction[1]
        )
    
    def reset(self, initial_position: Position = Position(10, 10)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position for the reset.
        """
        self._body = [initial_position]
        self._direction = (1, 0)