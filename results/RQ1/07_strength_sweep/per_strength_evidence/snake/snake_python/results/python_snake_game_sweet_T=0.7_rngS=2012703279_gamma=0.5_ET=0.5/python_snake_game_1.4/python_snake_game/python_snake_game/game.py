"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, initial_speed: int = 10):
        """
        Initialize the game with default parameters.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            initial_speed: Initial speed of the game (moves per second).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._initial_speed = initial_speed
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._game_over = False
        self._score = 0
    
    @property
    def grid_width(self) -> int:
        """Get the width of the game grid."""
        return self._grid_width
    
    @property
    def grid_height(self) -> int:
        """Get the height of the game grid."""
        return self._grid_height
    
    @property
    def score(self) -> int:
        """Get the current score."""
        return self._score
    
    @property
    def game_over(self) -> bool:
        """Check if the game is over."""
        return self._game_over
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        try:
            # Simulate one game tick
            self._update_game_state()
            
            # Check if game is over
            if self._game_over:
                return "game_over"
            
            return "success"
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one tick.
        
        This method handles snake movement, collision detection,
        and food generation.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        )
        
        # Handle collisions
        if collision_result["collided"]:
            if collision_result["type"] == "wall" or collision_result["type"] == "self":
                # Game over conditions
                self._game_over = True
            elif collision_result["type"] == "food":
                # Snake ate food - grow and generate new food
                self._snake.grow()
                self._food.generate_food()
                self._score += 1
    
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
        """
        self._snake.change_direction(direction)
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake = Snake()
        self._food = Food(self._grid_width, self._grid_height)
        self._game_over = False
        self._score = 0