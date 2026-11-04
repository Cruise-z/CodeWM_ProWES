"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling the game loop,
input processing, and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the snake game lifecycle."""
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_size: Tuple[int, int] = (20, 20),
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_size: Dimensions of the game grid (width, height)
            initial_speed: Initial game speed (moves per second)
        """
        # Game window setup
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        self._initial_speed = initial_speed
        
        # Game entities
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._paused = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Handles input events, updates game state, and renders the display.
        """
        # Game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                    elif event.key == pygame.K_p:
                        self._paused = not self._paused
                    elif not self._game_over:
                        self._handle_input(event.key)
            
            # Update game state if not paused and not game over
            if not self._paused and not self._game_over:
                self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(self._initial_speed)
        
        # Clean up
        pygame.quit()
    
    def _handle_input(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_head = self._snake.get_head()
        snake_body = self._snake.get_body()
        food_position = self._food.get_position()
        
        # Wall collision
        if self._collision.check_wall_collision(snake_head):
            self._game_over = True
            return
        
        # Self collision
        if self._collision.check_self_collision(snake_body):
            self._game_over = True
            return
        
        # Food collision
        if self._collision.check_food_collision(snake_head, food_position):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(snake_body)
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        snake_body = self._snake.get_body()
        for segment in snake_body:
            rect = pygame.Rect(
                segment[0] * (self._screen_width // self._grid_size[0]),
                segment[1] * (self._screen_height // self._grid_size[1]),
                self._screen_width // self._grid_size[0],
                self._screen_height // self._grid_size[1]
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        food_pos = self._food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * (self._screen_width // self._grid_size[0]),
            food_pos[1] * (self._screen_height // self._grid_size[1]),
            self._screen_width // self._grid_size[0],
            self._screen_height // self._grid_size[1]
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
        
        # Draw pause message
        if self._paused:
            pause_font = pygame.font.Font(None, 72)
            pause_text = pause_font.render("PAUSED", True, (255, 255, 255))
            text_rect = pause_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(pause_text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
    
    def is_paused(self) -> bool:
        """
        Check if the game is paused.
        
        Returns:
            True if game is paused, False otherwise
        """
        return self._paused