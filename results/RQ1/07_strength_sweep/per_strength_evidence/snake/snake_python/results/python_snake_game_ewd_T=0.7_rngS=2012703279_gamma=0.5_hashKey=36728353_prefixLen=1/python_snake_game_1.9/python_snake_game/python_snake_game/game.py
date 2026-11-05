"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and orchestrates
the interaction between the snake, food, and collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, handles user input, updates
    game objects, and renders the game screen.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game window dimensions
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Game grid dimensions
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                             grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self._food = Food(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        self._collision = Collision(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        
        # Game state
        self._running = False
        self._score = 0
        self._game_over = False
        
        # Pygame setup
        self._screen = None
        self._clock = None
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("quit" or "game_over")
        """
        # Initialize pygame
        pygame.init()
        
        # Setup display
        self._screen = pygame.display.set_mode(
            (self._screen_width, self._screen_height)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Set initial game state
        self._running = True
        self._game_over = False
        self._score = 0
        
        # Generate initial food
        self._food.generate_food()
        
        # Main game loop
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    if self._game_over and event.key == pygame.K_SPACE:
                        # Restart game
                        self._restart_game()
                    elif not self._game_over:
                        # Handle snake direction changes
                        self._handle_keydown(event.key)
            
            if not self._game_over:
                # Update game state
                self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Cleanup
        pygame.quit()
        return "quit" if not self._game_over else "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction control.
        
        Args:
            key: The pressed key code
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
        Update game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        snake_segments = self._snake.get_segments()
        food_position = self._food.get_position()
        
        if self._collision.check_food_collision(snake_segments, food_position):
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        
        # Check for wall collision
        head_position = self._snake.get_head_position()
        if self._collision.check_wall_collision(head_position):
            self._game_over = True
        
        # Check for self collision
        if self._collision.check_self_collision(snake_segments):
            self._game_over = True
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 
                           self._segment_size, self._segment_size)
            )
        
        # Draw food
        if self._food.is_generated():
            food_pos = self._food.get_position()
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], 
                           self._segment_size, self._segment_size)
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(
                self._screen_width // 2, 
                self._screen_height // 2 - 30
            ))
            restart_rect = restart_text.get_rect(center=(
                self._screen_width // 2, 
                self._screen_height // 2 + 30
            ))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset(
            (self._grid_width // 2 * self._segment_size,
             self._grid_height // 2 * self._segment_size)
        )
        self._food.reset()
        self._food.generate_food()
        self._score = 0
        self._game_over = False