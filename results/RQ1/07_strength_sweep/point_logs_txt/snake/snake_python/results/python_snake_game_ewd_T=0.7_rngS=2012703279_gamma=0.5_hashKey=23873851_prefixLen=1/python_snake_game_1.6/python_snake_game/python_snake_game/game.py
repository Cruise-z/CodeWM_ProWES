"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20).
            grid_height: Height of the game grid (default: 20).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._score = 0
        self._game_over = False
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score as integer.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the result of the game ("success" or "error").
        """
        try:
            # In a real implementation, this would contain the main game loop
            # For now, we'll simulate a basic game flow
            self._initialize_game()
            self._play_round()
            return "success"
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"
    
    def _initialize_game(self) -> None:
        """Initialize game state."""
        self._score = 0
        self._game_over = False
        self._snake.reset()
        self._food.reset(self._grid_width, self._grid_height)
    
    def _play_round(self) -> None:
        """Play a single round of the game."""
        # This is a simplified version - in a full implementation,
        # this would contain the actual game loop with input handling
        # and rendering
        
        # For now, just perform a simple interaction
        self._handle_input()
        self._update_game_state()
        self._check_collisions()
    
    def _handle_input(self) -> None:
        """Handle user input for snake direction."""
        # In a full implementation, this would read keyboard input
        # For now, we'll just keep the default direction
        pass
    
    def _update_game_state(self) -> None:
        """Update the game state (move snake, etc.)."""
        self._snake.move()
    
    def _check_collisions(self) -> None:
        """Check for collisions and update game state accordingly."""
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, self._grid_width, self._grid_height):
            self._game_over = True
            return
        
        # Check if snake ate food
        if Collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 10
            self._food.generate_food()
    
    def restart_game(self) -> None:
        """Restart the game with initial state."""
        self._initialize_game()
    
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
        """
        self._snake.change_direction(direction)
    
    def get_game_state(self) -> dict:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing game state information.
        """
        return {
            "snake_segments": self._snake.segments,
            "food_position": self._food.position,
            "score": self._score,
            "game_over": self._game_over
        }