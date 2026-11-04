"""
Game orchestration module for the Python Snake Game.

This module handles the overall game lifecycle, including initializing
game components, managing the game loop, and handling user input.
"""

import pygame
from typing import Optional, Tuple

from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the game lifecycle and manages game components.
    
    This class handles the main game loop, user input processing,
    and coordination between the snake, food, and collision detection.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 cell_size: int = 20, window_size: Tuple[int, int] = (400, 400)):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
            cell_size: Size of each grid cell in pixels
            window_size: Tuple of (width, height) representing the window dimensions
        """
        # Initialize Pygame
        pygame.init()
        
        # Store game configuration
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._window_size = window_size
        
        # Create game components
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision()
        
        # Setup display
        self._screen = pygame.display.set_mode(window_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game state
        self._game_over = False
        self._score = 0
        
    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction("RIGHT")
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
        # Check for game over conditions
        if self._collision.check_collision(self._snake, self._food, self._grid_size):
            self._game_over = True
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(
                    segment[0] * self._cell_size,
                    segment[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Draw the food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),
            pygame.Rect(
                self._food.position[0] * self._cell_size,
                self._food.position[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
        )
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game status message or None if successful.
        """
        try:
            # Main game loop
            while not self._game_over:
                # Handle input
                self._handle_input()
                
                # Update game state
                self._update_game_state()
                
                # Render the game
                self._render()
                
                # Control game speed
                self._clock.tick(10)  # 10 FPS
                
            # Game over - display final score
            font = pygame.font.Font(None, 36)
            text = font.render(f"Game Over! Score: {self._score}", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self._window_size[0]//2, self._window_size[1]//2))
            
            # Show game over message
            self._screen.blit(text, text_rect)
            pygame.display.flip()
            
            # Wait a bit before exiting
            pygame.time.wait(2000)
            
            return f"Game finished with score: {self._score}"
            
        except Exception as e:
            return f"Error during game execution: {str(e)}"
        finally:
            # Clean up Pygame resources
            pygame.quit()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset(self._grid_size)
        self._game_over = False
        self._score = 0