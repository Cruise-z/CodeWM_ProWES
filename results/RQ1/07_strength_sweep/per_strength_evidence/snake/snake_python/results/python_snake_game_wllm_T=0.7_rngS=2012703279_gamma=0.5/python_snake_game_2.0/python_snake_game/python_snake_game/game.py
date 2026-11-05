"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, List
import pygame
import sys
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, handles user input,
    updates game entities, and determines game outcomes.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 15), 
                 cell_size: int = 20, initial_speed: int = 10):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_size: Tuple (width, height) representing the game grid dimensions.
            cell_size: Size of each grid cell in pixels.
            initial_speed: Initial game speed (frames per second).
        """
        # Game configuration
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._initial_speed = initial_speed
        
        # Game state
        self._score = 0
        self._game_over = False
        self._paused = False
        
        # Initialize game entities
        self._initialize_entities()
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode(
            (grid_size[0] * cell_size, grid_size[1] * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def _initialize_entities(self) -> None:
        """Initialize game entities with default values."""
        # Create initial snake
        initial_snake_position = [(10, 7), (9, 7), (8, 7)]
        self._snake = Snake(initial_snake_position)
        
        # Create food
        self._food = Food(self._grid_size, self._cell_size)
        self._food.generate_food(self._snake.segments)
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Game result status ("win", "lose", or "error").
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
                
                if not self._paused:
                    # Update game state
                    self._update()
                
                # Render game
                self._render()
                
                # Control game speed
                self._clock.tick(self._initial_speed)
            
            # Clean up
            pygame.quit()
            return "win" if self._game_over else "error"
            
        except Exception as e:
            print(f"Error in game loop: {e}")
            pygame.quit()
            return "error"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for game controls.
        
        Args:
            key: The pressed key code.
        """
        # Pause/resume game
        if key == pygame.K_SPACE:
            self._paused = not self._paused
            return
            
        # Game over restart
        if self._game_over and key == pygame.K_r:
            self._restart_game()
            return
            
        # Direction controls (only when not paused)
        if not self._paused:
            if key == pygame.K_UP:
                self._snake.change_direction((0, -1))
            elif key == pygame.K_DOWN:
                self._snake.change_direction((0, 1))
            elif key == pygame.K_LEFT:
                self._snake.change_direction((-1, 0))
            elif key == pygame.K_RIGHT:
                self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """Update game state for one frame."""
        # Move snake
        self._snake.move()
        
        # Check collisions
        self._check_collisions()
        
        # Check if food was eaten
        if Collision.check_food_collision(
            self._snake.head, 
            self._food.position
        ):
            self._eat_food()
    
    def _check_collisions(self) -> None:
        """Check for various collision conditions."""
        # Wall collision
        if Collision.check_wall_collision(
            self._snake.head, 
            self._grid_size
        ):
            self._game_over = True
            return
            
        # Self collision
        if Collision.check_self_collision(self._snake.segments):
            self._game_over = True
            return
    
    def _eat_food(self) -> None:
        """Handle food consumption by the snake."""
        # Grow snake
        self._snake.grow()
        
        # Increase score
        self._score += 10
        
        # Generate new food
        self._food.consume()
        self._food.generate_food(self._snake.segments)
    
    def _render(self) -> None:
        """Render the current game state."""
        # Fill screen with black background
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
            self._food.get_pixel_position()[0],
            self._food.get_pixel_position()[1],
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_text = font.render("Press R to Restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self._screen.get_width()//2, self._screen.get_height()//2 - 20))
            restart_rect = restart_text.get_rect(center=(self._screen.get_width()//2, self._screen.get_height()//2 + 20))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(restart_text, restart_rect)
        
        # Draw pause message if needed
        if self._paused:
            pause_font = pygame.font.Font(None, 72)
            pause_text = pause_font.render("PAUSED", True, (255, 255, 255))
            pause_rect = pause_text.get_rect(center=(self._screen.get_width()//2, self._screen.get_height()//2))
            self._screen.blit(pause_text, pause_rect)
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """Restart the game with initial state."""
        self._score = 0
        self._game_over = False
        self._paused = False
        self._initialize_entities()