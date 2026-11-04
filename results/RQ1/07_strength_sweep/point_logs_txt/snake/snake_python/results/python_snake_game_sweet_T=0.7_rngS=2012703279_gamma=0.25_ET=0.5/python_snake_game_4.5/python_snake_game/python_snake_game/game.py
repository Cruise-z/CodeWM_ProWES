"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game flow.
    
    This class manages the game state, including snake movement,
    food generation, collision detection, and game progression.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with specified dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            screen_width: Width of the game window in pixels.
            screen_height: Height of the game window in pixels.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Cell size for drawing
        self._cell_size = min(screen_width // grid_width, screen_height // grid_height)

    def _handle_events(self) -> None:
        """
        Handle pygame events such as keyboard input.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))

    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Handle collision results
        if collision_result == "wall" or collision_result == "self":
            self._game_over = True
        elif collision_result == "food":
            # Grow the snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)

    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        running = True
        
        while running and not self._game_over:
            self._handle_events()
            self._update_game_state()
            self._draw_game()
            self._clock.tick(10)  # Control game speed
            
        # Clean up pygame
        pygame.quit()
        
        if self._game_over:
            return f"Game over! Final score: {self._score}"
        else:
            return "Game completed successfully"

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current game score.
        """
        return self._score

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over