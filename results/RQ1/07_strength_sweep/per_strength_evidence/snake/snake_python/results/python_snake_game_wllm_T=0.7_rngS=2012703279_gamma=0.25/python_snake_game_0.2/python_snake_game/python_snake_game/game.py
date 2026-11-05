"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and coordinates
between the snake, food, and collision detection components.
"""

from typing import Tuple, Dict, Any
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game loop, updates game state,
    and handles user input for controlling the snake.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 grid_size: Tuple[int, int] = (20, 20),
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_size: Dimensions of the game window (width, height)
            grid_size: Dimensions of the game grid (width, height)
            initial_speed: Initial speed of the snake in pixels per move
        """
        # Game configuration
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._initial_speed = initial_speed
        
        # Game objects
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._paused = False
        
        # Pygame setup
        self._screen = None
        self._clock = None
        
    def _setup_pygame(self) -> None:
        """Initialize Pygame display and clock."""
        pygame.display.set_mode(self._screen_size)
        self._screen = pygame.display.get_surface()
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the game result ("quit" or "game_over")
        """
        # Initialize Pygame
        pygame.init()
        self._setup_pygame()
        
        # Set up game loop variables
        running = True
        game_speed = self._initial_speed
        
        # Main game loop
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                    elif event.key == pygame.K_SPACE:
                        self._paused = not self._paused
                    elif event.key == pygame.K_r and self._game_over:
                        self._reset_game()
            
            # Skip update if paused
            if not self._paused:
                # Update game state
                self._update_game_state(game_speed)
                
                # Draw everything
                self._draw_game()
                
                # Control game speed
                self._clock.tick(game_speed)
            
            # Handle quit event
            if not running:
                break
                
        # Clean up
        pygame.quit()
        return "quit" if not running else "game_over"
    
    def _update_game_state(self, game_speed: int) -> None:
        """
        Update the game state for one frame.
        
        Args:
            game_speed: Current speed of the game
        """
        # Move the snake
        self._snake.move()
        
        # Get current game state
        snake_head = self._snake.head
        snake_segments = self._snake.segments
        food_position = self._food.position
        
        # Check for collisions
        collision_results = self._collision.check_collision(
            snake_head, food_position, snake_segments
        )
        
        # Handle food collision
        if collision_results["food"]:
            self._snake.grow()
            self._score += 10
            self._food.generate_food(snake_segments)
            # Increase speed slightly with each food eaten
            game_speed = min(game_speed + 0.5, 20)
        
        # Handle self collision
        if collision_results["self"]:
            self._game_over = True
            
        # Handle boundary collision
        if collision_results["boundary"]:
            self._game_over = True
    
    def _draw_game(self) -> None:
        """Draw the current game state to the screen."""
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw food
        food_pos = self._food.position
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                food_pos[0] * (self._screen_size[0] // self._grid_size[0]),
                food_pos[1] * (self._screen_size[1] // self._grid_size[1]),
                self._screen_size[0] // self._grid_size[0],
                self._screen_size[1] // self._grid_size[1]
            )
        )
        
        # Draw snake
        segment_width = self._screen_size[0] // self._grid_size[0]
        segment_height = self._screen_size[1] // self._grid_size[1]
        
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * segment_width,
                    segment[1] * segment_height,
                    segment_width,
                    segment_height
                )
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw pause indicator
        if self._paused:
            pause_text = font.render("PAUSED", True, (255, 255, 255))
            self._screen.blit(pause_text, (self._screen_size[0] // 2 - 50, 10))
        
        # Draw game over message
        if self._game_over:
            game_over_text = font.render("GAME OVER! Press R to restart", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_size[0] // 2, self._screen_size[1] // 2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def _reset_game(self) -> None:
        """Reset the game to its initial state."""
        self._snake.reset()
        self._food.generate_food(self._snake.segments)
        self._score = 0
        self._game_over = False
        self._paused = False