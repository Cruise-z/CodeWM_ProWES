"""
Game orchestration module for the Python Snake Game.

This module handles the overall game lifecycle, including initializing
game components, managing the game loop, and handling user input.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game lifecycle and manages game components."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20).
            grid_height: Height of the game grid (default: 15).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((grid_width * 20, grid_height * 20))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: "success" if the game ran successfully, "error" otherwise.
        """
        try:
            running = True
            while running and not self._game_over:
                # Handle events
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        running = False
                    elif event.type == pygame.KEYDOWN:
                        self._handle_keydown(event.key)
                
                # Update game state
                self._update()
                
                # Render the game
                self._render()
                
                # Control game speed
                self._clock.tick(10)
            
            # Quit pygame
            pygame.quit()
            return "success"
            
        except Exception as e:
            print(f"Error occurred during game execution: {e}")
            pygame.quit()
            return "error"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code.
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (Collision.check_wall_collision(self._snake, self._grid_width, self._grid_height) or
            Collision.check_self_collision(self._snake)):
            self._game_over = True
            return
        
        # Check for food collision
        if Collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
            )
        
        # Draw the food
        food_pos = self._food.position
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),
            pygame.Rect(food_pos[0] * 20, food_pos[1] * 20, 20, 20)
        )
        
        # Update the display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over