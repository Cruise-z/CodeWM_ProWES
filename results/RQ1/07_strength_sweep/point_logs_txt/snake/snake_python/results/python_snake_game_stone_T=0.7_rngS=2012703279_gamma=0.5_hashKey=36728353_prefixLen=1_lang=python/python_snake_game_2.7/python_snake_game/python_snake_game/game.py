"""
Game orchestration implementation for the Python Snake Game.

This module contains the Game class which manages the overall game lifecycle,
including initialization, main game loop, and event handling.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the overall game flow and manages game entities.
    
    This class handles the main game loop, input processing, update logic,
    and rendering of the snake game.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize the game with specified screen and grid dimensions.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of grid cells horizontally
            grid_height: Number of grid cells vertically
        """
        # Game window settings
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Grid settings
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = 20  # Size of each grid cell in pixels
        
        # Game entities
        self._snake = Snake(
            initial_position=(self._grid_width // 2 * self._segment_size,
                             self._grid_height // 2 * self._segment_size),
            segment_size=self._segment_size
        )
        self._food = Food(
            grid_size=(self._grid_width, self._grid_height),
            segment_size=self._segment_size
        )
        self._collision = Collision(
            grid_size=(self._grid_width, self._grid_height),
            segment_size=self._segment_size
        )
        
        # Game state
        self._running = False
        self._score = 0
        self._game_over = False
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state, processes events,
        updates game entities, and renders the game display.
        """
        self._running = True
        self._game_over = False
        self._score = 0
        
        # Generate initial food
        self._food.generate_food(self._snake.get_segments())
        
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    if not self._game_over:
                        self._handle_keydown(event.key)
                    else:
                        # Restart game if space is pressed after game over
                        if event.key == pygame.K_SPACE:
                            self._restart_game()
            
            if not self._game_over:
                # Update game state
                self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        pygame.quit()
        
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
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
        Update game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Get snake head position
        head_position = self._snake.get_position()
        
        # Check for collisions
        if (self._collision.check_wall_collision(head_position) or
            self._collision.check_self_collision(head_position, self._snake.get_segments())):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(head_position, self._food.get_position()):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.get_segments())
            
    def _render(self) -> None:
        """
        Render the game display including all game entities.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        if not self._game_over:
            # Draw snake
            for segment in self._snake.get_segments():
                pygame.draw.rect(
                    self._screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
                )
            
            # Draw food
            food_pos = self._food.get_position()
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
            )
        else:
            # Display game over message
            font = pygame.font.Font(None, 74)
            text = font.render("GAME OVER", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(text, text_rect)
            
            # Display restart instruction
            font = pygame.font.Font(None, 36)
            text = font.render("Press SPACE to restart", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self._screen_width//2, self._screen_height//2 + 50))
            self._screen.blit(text, text_rect)
            
            # Display score
            text = font.render(f"Score: {self._score}", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self._screen_width//2, self._screen_height//2 + 100))
            self._screen.blit(text, text_rect)
            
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
        self._score = 0
        self._game_over = False
        self._food.generate_food(self._snake.get_segments())