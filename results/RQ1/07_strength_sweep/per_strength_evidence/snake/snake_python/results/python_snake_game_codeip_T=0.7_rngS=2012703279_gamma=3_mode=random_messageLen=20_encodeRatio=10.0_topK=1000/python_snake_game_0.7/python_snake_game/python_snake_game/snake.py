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
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Position = Position(10, 10)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head.
        """
        self._body: List[Position] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Position:
        """
        Get the current head position of the snake.
        
        Returns:
            Position: The head position of the snake.
        """
        return self._body[0]
    
    @property
    def body(self) -> List[Position]:
        """
        Get the current body positions of the snake.
        
        Returns:
            List[Position]: All positions occupied by the snake.
        """
        return self._body.copy()
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The snake's head moves according to the current direction,
        and the tail follows.
        """
        if not self._body:
            return
            
        # Calculate new head position
        head = self._body[0]
        new_head = Position(
            head.x + self._direction[0],
            head.y + self._direction[1]
        )
        
        # Add new head position
        self._body.insert(0, new_head)
        
        # Remove tail (unless we're growing)
        if len(self._body) > 1:
            self._body.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food, extending its body.
        """
        if not self._body:
            return
            
        # Add a new segment at the tail position
        tail = self._body[-1]
        self._body.append(Position(tail.x, tail.y))
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy).
        """
        # Prevent 180-degree turns
        if (
            new_direction[0] != -self._direction[0] or 
            new_direction[1] != -self._direction[1]
        ):
            self._direction = new_direction
    
    def get_next_head_position(self) -> Position:
        """
        Get the position where the snake's head would be after moving.
        
        Returns:
            Position: The next head position.
        """
        head = self._body[0]
        return Position(
            head.x + self._direction[0],
            head.y + self._direction[1]
        )